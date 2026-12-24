import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.TreeSet;

public class gen {

    private static final int MIN_VAL = -1_000_000_000;
    private static final int MAX_VAL = 1_000_000_000;

    public static long solveBIT(int[] a, int k) {
        int n = a.length;
        int[] unique = a.clone();
        Arrays.sort(unique);
        int u = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || unique[i] != unique[i - 1]) unique[u++] = unique[i];
        }
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) rank[i] = Arrays.binarySearch(unique, 0, u, a[i]) + 1;

        int[] bit = new int[u + 1];
        int target = (k + 1) / 2;
        int maxPow = Integer.highestOneBit(u);
        long total = 0;

        for (int i = 0; i < n; i++) {
            for (int idx = rank[i]; idx <= u; idx += idx & -idx) bit[idx]++;
            if (i >= k) {
                for (int idx = rank[i - k]; idx <= u; idx += idx & -idx) bit[idx]--;
            }
            if (i >= k - 1) {
                int pos = 0, sum = 0;
                for (int step = maxPow; step > 0; step >>= 1) {
                    if (pos + step <= u && sum + bit[pos + step] < target) {
                        pos += step;
                        sum += bit[pos];
                    }
                }
                total += unique[pos];
            }
        }
        return total;
    }

    public static long solveTwoTreeSets(int[] a, int k) {
        Comparator<Integer> cmp = (i, j) -> (a[i] != a[j]) ? Integer.compare(a[i], a[j]) : Integer.compare(i, j);
        TreeSet<Integer> left = new TreeSet<>(cmp);
        TreeSet<Integer> right = new TreeSet<>(cmp);
        int leftTarget = (k + 1) / 2;
        long total = 0;

        for (int i = 0; i < a.length; i++) {
            if (left.isEmpty() || cmp.compare(i, left.last()) <= 0) {
                left.add(i);
            } else {
                right.add(i);
            }

            if (i >= k) {
                int rem = i - k;
                if (!left.remove(rem)) right.remove(rem);
            }

            while (left.size() > leftTarget) right.add(left.pollLast());
            while (left.size() < leftTarget && !right.isEmpty()) left.add(right.pollFirst());

            if (i >= k - 1) {
                total += a[left.last()];
            }
        }
        return total;
    }

    private static void validate(int idx, int[] a, int k) {
        if (a.length < 1 || a.length > 100_000 || k < 1 || k > a.length) {
            throw new IllegalStateException("Bad N/K at " + idx);
        }
        for (int v : a) {
            if (v < MIN_VAL || v > MAX_VAL) throw new IllegalStateException("Bad Ai at " + idx);
        }
    }

    private static void emit(File inDir, File outDir, int idx, int[] a, int k) throws IOException {
        validate(idx, a, k);
        long ans1 = solveBIT(a, k);
        long ans2 = solveTwoTreeSets(a, k);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + ": bit=" + ans1 + ", treeset=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(a.length + " " + k);
            bw.newLine();
            for (int i = 0; i < a.length; i++) {
                if (i > 0) bw.write(' ');
                bw.write(Integer.toString(a[i]));
            }
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Long.toString(ans1));
            bw.newLine();
        }
    }

    private static int[] randArray(Random rand, int n, int minV, int maxV) {
        int[] a = new int[n];
        long span = (long) maxV - (long) minV + 1L;
        for (int i = 0; i < n; i++) {
            long off = (long) (rand.nextDouble() * span);
            if (off >= span) off = span - 1;
            a[i] = (int) (minV + off);
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Rolling Median Total/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121809L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new int[]{1, 3, -1, -3, 5, 3, 6}, 3);
        emit(inDir, outDir, idx++, new int[]{10, 20, 30, 40}, 4);
        emit(inDir, outDir, idx++, new int[]{5, 1, 4, 2, 3}, 2);

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, new int[]{0}, 1);
        emit(inDir, outDir, idx++, new int[]{MIN_VAL}, 1);
        emit(inDir, outDir, idx++, new int[]{MAX_VAL}, 1);
        emit(inDir, outDir, idx++, new int[]{MIN_VAL, MAX_VAL}, 2);
        emit(inDir, outDir, idx++, new int[]{MAX_VAL, MIN_VAL}, 1);
        emit(inDir, outDir, idx++, new int[]{7, 7, 7, 7, 7}, 3);
        emit(inDir, outDir, idx++, new int[]{-5, -5, -5, -5}, 4);
        emit(inDir, outDir, idx++, new int[]{100, 90, 80, 70, 60, 50}, 3);
        emit(inDir, outDir, idx++, new int[]{50, 60, 70, 80, 90, 100}, 4);
        emit(inDir, outDir, idx++, new int[]{1, 4, 2, 4, 2, 4, 1}, 3);
        emit(inDir, outDir, idx++, new int[]{1, 4, 2, 4, 2, 4, 1}, 2);
        emit(inDir, outDir, idx++, new int[]{MIN_VAL, 0, MAX_VAL, MIN_VAL, 0, MAX_VAL}, 5);
        emit(inDir, outDir, idx++, new int[]{-10, -20, -30, -40, -50}, 2);

        // 16 - 54: Small & Medium (N = 20 to 10,000)
        for (int i = 0; i < 39; i++) {
            int n = 20 + i * 255;
            int k;
            if (i % 6 == 0) k = 1;
            else if (i % 6 == 1) k = n;
            else if (i % 6 == 2) k = 2;
            else k = 2 + rand.nextInt(n - 1);
            int[] a = (i % 4 == 0) ? randArray(rand, n, -10, 10)
                    : ((i % 4 == 1) ? randArray(rand, n, MIN_VAL, 0)
                                    : randArray(rand, n, MIN_VAL, MAX_VAL));
            emit(inDir, outDir, idx++, a, k);
        }

        // 55 - 89: Large (N = 15,000 to 90,000)
        for (int i = 0; i < 35; i++) {
            int n = 15000 + i * 2150;
            int k = (i % 5 == 0) ? n / 2 : (1 + rand.nextInt(n));
            int[] a = (i % 3 == 0) ? randArray(rand, n, -100, 100) : randArray(rand, n, MIN_VAL, MAX_VAL);
            emit(inDir, outDir, idx++, a, k);
        }

        // 90 - 99: Max Constraint Stress Cases (N = 100,000)
        // 90: N=100000, K=1 all MAX_VAL (10^14 overflow test!)
        {
            int[] a = new int[100_000];
            Arrays.fill(a, MAX_VAL);
            emit(inDir, outDir, idx++, a, 1);
        }
        // 91: N=100000, K=2 all MIN_VAL (-10^14 overflow test!)
        {
            int[] a = new int[100_000];
            Arrays.fill(a, MIN_VAL);
            emit(inDir, outDir, idx++, a, 2);
        }
        // 92: N=100000, K=50000 strictly increasing full range
        {
            int[] a = new int[100_000];
            for (int i = 0; i < 100_000; i++) a[i] = MIN_VAL + i * 20_000;
            emit(inDir, outDir, idx++, a, 50_000);
        }
        // 93: N=100000, K=50001 strictly decreasing full range
        {
            int[] a = new int[100_000];
            for (int i = 0; i < 100_000; i++) a[i] = MAX_VAL - i * 20_000;
            emit(inDir, outDir, idx++, a, 50_001);
        }
        // 94: N=100000, K=100000 (entire array)
        emit(inDir, outDir, idx++, randArray(rand, 100_000, MIN_VAL, MAX_VAL), 100_000);
        // 95: N=100000, K=99999
        emit(inDir, outDir, idx++, randArray(rand, 100_000, MIN_VAL, MAX_VAL), 99_999);
        // 96 - 99: N=100000, varied K with random/duplicate distributions
        int[] stressK = {1000, 25000, 50000, 75001};
        for (int i = 0; i < 4; i++) {
            int[] a = (i % 2 == 0) ? randArray(rand, 100_000, MIN_VAL, MAX_VAL)
                                   : randArray(rand, 100_000, -5, 5);
            emit(inDir, outDir, idx++, a, stressK[i]);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
