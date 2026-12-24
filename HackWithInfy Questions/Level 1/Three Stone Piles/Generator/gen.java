import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final int TOTAL_TESTS = 100;
    private static final long MAX_VAL = 1_000_000_000_000_000_000L; // 10^18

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

        Random rng = new Random(20260803L);

        for (int tc = 0; tc < TOTAL_TESTS; tc++) {
            long[] piles = buildTestCase(tc, rng);
            long ans = solve(piles[0], piles[1], piles[2]);

            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            try (PrintWriter inOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile)))) {
                inOut.println(piles[0] + " " + piles[1] + " " + piles[2]);
            }
            try (PrintWriter outOut = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile)))) {
                outOut.println(ans);
            }
        }
        System.out.println("Generated " + TOTAL_TESTS + " testcases for Three Stone Piles.");
    }

    private static File resolveTestcasesDir() {
        File cwd = new File(".").getAbsoluteFile();
        if ("Generator".equals(cwd.getName()) || new File("gen.java").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static long solve(long a, long b, long c) {
        long[] arr = {a, b, c};
        Arrays.sort(arr);
        return Math.min(arr[0] + arr[1], (arr[0] + arr[1] + arr[2]) / 2L);
    }

    private static long[] buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return new long[]{3, 3, 3};
        if (tc == 1) return new long[]{10, 1, 1};
        if (tc == 2) return new long[]{0, 0, 5};

        // 03..19: Edge / Base cases
        switch (tc) {
            case 3: return new long[]{0, 0, 0};
            case 4: return new long[]{0, 0, 1};
            case 5: return new long[]{0, 1, 1};
            case 6: return new long[]{1, 1, 1};
            case 7: return new long[]{2, 2, 2};
            case 8: return new long[]{1, 2, 3};
            case 9: return new long[]{1, 2, 4};
            case 10: return new long[]{2, 2, 3};
            case 11: return new long[]{3, 2, 2};
            case 12: return new long[]{0, 100, 100};
            case 13: return new long[]{100, 0, 100};
            case 14: return new long[]{100, 100, 0};
            case 15: return new long[]{1000, 0, 0};
            case 16: return new long[]{0, 1000, 0};
            case 17: return new long[]{1, 1000, 1000};
            case 18: return new long[]{100, 200, 300};
            case 19: return new long[]{100, 200, 301};
            default: break;
        }

        // 20..69: Mid-range random stress cases (varying scales & permutations)
        if (tc < 70) {
            long bound = (tc < 35) ? 50L : (tc < 50 ? 100_000L : 1_000_000_000_000L);
            long a = randomLong(0, bound, rng);
            long b = randomLong(0, bound, rng);
            long c;
            if (tc % 5 == 0) {
                // Force boundary a + b == c
                c = Math.min(MAX_VAL, a + b);
            } else if (tc % 5 == 1) {
                // Force boundary a + b == c - 1
                c = Math.min(MAX_VAL, a + b + 1);
            } else if (tc % 5 == 2) {
                // Force boundary a + b == c + 1
                c = Math.max(0L, a + b - 1);
            } else {
                c = randomLong(0, bound, rng);
            }
            return permute(a, b, c, rng);
        }

        // 70..99: Pathological & max-constraint boundary cases (up to 10^18)
        switch (tc) {
            case 70: return new long[]{MAX_VAL, MAX_VAL, MAX_VAL};
            case 71: return new long[]{MAX_VAL, MAX_VAL, MAX_VAL - 1};
            case 72: return new long[]{MAX_VAL - 1, MAX_VAL - 1, MAX_VAL - 1};
            case 73: return new long[]{MAX_VAL, MAX_VAL, 0};
            case 74: return new long[]{MAX_VAL, 0, MAX_VAL};
            case 75: return new long[]{0, MAX_VAL, MAX_VAL};
            case 76: return new long[]{MAX_VAL, 0, 0};
            case 77: return new long[]{MAX_VAL, 1, 1};
            case 78: return new long[]{1, MAX_VAL, 1};
            case 79: return new long[]{MAX_VAL / 2, MAX_VAL / 2, MAX_VAL};
            case 80: return new long[]{MAX_VAL / 2, MAX_VAL / 2 + 1, MAX_VAL};
            case 81: return new long[]{MAX_VAL / 2 - 1, MAX_VAL / 2, MAX_VAL};
            case 82: return new long[]{MAX_VAL, MAX_VAL - 2, 1};
            case 83: return new long[]{MAX_VAL - 1, MAX_VAL, 2};
            case 84: return new long[]{123456789012345678L, 876543210987654322L, MAX_VAL};
            default: break;
        }

        // 85..99: Full 10^18-scale random stress tests
        long a = randomLong(MAX_VAL / 2, MAX_VAL, rng);
        long b = randomLong(MAX_VAL / 2, MAX_VAL, rng);
        long c = randomLong(MAX_VAL / 2, MAX_VAL, rng);
        if (tc % 3 == 0) {
            a = randomLong(0, MAX_VAL / 2, rng);
        }
        return permute(a, b, c, rng);
    }

    private static long randomLong(long min, long max, Random rng) {
        if (min >= max) return min;
        long range = max - min + 1L;
        long r = (rng.nextLong() >>> 1) % range;
        return min + r;
    }

    private static long[] permute(long a, long b, long c, Random rng) {
        long[] arr = {a, b, c};
        for (int i = 2; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            long tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
        return arr;
    }
}
