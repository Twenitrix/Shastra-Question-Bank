import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Random;

public class gen {

    private static final int MIN_SLOT = -100_000;
    private static final int MAX_SLOT = 100_000;

    public static int[] solveSliding(int[][] lists) {
        int k = lists.length;
        int total = 0;
        for (int[] list : lists) total += list.length;
        long[] items = new long[total];
        int idx = 0;
        for (int d = 0; d < k; d++) {
            for (int slot : lists[d]) {
                items[idx++] = (((long) slot) << 16) | (d & 0xFFFFL);
            }
        }
        Arrays.sort(items);

        int[] freq = new int[k];
        int covered = 0, left = 0;
        long bestWidth = Long.MAX_VALUE;
        int bestL = 0, bestR = 0;
        for (int right = 0; right < total; right++) {
            int rDept = (int) (items[right] & 0xFFFFL);
            if (freq[rDept]++ == 0) covered++;
            while (covered == k) {
                int lVal = (int) (items[left] >> 16);
                int rVal = (int) (items[right] >> 16);
                long w = (long) rVal - lVal;
                if (w < bestWidth) {
                    bestWidth = w;
                    bestL = lVal;
                    bestR = rVal;
                }
                int lDept = (int) (items[left] & 0xFFFFL);
                if (--freq[lDept] == 0) covered--;
                left++;
            }
        }
        return new int[]{bestL, bestR};
    }

    public static int[] solveHeap(int[][] lists) {
        int k = lists.length;
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int curMax = Integer.MIN_VALUE;
        for (int d = 0; d < k; d++) {
            int v = lists[d][0];
            pq.offer(new int[]{v, d, 0});
            curMax = Math.max(curMax, v);
        }
        int bestL = 0, bestR = 0;
        long bestWidth = Long.MAX_VALUE;
        while (pq.size() == k) {
            int[] top = pq.poll();
            int curMin = top[0];
            long w = (long) curMax - curMin;
            if (w < bestWidth || (w == bestWidth && curMin < bestL)) {
                bestWidth = w;
                bestL = curMin;
                bestR = curMax;
            }
            int d = top[1], i = top[2];
            if (i + 1 < lists[d].length) {
                int nxt = lists[d][i + 1];
                pq.offer(new int[]{nxt, d, i + 1});
                curMax = Math.max(curMax, nxt);
            } else {
                break;
            }
        }
        return new int[]{bestL, bestR};
    }

    private static void validate(int idx, int[][] lists) {
        if (lists.length < 2 || lists.length > 3500) throw new IllegalStateException("Bad K at " + idx);
        int total = 0;
        for (int[] row : lists) {
            if (row.length < 1) throw new IllegalStateException("Empty list at " + idx);
            total += row.length;
            for (int v : row) {
                if (v < MIN_SLOT || v > MAX_SLOT) throw new IllegalStateException("Bad slot at " + idx + ": " + v);
            }
        }
        if (total > 100_000) throw new IllegalStateException("Total slots > 10^5 at " + idx + ": " + total);
    }

    private static void emit(File inDir, File outDir, int idx, int[][] lists) throws IOException {
        validate(idx, lists);
        int[] ans1 = solveSliding(lists);
        int[] ans2 = solveHeap(lists);
        if (ans1[0] != ans2[0] || ans1[1] != ans2[1]) {
            throw new IllegalStateException("Mismatch at " + idx + ": slide=" + Arrays.toString(ans1) + ", heap=" + Arrays.toString(ans2));
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(Integer.toString(lists.length));
            bw.newLine();
            for (int[] row : lists) {
                bw.write(Integer.toString(row.length));
                for (int v : row) {
                    bw.write(' ');
                    bw.write(Integer.toString(v));
                }
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(ans1[0] + " " + ans1[1]);
            bw.newLine();
        }
    }

    private static int[] randSortedRow(Random rand, int m, int minV, int maxV) {
        int[] a = new int[m];
        int span = maxV - minV + 1;
        for (int i = 0; i < m; i++) a[i] = minV + rand.nextInt(span);
        Arrays.sort(a);
        return a;
    }

    private static int[][] randLists(Random rand, int k, int totalSlots, int minV, int maxV) {
        int[] sizes = new int[k];
        Arrays.fill(sizes, 1);
        int extra = totalSlots - k;
        for (int i = 0; i < extra; i++) sizes[rand.nextInt(k)]++;
        int[][] lists = new int[k][];
        for (int i = 0; i < k; i++) lists[i] = randSortedRow(rand, sizes[i], minV, maxV);
        return lists;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Tightest Common Time Slot/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121811L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new int[][]{{4, 10, 15, 24, 26}, {0, 9, 12, 20}, {5, 18, 22, 30}});
        emit(inDir, outDir, idx++, new int[][]{{5}, {5}});
        emit(inDir, outDir, idx++, new int[][]{{1, 2, 3}, {4, 5, 6}});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, new int[][]{{-100000}, {100000}}); // max width 200000
        emit(inDir, outDir, idx++, new int[][]{{-100000, 100000}, {-100000, 100000}}); // tie -> [-100000, -100000]
        emit(inDir, outDir, idx++, new int[][]{{1, 5, 10}, {3, 7, 12}, {2, 6, 11}}); // tie at width 2 -> [1, 3]
        emit(inDir, outDir, idx++, new int[][]{{10, 20}, {10, 20}, {10, 20}});
        emit(inDir, outDir, idx++, new int[][]{{-50, -20, -10}, {-40, -15}, {-30, -5}});
        emit(inDir, outDir, idx++, new int[][]{{0, 0, 0}, {0, 0}});
        emit(inDir, outDir, idx++, new int[][]{{-10, 0, 10}, {-5, 5}, {0}});
        emit(inDir, outDir, idx++, new int[][]{{1, 100, 200}, {50}, {2, 99, 199}});
        emit(inDir, outDir, idx++, new int[][]{{1, 2, 3, 4}, {10, 11, 12}, {5, 6, 7}, {8, 9}});
        emit(inDir, outDir, idx++, new int[][]{{-100000, -99999}, {-99999, -99998}, {-99999}});
        emit(inDir, outDir, idx++, new int[][]{{99998, 99999, 100000}, {100000}, {99999, 100000}});
        emit(inDir, outDir, idx++, new int[][]{{1, 10, 20}, {2, 11, 21}, {3, 12, 22}, {4, 13, 23}}); // tie-breaking
        emit(inDir, outDir, idx++, new int[][]{{5, 5, 5, 5}, {5, 6}, {4, 5}});

        // 16 - 54: Small & Medium (K = 3 to 500, S up to 10,000)
        for (int i = 0; i < 39; i++) {
            int k = 3 + i * 12;
            int total = Math.max(k + 5, 50 + i * 250);
            int span = (i % 4 == 0) ? 50 : ((i % 4 == 1) ? 5000 : MAX_SLOT);
            emit(inDir, outDir, idx++, randLists(rand, k, total, -span, span));
        }

        // 55 - 89: Large (K = 500 to 3,400, S from 15,000 to 90,000)
        for (int i = 0; i < 35; i++) {
            int k = 500 + i * 82;
            int total = 15000 + i * 2150;
            int span = (i % 3 == 0) ? 2000 : MAX_SLOT;
            emit(inDir, outDir, idx++, randLists(rand, k, total, -span, span));
        }

        // 90 - 99: Max Constraint Stress Cases (K up to 3,500, total slots = 100,000)
        // 90: K = 3500, S = 100,000 full range [-10^5, 10^5]
        emit(inDir, outDir, idx++, randLists(rand, 3500, 100_000, MIN_SLOT, MAX_SLOT));
        // 91: K = 3500, S = 100,000 narrow cluster
        emit(inDir, outDir, idx++, randLists(rand, 3500, 100_000, -500, 500));
        // 92: K = 2, S = 100,000 (50,000 each)
        emit(inDir, outDir, idx++, randLists(rand, 2, 100_000, MIN_SLOT, MAX_SLOT));
        // 93: K = 3500, S = 3500 (1 per dept)
        emit(inDir, outDir, idx++, randLists(rand, 3500, 3500, MIN_SLOT, MAX_SLOT));
        // 94: K = 3500, S = 100,000 all 0s -> 0 0
        emit(inDir, outDir, idx++, randLists(rand, 3500, 100_000, 0, 0));
        // 95: K = 1000, 1 dept has 99,000 slots, 999 have 1 slot
        {
            int[][] lists = new int[1000][];
            lists[0] = randSortedRow(rand, 99_001, MIN_SLOT, MAX_SLOT);
            for (int i = 1; i < 1000; i++) lists[i] = randSortedRow(rand, 1, -100, 100);
            emit(inDir, outDir, idx++, lists);
        }
        // 96 - 99: K = 3500, S = 100,000 varied distributions & negative/positive bounds
        emit(inDir, outDir, idx++, randLists(rand, 3500, 100_000, MIN_SLOT, 0));
        emit(inDir, outDir, idx++, randLists(rand, 3500, 100_000, 0, MAX_SLOT));
        emit(inDir, outDir, idx++, randLists(rand, 3500, 100_000, -10, 10));
        emit(inDir, outDir, idx++, randLists(rand, 3500, 100_000, MIN_SLOT, MAX_SLOT));

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
