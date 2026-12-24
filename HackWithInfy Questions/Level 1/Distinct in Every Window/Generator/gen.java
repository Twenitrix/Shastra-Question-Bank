import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final int TOTAL_TESTS = 100;
    private static final int MAX_N = 200_000;
    private static final int MAX_VAL = 1_000_000_000;

    public static void main(String[] args) throws IOException {
        File baseDir = resolveTestcasesDir();
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        if (!inputDir.exists() && !inputDir.mkdirs()) {
            throw new IOException("Failed to create input directory: " + inputDir);
        }
        if (!outputDir.exists() && !outputDir.mkdirs()) {
            throw new IOException("Failed to create output directory: " + outputDir);
        }

        Random rng = new Random(20260904L);

        for (int tc = 0; tc < TOTAL_TESTS; tc++) {
            TestCase data = buildTestCase(tc, rng);
            int[] ans = solve(data.n, data.k, data.a);

            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            try (PrintWriter inOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile), 1 << 16))) {
                inOut.println(data.n + " " + data.k);
                writeIntArray(inOut, data.a, data.n);
            }
            try (PrintWriter outOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile), 1 << 16))) {
                writeIntArray(outOut, ans, ans.length);
            }
        }
        System.out.println("Generated " + TOTAL_TESTS + " testcases for Distinct in Every Window.");
    }

    private static void writeIntArray(PrintWriter out, int[] arr, int len) {
        StringBuilder sb = new StringBuilder(1 << 15);
        for (int i = 0; i < len; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(arr[i]);
            if (sb.length() >= (1 << 14)) {
                out.print(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            out.print(sb.toString());
        }
        out.println();
    }

    private static File resolveTestcasesDir() {
        File cwd = new File(".").getAbsoluteFile();
        if ("Generator".equals(cwd.getName()) || new File("gen.java").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static int[] solve(int n, int k, int[] raw) {
        int[] a = raw.clone();
        int[] sorted = raw.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }
        for (int i = 0; i < n; i++) {
            a[i] = Arrays.binarySearch(sorted, 0, m, a[i]);
        }

        int[] freq = new int[m];
        int distinct = 0;
        for (int i = 0; i < k; i++) {
            if (freq[a[i]]++ == 0) {
                distinct++;
            }
        }

        int[] res = new int[n - k + 1];
        res[0] = distinct;
        for (int i = k; i < n; i++) {
            if (--freq[a[i - k]] == 0) {
                distinct--;
            }
            if (freq[a[i]]++ == 0) {
                distinct++;
            }
            res[i - k + 1] = distinct;
        }
        return res;
    }

    private static final class TestCase {
        final int n;
        final int k;
        final int[] a;

        TestCase(int n, int k, int[] a) {
            this.n = n;
            this.k = k;
            this.a = a;
        }
    }

    private static TestCase buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return new TestCase(7, 3, new int[]{1, 2, 1, 3, 4, 2, 3});
        if (tc == 1) return new TestCase(4, 4, new int[]{5, 5, 5, 5});
        if (tc == 2) return new TestCase(5, 1, new int[]{1, 2, 3, 4, 5});

        // 03..19: Edge / Base cases
        switch (tc) {
            case 3: return new TestCase(1, 1, new int[]{1});
            case 4: return new TestCase(1, 1, new int[]{MAX_VAL});
            case 5: return new TestCase(2, 1, new int[]{10, 10});
            case 6: return new TestCase(2, 2, new int[]{10, 20});
            case 7: return new TestCase(6, 6, new int[]{1, 2, 3, 4, 5, 6});
            case 8: return new TestCase(6, 6, new int[]{MAX_VAL, 1, MAX_VAL, 2, MAX_VAL, 3});
            case 9: return new TestCase(8, 2, new int[]{1, 1, 2, 2, 3, 3, 4, 4});
            case 10: return new TestCase(8, 3, new int[]{1, 2, 1, 2, 1, 2, 1, 2});
            case 11: return new TestCase(10, 5, new int[]{1, 2, 3, 4, 5, 5, 4, 3, 2, 1});
            case 12: return new TestCase(10, 4, new int[]{MAX_VAL, MAX_VAL - 1, MAX_VAL, MAX_VAL - 2, 1, 1, 2, 3, MAX_VAL, 1});
            case 13: return new TestCase(15, 7, periodicArray(15, 3, MAX_VAL));
            case 14: return new TestCase(15, 7, increasingArray(15, MAX_VAL - 20));
            case 15: return new TestCase(20, 19, randomFromPool(20, new int[]{1, 10, 100, 1000, MAX_VAL}, rng));
            case 16: return new TestCase(50, 1, randomArray(50, 1, 5, rng));
            case 17: return new TestCase(50, 50, randomArray(50, 1, MAX_VAL, rng));
            case 18: return new TestCase(100, 25, randomArray(100, 1, 10, rng));
            case 19: return new TestCase(100, 25, randomArray(100, 1, MAX_VAL, rng));
            default: break;
        }

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int n;
            if (tc < 35) {
                n = 50 + rng.nextInt(500);
            } else if (tc < 55) {
                n = 1000 + rng.nextInt(15000);
            } else {
                n = 20000 + rng.nextInt(80000);
            }
            int k;
            if (tc % 6 == 0) k = 1;
            else if (tc % 6 == 1) k = n;
            else if (tc % 6 == 2) k = Math.max(1, n / 2);
            else k = 1 + rng.nextInt(n);

            if (tc % 5 == 0) {
                // Small value pool (heavy duplicates)
                int poolSize = 2 + rng.nextInt(Math.min(100, k + 1));
                int[] pool = randomArray(poolSize, 1, MAX_VAL, rng);
                return new TestCase(n, k, randomFromPool(n, pool, rng));
            }
            if (tc % 5 == 1) {
                // Distinct values 1..n shuffled
                return new TestCase(n, k, shuffledRange(n, rng));
            }
            return new TestCase(n, k, randomArray(n, 1, MAX_VAL, rng));
        }

        // 70..99: Pathological & max-constraint boundary cases (N = 200,000)
        int n = MAX_N;
        if (tc == 70) {
            // All equal at MAX_VAL, K = N/2
            int[] a = new int[n];
            Arrays.fill(a, MAX_VAL);
            return new TestCase(n, n / 2, a);
        }
        if (tc == 71) {
            // All distinct, sorted ascending, K = 100000
            return new TestCase(n, 100_000, increasingArray(n, 1));
        }
        if (tc == 72) {
            // All distinct, sorted descending, K = 100000
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = MAX_VAL - i;
            return new TestCase(n, 100_000, a);
        }
        if (tc == 73) {
            // K = 1 at max N
            return new TestCase(n, 1, randomArray(n, 1, MAX_VAL, rng));
        }
        if (tc == 74) {
            // K = N at max N (all distinct)
            return new TestCase(n, n, shuffledRange(n, rng));
        }
        if (tc == 75) {
            // K = N - 1 at max N
            return new TestCase(n, n - 1, randomArray(n, 1, 50_000, rng));
        }
        if (tc == 76) {
            // Periodic 1000 distinct values with K = 1000
            return new TestCase(n, 1000, periodicArray(n, 1000, MAX_VAL - 5000));
        }
        if (tc == 77) {
            // Organ-pipe array (ascending then descending)
            int[] a = new int[n];
            for (int i = 0; i < n / 2; i++) a[i] = i + 1;
            for (int i = n / 2; i < n; i++) a[i] = n - i;
            return new TestCase(n, 50_000, a);
        }
        if (tc == 78) {
            // Only 2 distinct extreme values alternating
            return new TestCase(n, 77_777, periodicArray(n, 2, MAX_VAL - 1));
        }
        if (tc == 79) {
            // First half all equal, second half all distinct
            int[] a = new int[n];
            for (int i = 0; i < n / 2; i++) a[i] = 42;
            for (int i = n / 2; i < n; i++) a[i] = i + 1000;
            return new TestCase(n, 25_000, a);
        }
        if (tc < 90) {
            // Heavy collisions from small pool of huge values
            int poolSize = 5 + (tc - 80) * 500;
            int[] pool = randomArray(poolSize, 1, MAX_VAL, rng);
            int k = 1 + rng.nextInt(n);
            return new TestCase(n, k, randomFromPool(n, pool, rng));
        }
        // 90..99: Full N = 200,000 random stress tests
        int k;
        if (tc == 90) k = 2;
        else if (tc == 91) k = n / 2;
        else if (tc == 92) k = n - 2;
        else k = 1 + rng.nextInt(n);
        return new TestCase(n, k, randomArray(n, 1, (tc % 2 == 0) ? MAX_VAL : 100_000, rng));
    }

    private static int[] randomArray(int n, int minVal, int maxVal, Random rng) {
        int[] a = new int[n];
        int range = maxVal - minVal + 1;
        for (int i = 0; i < n; i++) {
            a[i] = minVal + rng.nextInt(range);
        }
        return a;
    }

    private static int[] randomFromPool(int n, int[] pool, Random rng) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = pool[rng.nextInt(pool.length)];
        }
        return a;
    }

    private static int[] periodicArray(int n, int period, int base) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = base + (i % period);
        }
        return a;
    }

    private static int[] increasingArray(int n, int start) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = start + i;
        }
        return a;
    }

    private static int[] shuffledRange(int n, Random rng) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = i + 1;
        }
        for (int i = n - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        return a;
    }
}
