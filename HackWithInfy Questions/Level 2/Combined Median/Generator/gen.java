import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class gen {

    private static final int MIN_VAL = -1_000_000_000;
    private static final int MAX_VAL = 1_000_000_000;

    public static long findTwiceMedianBinarySearch(int[] a, int[] b) {
        if (a.length > b.length) {
            return findTwiceMedianBinarySearch(b, a);
        }
        int n = a.length;
        int m = b.length;
        int leftHalf = (n + m + 1) / 2;
        int low = 0;
        int high = n;

        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = leftHalf - cut1;

            int l1 = (cut1 == 0) ? Integer.MIN_VALUE : a[cut1 - 1];
            int l2 = (cut2 == 0) ? Integer.MIN_VALUE : b[cut2 - 1];
            int r1 = (cut1 == n) ? Integer.MAX_VALUE : a[cut1];
            int r2 = (cut2 == m) ? Integer.MAX_VALUE : b[cut2];

            if (l1 <= r2 && l2 <= r1) {
                if (((n + m) & 1) == 1) {
                    return 2L * Math.max(l1, l2);
                } else {
                    return (long) Math.max(l1, l2) + (long) Math.min(r1, r2);
                }
            } else if (l1 > r2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }
        throw new IllegalStateException("Binary search failed");
    }

    public static long findTwiceMedianLinear(int[] a, int[] b) {
        int n = a.length;
        int m = b.length;
        int total = n + m;
        int target1 = (total - 1) / 2;
        int target2 = total / 2;

        int i = 0, j = 0, k = 0;
        int val1 = 0, val2 = 0;
        while (k <= target2) {
            int pick;
            if (i < n && (j >= m || a[i] <= b[j])) {
                pick = a[i++];
            } else {
                pick = b[j++];
            }
            if (k == target1) val1 = pick;
            if (k == target2) val2 = pick;
            k++;
        }
        return (long) val1 + (long) val2;
    }

    private static int[] randomSortedArray(Random rand, int len, int minV, int maxV) {
        int[] arr = new int[len];
        long span = (long) maxV - (long) minV + 1L;
        for (int i = 0; i < len; i++) {
            long offset = (long) (rand.nextDouble() * span);
            if (offset >= span) offset = span - 1;
            arr[i] = (int) (minV + offset);
        }
        Arrays.sort(arr);
        return arr;
    }

    private static int[] constantArray(int len, int val) {
        int[] arr = new int[len];
        Arrays.fill(arr, val);
        return arr;
    }

    private static void validateCase(int idx, int[] a, int[] b) {
        if (a.length < 1 || a.length > 1_000_000 || b.length < 1 || b.length > 1_000_000) {
            throw new IllegalStateException("Invalid length at case " + idx);
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] < MIN_VAL || a[i] > MAX_VAL) {
                throw new IllegalStateException("A out of bounds at case " + idx + ": " + a[i]);
            }
            if (i > 0 && a[i] < a[i - 1]) {
                throw new IllegalStateException("A not sorted at case " + idx);
            }
        }
        for (int i = 0; i < b.length; i++) {
            if (b[i] < MIN_VAL || b[i] > MAX_VAL) {
                throw new IllegalStateException("B out of bounds at case " + idx + ": " + b[i]);
            }
            if (i > 0 && b[i] < b[i - 1]) {
                throw new IllegalStateException("B not sorted at case " + idx);
            }
        }
    }

    private static void writeArrayLine(BufferedWriter bw, int[] arr) throws IOException {
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) bw.write(' ');
            bw.write(Integer.toString(arr[i]));
        }
        bw.newLine();
    }

    static class TestCase {
        int[] a;
        int[] b;

        TestCase(int[] a, int[] b) {
            this.a = a;
            this.b = b;
        }
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Combined Median/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        List<TestCase> cases = new ArrayList<>(100);
        Random rand = new Random(2026121802L);

        // 00 - 02: Official Snapshot Sample Cases
        cases.add(new TestCase(new int[]{1, 3}, new int[]{2, 4}));
        cases.add(new TestCase(new int[]{1, 2}, new int[]{3}));
        cases.add(new TestCase(new int[]{5}, new int[]{5}));

        // 03 - 15: Small Edge & Corner Cases
        cases.add(new TestCase(new int[]{MIN_VAL}, new int[]{MIN_VAL}));
        cases.add(new TestCase(new int[]{MAX_VAL}, new int[]{MAX_VAL}));
        cases.add(new TestCase(new int[]{MIN_VAL}, new int[]{MAX_VAL}));
        cases.add(new TestCase(new int[]{2}, new int[]{1, 3}));
        cases.add(new TestCase(new int[]{0}, new int[]{1, 3}));
        cases.add(new TestCase(new int[]{5}, new int[]{1, 3}));
        cases.add(new TestCase(new int[]{-5, -3, -1}, new int[]{-6, -4, -2}));
        cases.add(new TestCase(new int[]{-10, 0, 10}, new int[]{-5, 5}));
        cases.add(new TestCase(new int[]{1, 1, 1, 1}, new int[]{1, 1, 1, 1}));
        cases.add(new TestCase(new int[]{100}, new int[]{1, 2, 3, 4, 5, 6}));
        cases.add(new TestCase(new int[]{1, 2, 3, 4, 5, 6}, new int[]{-100}));
        cases.add(new TestCase(new int[]{1, 3, 5, 7, 9}, new int[]{2, 4, 6, 8, 10}));
        cases.add(new TestCase(new int[]{1, 2, 3, 4}, new int[]{10, 20, 30, 40, 50}));

        // 16 - 39: Small-to-Medium Cases (N, M from 2 to 5,000)
        int[][] medPairs = {
            {2, 5}, {7, 3}, {10, 10}, {15, 16}, {25, 25}, {30, 41},
            {50, 50}, {75, 100}, {120, 80}, {150, 151}, {200, 200}, {250, 300},
            {400, 399}, {500, 500}, {750, 250}, {1000, 1000}, {1200, 1500}, {1800, 1801},
            {2000, 2000}, {2500, 1000}, {3000, 3001}, {3500, 4000}, {4500, 4500}, {5000, 5000}
        };
        for (int i = 0; i < medPairs.length; i++) {
            int n = medPairs[i][0];
            int m = medPairs[i][1];
            int mode = i % 5;
            if (mode == 0) {
                cases.add(new TestCase(randomSortedArray(rand, n, MIN_VAL, MAX_VAL),
                                       randomSortedArray(rand, m, MIN_VAL, MAX_VAL)));
            } else if (mode == 1) {
                // Disjoint A < B
                cases.add(new TestCase(randomSortedArray(rand, n, -100000, 0),
                                       randomSortedArray(rand, m, 1, 100000)));
            } else if (mode == 2) {
                // Disjoint B < A
                cases.add(new TestCase(randomSortedArray(rand, n, 1000, 200000),
                                       randomSortedArray(rand, m, -200000, 999)));
            } else if (mode == 3) {
                // Heavy duplicates
                cases.add(new TestCase(randomSortedArray(rand, n, -10, 10),
                                       randomSortedArray(rand, m, -10, 10)));
            } else {
                // Negative domain only
                cases.add(new TestCase(randomSortedArray(rand, n, MIN_VAL, -1),
                                       randomSortedArray(rand, m, MIN_VAL, -1)));
            }
        }

        // 40 - 69: Medium-to-Large Cases (N, M from 10,000 to 200,000)
        int[][] largePairs = {
            {10000, 10000}, {12000, 15001}, {18000, 18000}, {25000, 10000}, {30000, 30001},
            {35000, 40000}, {45000, 45000}, {50000, 50001}, {60000, 40000}, {70000, 70000},
            {80000, 80001}, {90000, 60000}, {100000, 100000}, {110000, 110001}, {120000, 80000},
            {130000, 130000}, {140000, 140001}, {150000, 100000}, {160000, 160000}, {170000, 170001},
            {180000, 150000}, {190000, 190000}, {200000, 200001}, {1, 100000}, {100000, 1},
            {150000, 50000}, {50000, 150000}, {175000, 175000}, {199999, 200000}, {200000, 200000}
        };
        for (int i = 0; i < largePairs.length; i++) {
            int n = largePairs[i][0];
            int m = largePairs[i][1];
            if (i % 4 == 0) {
                cases.add(new TestCase(randomSortedArray(rand, n, MIN_VAL, MAX_VAL),
                                       randomSortedArray(rand, m, MIN_VAL, MAX_VAL)));
            } else if (i % 4 == 1) {
                cases.add(new TestCase(randomSortedArray(rand, n, -500000, 500000),
                                       randomSortedArray(rand, m, -500000, 500000)));
            } else if (i % 4 == 2) {
                cases.add(new TestCase(randomSortedArray(rand, n, MIN_VAL, 0),
                                       randomSortedArray(rand, m, 0, MAX_VAL)));
            } else {
                cases.add(new TestCase(randomSortedArray(rand, n, -50, 50),
                                       randomSortedArray(rand, m, -50, 50)));
            }
        }

        // 70 - 89: Very Large Cases (N, M from 250,000 to 600,000)
        int[][] vLargePairs = {
            {250000, 250000}, {250000, 250001}, {300000, 200000}, {300000, 300000},
            {320000, 320001}, {350000, 350000}, {380000, 300000}, {400000, 400000},
            {400000, 400001}, {450000, 450000}, {480000, 480001}, {500000, 500000},
            {500000, 250000}, {520000, 520001}, {550000, 550000}, {580000, 580001},
            {600000, 600000}, {1, 600000}, {600000, 1}, {599999, 600000}
        };
        for (int i = 0; i < vLargePairs.length; i++) {
            int n = vLargePairs[i][0];
            int m = vLargePairs[i][1];
            if (i % 3 == 0) {
                cases.add(new TestCase(randomSortedArray(rand, n, MIN_VAL, MAX_VAL),
                                       randomSortedArray(rand, m, MIN_VAL, MAX_VAL)));
            } else if (i % 3 == 1) {
                cases.add(new TestCase(randomSortedArray(rand, n, MIN_VAL, -10),
                                       randomSortedArray(rand, m, 10, MAX_VAL)));
            } else {
                cases.add(new TestCase(randomSortedArray(rand, n, 100, 1000000),
                                       randomSortedArray(rand, m, -1000000, 99)));
            }
        }

        // 90 - 99: Max Constraint Stress Cases (N, M up to 1,000,000)
        // 90: 1M + 1M interleaved full range
        cases.add(new TestCase(randomSortedArray(rand, 1_000_000, MIN_VAL, MAX_VAL),
                               randomSortedArray(rand, 1_000_000, MIN_VAL, MAX_VAL)));
        // 91: 1M + 999,999 odd total full range
        cases.add(new TestCase(randomSortedArray(rand, 1_000_000, MIN_VAL, MAX_VAL),
                               randomSortedArray(rand, 999_999, MIN_VAL, MAX_VAL)));
        // 92: 1 + 1M skewed
        cases.add(new TestCase(new int[]{0},
                               randomSortedArray(rand, 1_000_000, MIN_VAL, MAX_VAL)));
        // 93: 1M + 1 skewed
        cases.add(new TestCase(randomSortedArray(rand, 1_000_000, MIN_VAL, MAX_VAL),
                               new int[]{999_999_999}));
        // 94: 1M + 1M completely disjoint A <= B
        cases.add(new TestCase(randomSortedArray(rand, 1_000_000, MIN_VAL, 0),
                               randomSortedArray(rand, 1_000_000, 1, MAX_VAL)));
        // 95: 1M + 1M completely disjoint B <= A
        cases.add(new TestCase(randomSortedArray(rand, 1_000_000, 1, MAX_VAL),
                               randomSortedArray(rand, 1_000_000, MIN_VAL, 0)));
        // 96: 1M all -10^9 + 1M all +10^9 -> 0
        cases.add(new TestCase(constantArray(1_000_000, MIN_VAL),
                               constantArray(1_000_000, MAX_VAL)));
        // 97: 1M all +10^9 + 1M all +10^9 -> 2000000000
        cases.add(new TestCase(constantArray(1_000_000, MAX_VAL),
                               constantArray(1_000_000, MAX_VAL)));
        // 98: 999,999 all -10^9 + 1M all -10^9 -> -2000000000
        cases.add(new TestCase(constantArray(999_999, MIN_VAL),
                               constantArray(1_000_000, MIN_VAL)));
        // 99: 1M + 1M duplicate blocks in narrow & wide ranges
        cases.add(new TestCase(randomSortedArray(rand, 1_000_000, -100, 100),
                               randomSortedArray(rand, 1_000_000, -100, 100)));

        if (cases.size() != 100) {
            throw new IllegalStateException("Expected 100 cases, got " + cases.size());
        }

        System.out.println("Total test cases prepared: " + cases.size());

        for (int i = 0; i < cases.size(); i++) {
            TestCase tc = cases.get(i);
            validateCase(i, tc.a, tc.b);

            long ansBS = findTwiceMedianBinarySearch(tc.a, tc.b);
            long ansLin = findTwiceMedianLinear(tc.a, tc.b);
            if (ansBS != ansLin) {
                throw new IllegalStateException("Solver mismatch at case " + i + ": bs=" + ansBS + ", lin=" + ansLin);
            }

            String idxStr = String.format("%02d", i);
            File inFile = new File(inDir, "input" + idxStr + ".txt");
            File outFile = new File(outDir, "output" + idxStr + ".txt");

            try (BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(new BufferedOutputStream(new FileOutputStream(inFile), 1 << 16), StandardCharsets.UTF_8),
                    1 << 16)) {
                bw.write(tc.a.length + " " + tc.b.length);
                bw.newLine();
                writeArrayLine(bw, tc.a);
                writeArrayLine(bw, tc.b);
            }

            try (BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(new BufferedOutputStream(new FileOutputStream(outFile)), StandardCharsets.UTF_8))) {
                bw.write(Long.toString(ansBS));
                bw.newLine();
            }

            // Free large arrays immediately to keep peak memory low
            cases.set(i, null);
        }

        System.out.println("All 100 test cases generated and cross-verified successfully.");
    }
}
