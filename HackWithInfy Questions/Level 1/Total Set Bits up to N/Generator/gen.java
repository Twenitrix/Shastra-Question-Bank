import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class gen {
    private static final int MAX_Q = 100_000;
    private static final long MAX_N = 1_000_000_000L;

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

        Random rng = new Random(20260413L);

        for (int tc = 0; tc < 100; tc++) {
            long[] queries = buildTestCase(tc, rng);
            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            writeInputAndOutput(inFile, outFile, queries);
        }
        System.out.println("Generated 100 test cases for Total Set Bits up to N.");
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

    private static void writeInputAndOutput(File inFile, File outFile, long[] queries) throws IOException {
        try (PrintWriter inPw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(inFile), 1 << 16));
             PrintWriter outPw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(outFile), 1 << 16))) {
            inPw.println(queries.length);
            StringBuilder inSb = new StringBuilder(1 << 14);
            StringBuilder outSb = new StringBuilder(1 << 14);
            for (int i = 0; i < queries.length; i++) {
                long n = queries[i];
                inSb.append(n).append('\n');
                outSb.append(solve(n)).append('\n');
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

    private static long solve(long n) {
        long total = 0L;
        long m = n + 1L;
        for (int b = 0; b <= 30; b++) {
            long half = 1L << b;
            if (half > n) break;
            long cycle = half << 1;
            total += (m / cycle) * half + Math.max(0L, (m % cycle) - half);
        }
        return total;
    }

    private static long[] buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return new long[]{1L, 5L, 10L};
        if (tc == 1) return new long[]{1L};
        if (tc == 2) return new long[]{7L, 8L};

        // 03..19: Edge and base cases
        if (tc == 3) return new long[]{2L};
        if (tc == 4) return new long[]{MAX_N};
        if (tc == 5) return new long[]{MAX_N - 1L, MAX_N};
        if (tc == 6) return new long[]{1L, MAX_N, 1L, MAX_N};
        if (tc == 7) {
            // Exact powers of 2 up to 2^29
            long[] q = new long[30];
            for (int b = 0; b < 30; b++) q[b] = 1L << b;
            return q;
        }
        if (tc == 8) {
            // Powers of 2 minus 1 up to 2^29 - 1
            long[] q = new long[29];
            for (int b = 1; b <= 29; b++) q[b - 1] = (1L << b) - 1L;
            return q;
        }
        if (tc == 9) {
            // Powers of 2 plus 1 up to 2^29 + 1
            long[] q = new long[30];
            for (int b = 0; b < 30; b++) q[b] = (1L << b) + 1L;
            return q;
        }
        if (tc == 10) {
            // First 100 natural numbers
            long[] q = new long[100];
            for (int i = 0; i < 100; i++) q[i] = i + 1L;
            return q;
        }
        if (tc == 11) {
            // 32-bit overflow transition boundary values
            return new long[]{
                100_000_000L, 150_000_000L, 160_000_000L, 200_000_000L,
                536_870_911L, 536_870_912L, 536_870_913L,
                999_999_998L, 999_999_999L, 1_000_000_000L
            };
        }
        if (tc >= 12 && tc <= 19) {
            int qLen = 5 + (tc - 11) * 15;
            long[] q = new long[qLen];
            for (int i = 0; i < qLen; i++) {
                q[i] = 1L + (Math.abs(rng.nextLong()) % MAX_N);
            }
            return q;
        }

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int qLen = 50 + rng.nextInt(40_000);
            long[] q = new long[qLen];
            int mode = tc % 5;
            for (int i = 0; i < qLen; i++) {
                if (mode == 0) {
                    q[i] = 1L + rng.nextInt(10_000);
                } else if (mode == 1) {
                    q[i] = 1L + (Math.abs(rng.nextLong()) % MAX_N);
                } else if (mode == 2) {
                    int b = rng.nextInt(30);
                    long base = 1L << b;
                    long offset = rng.nextInt(5) - 2;
                    long val = base + offset;
                    if (val < 1L) val = 1L;
                    if (val > MAX_N) val = MAX_N;
                    q[i] = val;
                } else if (mode == 3) {
                    q[i] = MAX_N - rng.nextInt(1_000_000);
                } else {
                    int bits = 1 + rng.nextInt(30);
                    long mask = (1L << bits) - 1L;
                    long val = (Math.abs(rng.nextLong()) & mask);
                    val = 1L + (val % MAX_N);
                    q[i] = val;
                }
            }
            return q;
        }

        // 70..99: Pathological and max-constraint stress cases
        int qLen = (tc >= 80) ? MAX_Q : (50_000 + rng.nextInt(50_001));
        long[] q = new long[qLen];
        int type = tc % 6;
        if (type == 0) {
            // All queries at MAX_N = 10^9
            for (int i = 0; i < qLen; i++) q[i] = MAX_N;
        } else if (type == 1) {
            // Consecutive values near MAX_N descending
            for (int i = 0; i < qLen; i++) q[i] = MAX_N - i;
        } else if (type == 2) {
            // Random uniform across [1, 10^9]
            for (int i = 0; i < qLen; i++) q[i] = 1L + (Math.abs(rng.nextLong()) % MAX_N);
        } else if (type == 3) {
            // Bit-boundary adversarial queries (2^b - 1, 2^b, 2^b + 1)
            for (int i = 0; i < qLen; i++) {
                int b = rng.nextInt(30);
                long val = (1L << b) + (i % 3) - 1;
                if (val < 1L) val = 1L;
                if (val > MAX_N) val = MAX_N;
                q[i] = val;
            }
        } else if (type == 4) {
            // Alternating 1 and MAX_N
            for (int i = 0; i < qLen; i++) q[i] = (i % 2 == 0) ? 1L : MAX_N;
        } else {
            // Dense high-popcount values near 2^29 - 1 and 10^9
            for (int i = 0; i < qLen; i++) {
                long v = ((1L << 29) - 1L) ^ rng.nextInt(1 << 16);
                if (v < 1L) v = 1L;
                if (v > MAX_N) v = MAX_N;
                q[i] = (i % 4 == 0) ? MAX_N - rng.nextInt(100) : v;
            }
        }
        return q;
    }
}
