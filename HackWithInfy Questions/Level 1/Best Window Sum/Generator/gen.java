import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class gen {
    private static final int TOTAL_TESTS = 100;
    private static final int MAX_N = 1_000_000;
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

        Random rng = new Random(20260702L);

        for (int tc = 0; tc < TOTAL_TESTS; tc++) {
            TestCase data = buildTestCase(tc, rng);
            long ans = solve(data.n, data.k, data.a);

            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            try (PrintWriter inOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile), 1 << 16))) {
                inOut.print(data.n);
                inOut.print(' ');
                inOut.println(data.k);
                StringBuilder sb = new StringBuilder(1 << 15);
                for (int i = 0; i < data.n; i++) {
                    if (i > 0) {
                        sb.append(' ');
                    }
                    sb.append(data.a[i]);
                    if (sb.length() >= (1 << 14)) {
                        inOut.print(sb.toString());
                        sb.setLength(0);
                    }
                }
                if (sb.length() > 0) {
                    inOut.print(sb.toString());
                }
                inOut.println();
            }

            try (PrintWriter outOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile)))) {
                outOut.println(ans);
            }
        }
        System.out.println("Generated " + TOTAL_TESTS + " testcases for Best Window Sum.");
    }

    private static File resolveTestcasesDir() {
        File cwd = new File(".").getAbsoluteFile();
        if ("Generator".equals(cwd.getName()) || new File("gen.java").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static long solve(int n, int k, int[] a) {
        long sum = 0L;
        for (int i = 0; i < k; i++) {
            sum += a[i];
        }
        long best = sum;
        for (int i = k; i < n; i++) {
            sum += (long) a[i] - a[i - k];
            if (sum > best) {
                best = sum;
            }
        }
        return best;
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
        if (tc == 0) return new TestCase(6, 3, new int[]{1, -2, 3, 4, -1, 2});
        if (tc == 1) return new TestCase(3, 3, new int[]{-1, -2, -3});
        if (tc == 2) return new TestCase(5, 1, new int[]{4, 9, 2, 9, 1});

        // 03..19: Edge / Base cases
        switch (tc) {
            case 3: return new TestCase(1, 1, new int[]{0});
            case 4: return new TestCase(1, 1, new int[]{-MAX_VAL});
            case 5: return new TestCase(1, 1, new int[]{MAX_VAL});
            case 6: return new TestCase(5, 5, new int[]{MAX_VAL, MAX_VAL, MAX_VAL, MAX_VAL, MAX_VAL});
            case 7: return new TestCase(5, 5, new int[]{-MAX_VAL, -MAX_VAL, -MAX_VAL, -MAX_VAL, -MAX_VAL});
            case 8: return new TestCase(6, 2, new int[]{10, -100, -100, -100, 5, 4});
            case 9: return new TestCase(6, 2, new int[]{-100, -100, 10, 5, -100, -100});
            case 10: return new TestCase(6, 2, new int[]{-100, -100, -100, -100, 8, 9});
            case 11: return new TestCase(7, 3, new int[]{0, 0, 0, 0, 0, 0, 0});
            case 12: return new TestCase(8, 4, new int[]{-1000, -500, -200, -100, -50, -300, -400, -500});
            case 13: return new TestCase(10, 1, new int[]{-5, -10, -2, -8, -1, -9, -3, -7, -4, -6});
            case 14: return new TestCase(10, 9, new int[]{100, -1, -1, -1, -1, -1, -1, -1, -1, 200});
            case 15: return new TestCase(12, 4, new int[]{MAX_VAL, -MAX_VAL, MAX_VAL, -MAX_VAL, MAX_VAL, MAX_VAL, MAX_VAL, MAX_VAL, -MAX_VAL, MAX_VAL, -MAX_VAL, MAX_VAL});
            case 16: return new TestCase(20, 10, randomArray(20, -100, 100, rng));
            case 17: return new TestCase(50, 1, randomArray(50, -MAX_VAL, -1, rng));
            case 18: return new TestCase(100, 100, randomArray(100, -MAX_VAL, MAX_VAL, rng));
            case 19: return new TestCase(100, 50, alternatingArray(100, MAX_VAL, -MAX_VAL));
            default: break;
        }

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int n;
            if (tc < 35) {
                n = 50 + rng.nextInt(500);
            } else if (tc < 55) {
                n = 1000 + rng.nextInt(20000);
            } else {
                n = 20000 + rng.nextInt(180000);
            }
            int k;
            if (tc % 5 == 0) {
                k = 1;
            } else if (tc % 5 == 1) {
                k = n;
            } else if (tc % 5 == 2) {
                k = Math.max(1, n / 2);
            } else {
                k = 1 + rng.nextInt(n);
            }

            if (tc % 6 == 0) {
                // All negative
                return new TestCase(n, k, randomArray(n, -MAX_VAL, -1, rng));
            }
            if (tc % 6 == 1) {
                // Large positive/negative extremes
                return new TestCase(n, k, randomArray(n, -MAX_VAL, MAX_VAL, rng));
            }
            return new TestCase(n, k, randomArray(n, -1_000_000, 1_000_000, rng));
        }

        // 70..99: Pathological & max-constraint boundary cases (N = 10^6)
        int n = MAX_N;
        if (tc == 70) {
            // Max positive answer: 10^6 * 10^9 = 10^15
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = MAX_VAL;
            return new TestCase(n, n, a);
        }
        if (tc == 71) {
            // Max negative answer: -10^15
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = -MAX_VAL;
            return new TestCase(n, n, a);
        }
        if (tc == 72) {
            // K = 1 at max N
            return new TestCase(n, 1, randomArray(n, -MAX_VAL, MAX_VAL, rng));
        }
        if (tc == 73) {
            // K = N - 1 at max N
            return new TestCase(n, n - 1, randomArray(n, -MAX_VAL, MAX_VAL, rng));
        }
        if (tc == 74) {
            // K = N / 2 with all negative except one small spike at the very end
            int[] a = randomArray(n, -MAX_VAL, -MAX_VAL / 2, rng);
            int k = n / 2;
            for (int i = n - k; i < n; i++) {
                a[i] = MAX_VAL;
            }
            return new TestCase(n, k, a);
        }
        if (tc == 75) {
            // K = N / 2 with max window at the very start
            int[] a = randomArray(n, -MAX_VAL, -MAX_VAL / 2, rng);
            int k = n / 2;
            for (int i = 0; i < k; i++) {
                a[i] = MAX_VAL;
            }
            return new TestCase(n, k, a);
        }
        if (tc == 76) {
            // Alternating +10^9 and -10^9 with odd K
            return new TestCase(n, 500_001, alternatingArray(n, MAX_VAL, -MAX_VAL));
        }
        if (tc == 77) {
            // Sawtooth / wave pattern
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = (i % 1000) - 500;
            }
            return new TestCase(n, 500, a);
        }
        if (tc < 85) {
            // All negative max-size stress tests
            int k = (tc == 78) ? 1 : (tc == 79 ? n : 1 + rng.nextInt(n));
            return new TestCase(n, k, randomArray(n, -MAX_VAL, -1, rng));
        }
        // 85..99: Full N = 10^6 random stress tests across varied K
        int k;
        if (tc % 4 == 0) k = 2;
        else if (tc % 4 == 1) k = n / 2;
        else if (tc % 4 == 2) k = n - 2;
        else k = 1 + rng.nextInt(n);
        return new TestCase(n, k, randomArray(n, -MAX_VAL, MAX_VAL, rng));
    }

    private static int[] randomArray(int n, int minVal, int maxVal, Random rng) {
        int[] a = new int[n];
        long range = (long) maxVal - minVal + 1L;
        for (int i = 0; i < n; i++) {
            long r = (rng.nextLong() >>> 1) % range;
            a[i] = (int) (minVal + r);
        }
        return a;
    }

    private static int[] alternatingArray(int n, int v1, int v2) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = (i & 1) == 0 ? v1 : v2;
        }
        return a;
    }
}
