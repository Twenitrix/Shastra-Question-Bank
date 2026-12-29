import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;

public class gen {
    private static final int MAX_VAL = 1_000_000_000;
    private static final int MAX_TOTAL = 10_000;

    private static String solve(int[][] towers) {
        int n = towers.length;
        int total = 0;
        for (int[] t : towers) {
            total += t.length;
        }
        int[] sorted = new int[total];
        int pos = 0;
        for (int[] t : towers) {
            for (int v : t) {
                sorted[pos++] = v;
            }
        }
        Arrays.sort(sorted);

        int splits = 0;
        for (int[] t : towers) {
            for (int j = 0; j + 1 < t.length; j++) {
                int r1 = Arrays.binarySearch(sorted, t[j]);
                int r2 = Arrays.binarySearch(sorted, t[j + 1]);
                if (r2 != r1 + 1) {
                    splits++;
                }
            }
        }
        int combines = n + splits - 1;
        return splits + " " + combines + "\n";
    }

    private static String formatInput(int[][] towers) {
        StringBuilder sb = new StringBuilder();
        sb.append(towers.length).append('\n');
        for (int[] t : towers) {
            sb.append(t.length);
            for (int v : t) {
                sb.append(' ').append(v);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private static int[] generateDistinctValues(int count, boolean dense, Random rng) {
        int[] vals = new int[count];
        if (dense) {
            int start = 1 + rng.nextInt(Math.max(1, MAX_VAL - count - 5));
            if (rng.nextInt(3) == 0) {
                start = 1;
            }
            for (int i = 0; i < count; i++) {
                vals[i] = start + i;
            }
        } else {
            HashSet<Integer> used = new HashSet<>(count * 2);
            for (int i = 0; i < count; i++) {
                int v;
                do {
                    v = 1 + rng.nextInt(MAX_VAL);
                } while (!used.add(v));
                vals[i] = v;
            }
            Arrays.sort(vals);
        }
        return vals;
    }

    private static void shuffle(int[] arr, Random rng) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

    private static int[][] partitionIntoTowers(int[] order, int n, Random rng) {
        int total = order.length;
        int[][] towers = new int[n][];
        int[] sizes = new int[n];
        Arrays.fill(sizes, 1);
        int rem = total - n;
        for (int i = 0; i < rem; i++) {
            sizes[rng.nextInt(n)]++;
        }
        int pos = 0;
        for (int i = 0; i < n; i++) {
            towers[i] = new int[sizes[i]];
            for (int j = 0; j < sizes[i]; j++) {
                towers[i][j] = order[pos++];
            }
        }
        return towers;
    }

    private static int[][] buildTest(int idx, Random rng) {
        if (idx == 0) {
            return new int[][] {
                {1, 2, 5},
                {3, 4},
                {6}
            };
        }
        if (idx == 1) {
            return new int[][] {
                {2, 1},
                {4, 3}
            };
        }
        if (idx == 2) {
            return new int[][] {{42}};
        }
        if (idx == 3) {
            return new int[][] {{1, 2, 3, 4, 5}};
        }
        if (idx == 4) {
            return new int[][] {{5, 4, 3, 2, 1}};
        }
        if (idx == 5) {
            return new int[][] {{10, 20, 30, 40, 50}};
        }
        if (idx == 6) {
            return new int[][] {{1, 3, 5}, {2, 4, 6}};
        }
        if (idx == 7) {
            return new int[][] {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        }
        if (idx == 8) {
            return new int[][] {{1}, {MAX_VAL}, {500_000_000}};
        }
        if (idx == 9) {
            return new int[][] {{1, 2, 4, 3}, {5, 6, 8, 7}};
        }
        if (idx >= 10 && idx <= 19) {
            int total = 3 + rng.nextInt(18);
            int n = 1 + rng.nextInt(total);
            int[] sorted = generateDistinctValues(total, idx % 2 == 0, rng);
            shuffle(sorted, rng);
            return partitionIntoTowers(sorted, n, rng);
        }
        if (idx >= 20 && idx <= 69) {
            int total = 50 + rng.nextInt(idx < 45 ? 500 : 4000);
            int n;
            int mode = idx % 5;
            if (mode == 0) {
                n = 1 + rng.nextInt(Math.max(1, total / 10));
            } else if (mode == 1) {
                n = Math.max(1, total / 2 + rng.nextInt(Math.max(1, total / 2)));
            } else {
                n = 1 + rng.nextInt(total);
            }
            int[] vals = generateDistinctValues(total, mode % 2 == 0, rng);
            if (mode == 2) {
                // Keep runs partially intact
                int[] order = new int[total];
                int p = 0;
                int blockSize = 2 + rng.nextInt(10);
                int numBlocks = (total + blockSize - 1) / blockSize;
                int[] blockIdx = new int[numBlocks];
                for (int i = 0; i < numBlocks; i++) {
                    blockIdx[i] = i;
                }
                shuffle(blockIdx, rng);
                for (int bi : blockIdx) {
                    int start = bi * blockSize;
                    int end = Math.min(total, start + blockSize);
                    for (int j = start; j < end; j++) {
                        order[p++] = vals[j];
                    }
                }
                return partitionIntoTowers(order, n, rng);
            }
            shuffle(vals, rng);
            return partitionIntoTowers(vals, n, rng);
        }
        // 70..99: Worst-case & max constraints
        if (idx == 70) {
            int[][] towers = new int[MAX_TOTAL][1];
            for (int i = 0; i < MAX_TOTAL; i++) {
                towers[i][0] = MAX_VAL - i;
            }
            return towers;
        }
        if (idx == 71) {
            int[] t = new int[MAX_TOTAL];
            for (int i = 0; i < MAX_TOTAL; i++) {
                t[i] = i + 1;
            }
            return new int[][] {t};
        }
        if (idx == 72) {
            int[] t = new int[MAX_TOTAL];
            for (int i = 0; i < MAX_TOTAL; i++) {
                t[i] = MAX_VAL - i;
            }
            return new int[][] {t};
        }
        if (idx == 73) {
            int[] t1 = new int[MAX_TOTAL / 2];
            int[] t2 = new int[MAX_TOTAL / 2];
            for (int i = 0; i < MAX_TOTAL / 2; i++) {
                t1[i] = 2 * i + 1;
                t2[i] = 2 * i + 2;
            }
            return new int[][] {t1, t2};
        }
        if (idx == 74) {
            int[] vals = generateDistinctValues(MAX_TOTAL, false, rng);
            shuffle(vals, rng);
            return new int[][] {vals};
        }
        if (idx == 75) {
            int[] vals = generateDistinctValues(MAX_TOTAL, false, rng);
            int[][] towers = new int[MAX_TOTAL][1];
            for (int i = 0; i < MAX_TOTAL; i++) {
                towers[i][0] = vals[i];
            }
            return towers;
        }
        int total = MAX_TOTAL;
        int n;
        if (idx % 4 == 0) {
            n = 1;
        } else if (idx % 4 == 1) {
            n = 10 + rng.nextInt(90);
        } else if (idx % 4 == 2) {
            n = 1000 + rng.nextInt(2000);
        } else {
            n = 5000 + rng.nextInt(5000);
        }
        int[] vals = generateDistinctValues(total, idx % 2 == 0, rng);
        if (idx % 3 != 0) {
            shuffle(vals, rng);
        } else {
            // reverse
            for (int l = 0, r = total - 1; l < r; l++, r--) {
                int tmp = vals[l];
                vals[l] = vals[r];
                vals[r] = tmp;
            }
        }
        return partitionIntoTowers(vals, n, rng);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = args.length > 0 ? args[0] : "../Testcases";
        File inDir = new File(baseDir, "Input");
        File outDir = new File(baseDir, "Output");
        if (!inDir.exists() && !inDir.mkdirs()) {
            throw new IOException("Cannot create " + inDir.getAbsolutePath());
        }
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new IOException("Cannot create " + outDir.getAbsolutePath());
        }

        Random rng = new Random(17730005L);
        for (int idx = 0; idx < 100; idx++) {
            int[][] towers = buildTest(idx, rng);
            String input = formatInput(towers);
            String output = solve(towers);
            String name = String.format("%02d.txt", idx);

            try (BufferedWriter iw = new BufferedWriter(new FileWriter(new File(inDir, "input" + name)))) {
                iw.write(input);
            }
            try (BufferedWriter ow = new BufferedWriter(new FileWriter(new File(outDir, "output" + name)))) {
                ow.write(output);
            }
        }
        System.out.println("Generated 100 testcases for Easy Assembly in " + baseDir);
    }
}
