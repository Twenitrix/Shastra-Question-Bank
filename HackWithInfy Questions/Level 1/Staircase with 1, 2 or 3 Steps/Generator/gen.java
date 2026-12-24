import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class gen {
    private static final int MOD = 1_000_000_007;
    private static final int MAX_Q = 100_000;
    private static final int MAX_N = 1_000_000;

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

        int[] dp = precomputeDp(MAX_N);
        Random rng = new Random(20260414L);

        for (int tc = 0; tc < 100; tc++) {
            int[] queries = buildTestCase(tc, rng);
            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            writeInputAndOutput(inFile, outFile, queries, dp);
        }
        System.out.println("Generated 100 test cases for Staircase with 1, 2 or 3 Steps.");
    }

    private static File resolveTestcasesDir() {
        if (new File("Generator").isDirectory()) {
            return new File("Testcases");
        }
        if (new File("gen.java").isFile() || new File("../Testcases").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static int[] precomputeDp(int maxN) {
        int[] dp = new int[Math.max(3, maxN + 1)];
        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= maxN; i++) {
            long sum = (long) dp[i - 1] + dp[i - 2] + dp[i - 3];
            dp[i] = (int) (sum % MOD);
        }
        return dp;
    }

    private static void writeInputAndOutput(File inFile, File outFile, int[] queries, int[] dp) throws IOException {
        try (PrintWriter inPw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile), 1 << 16));
             PrintWriter outPw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile), 1 << 16))) {
            inPw.println(queries.length);
            StringBuilder inSb = new StringBuilder(1 << 14);
            StringBuilder outSb = new StringBuilder(1 << 14);
            for (int i = 0; i < queries.length; i++) {
                int n = queries[i];
                inSb.append(n).append('\n');
                outSb.append(dp[n]).append('\n');
                if (inSb.length() >= (1 << 13)) {
                    inPw.print(inSb.toString());
                    inSb.setLength(0);
                }
                if (outSb.length() >= (1 << 13)) {
                    outPw.print(outSb.toString());
                    outSb.setLength(0);
                }
            }
            if (inSb.length() > 0) inPw.print(inSb.toString());
            if (outSb.length() > 0) outPw.print(outSb.toString());
        }
    }

    private static int[] buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return new int[]{1, 4, 10};
        if (tc == 1) return new int[]{2, 3};
        if (tc == 2) return new int[]{30};

        // 03..19: Edge and base cases
        if (tc == 3) return new int[]{1};
        if (tc == 4) return new int[]{2};
        if (tc == 5) return new int[]{3};
        if (tc == 6) return new int[]{MAX_N};
        if (tc == 7) return new int[]{1, MAX_N, 2, MAX_N - 1, 3};
        if (tc == 8) {
            // 1..50 covering MOD wrap-around threshold (~N=35)
            int[] q = new int[50];
            for (int i = 0; i < 50; i++) q[i] = i + 1;
            return q;
        }
        if (tc == 9) {
            int[] q = new int[20];
            for (int i = 0; i < 20; i++) q[i] = MAX_N - i;
            return q;
        }
        if (tc == 10) {
            int[] q = new int[100];
            for (int i = 0; i < 100; i++) q[i] = 1;
            return q;
        }
        if (tc >= 11 && tc <= 19) {
            int qLen = 5 + (tc - 10) * 15;
            int[] q = new int[qLen];
            for (int i = 0; i < qLen; i++) {
                q[i] = 1 + rng.nextInt(1000);
            }
            return q;
        }

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int qLen = 50 + rng.nextInt(40_000);
            int[] q = new int[qLen];
            int mode = tc % 4;
            int bound = (mode == 0) ? 500 : ((mode == 1) ? 50_000 : ((mode == 2) ? 300_000 : MAX_N));
            for (int i = 0; i < qLen; i++) {
                q[i] = 1 + rng.nextInt(bound);
            }
            return q;
        }

        // 70..99: Pathological and max-constraint stress cases
        int qLen = (tc >= 80) ? MAX_Q : (50_000 + rng.nextInt(50_001));
        int[] q = new int[qLen];
        int type = tc % 5;
        if (type == 0) {
            // All queries at MAX_N = 10^6
            for (int i = 0; i < qLen; i++) q[i] = MAX_N;
        } else if (type == 1) {
            // Descending from MAX_N
            for (int i = 0; i < qLen; i++) q[i] = MAX_N - i;
        } else if (type == 2) {
            // Uniform random across [1, MAX_N]
            for (int i = 0; i < qLen; i++) q[i] = 1 + rng.nextInt(MAX_N);
        } else if (type == 3) {
            // Alternating extremes: 1 and MAX_N
            for (int i = 0; i < qLen; i++) q[i] = (i % 2 == 0) ? 1 : MAX_N;
        } else {
            // Ascending from MAX_N - qLen + 1 to MAX_N
            int start = MAX_N - qLen + 1;
            for (int i = 0; i < qLen; i++) q[i] = start + i;
        }
        return q;
    }
}
