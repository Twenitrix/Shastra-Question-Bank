import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class gen {
    private static final int MAX_N = 100_000;
    private static final int MAX_T = 10_000;
    private static final long MIN_A = -1_000_000_000L;
    private static final long MAX_A = 1_000_000_000L;

    private static int solve(long[] a) {
        long maxVal = a[0];
        long maxDiff = 0L;
        for (int i = 1; i < a.length; i++) {
            if (a[i] < maxVal) {
                long diff = maxVal - a[i];
                if (diff > maxDiff) {
                    maxDiff = diff;
                }
            } else {
                maxVal = a[i];
            }
        }
        return maxDiff == 0L ? 0 : 64 - Long.numberOfLeadingZeros(maxDiff);
    }

    private static long randVal(Random rng, long lo, long hi) {
        long span = hi - lo + 1L;
        return lo + Math.floorMod(rng.nextLong(), span);
    }

    private static void writeCase(File inDir, File outDir, int idx, long[][] tests) throws IOException {
        String name = String.format("%02d.txt", idx);
        try (BufferedOutputStream inBos = new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + name)), 1 << 16);
             BufferedOutputStream outBos = new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + name)), 1 << 16)) {
            inBos.write((tests.length + "\n").getBytes(StandardCharsets.US_ASCII));
            StringBuilder sbIn = new StringBuilder(1 << 14);
            StringBuilder sbOut = new StringBuilder(1 << 12);
            for (long[] a : tests) {
                sbIn.append(a.length).append('\n');
                for (int i = 0; i < a.length; i++) {
                    if (i > 0) {
                        sbIn.append(' ');
                    }
                    sbIn.append(a[i]);
                }
                sbIn.append('\n');
                sbOut.append(solve(a)).append('\n');
                if (sbIn.length() > (1 << 15)) {
                    inBos.write(sbIn.toString().getBytes(StandardCharsets.US_ASCII));
                    sbIn.setLength(0);
                }
                if (sbOut.length() > (1 << 14)) {
                    outBos.write(sbOut.toString().getBytes(StandardCharsets.US_ASCII));
                    sbOut.setLength(0);
                }
            }
            if (sbIn.length() > 0) {
                inBos.write(sbIn.toString().getBytes(StandardCharsets.US_ASCII));
            }
            if (sbOut.length() > 0) {
                outBos.write(sbOut.toString().getBytes(StandardCharsets.US_ASCII));
            }
        }
    }

    public static void main(String[] args) throws IOException {
        String base = args.length > 0 ? args[0] : "../Testcases";
        File inDir = new File(base, "Input");
        File outDir = new File(base, "Output");
        if (!inDir.exists() && !inDir.mkdirs()) {
            throw new IOException("Cannot create " + inDir);
        }
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new IOException("Cannot create " + outDir);
        }

        Random rng = new Random(1338_000_001L);

        // 00..19: Sample and edge/base cases
        writeCase(inDir, outDir, 0, new long[][]{{1, 7, 6, 5}, {1, 2, 3, 4, 5}, {0, -4}});
        writeCase(inDir, outDir, 1, new long[][]{{0}});
        writeCase(inDir, outDir, 2, new long[][]{{MIN_A}, {MAX_A}});
        writeCase(inDir, outDir, 3, new long[][]{{5, 5, 5, 5, 5}});
        writeCase(inDir, outDir, 4, new long[][]{{MIN_A, MIN_A, MIN_A}, {MAX_A, MAX_A, MAX_A}});
        writeCase(inDir, outDir, 5, new long[][]{{MAX_A, MIN_A}});
        writeCase(inDir, outDir, 6, new long[][]{{MIN_A, MAX_A}});
        // Exact power-of-2 diffs: 1, 2, 3, 4, 7, 8, 15, 16
        writeCase(inDir, outDir, 7, new long[][]{{1, 0}});
        writeCase(inDir, outDir, 8, new long[][]{{2, 0}});
        writeCase(inDir, outDir, 9, new long[][]{{3, 0}});
        writeCase(inDir, outDir, 10, new long[][]{{4, 0}});
        writeCase(inDir, outDir, 11, new long[][]{{7, 0}, {8, 0}, {15, 0}, {16, 0}});
        // Large exact power-of-2 diffs: 2^29-1, 2^29, 2^30-1, 2^30
        writeCase(inDir, outDir, 12, new long[][]{{(1L << 29) - 1L, 0L}});
        writeCase(inDir, outDir, 13, new long[][]{{1L << 29, 0L}});
        writeCase(inDir, outDir, 14, new long[][]{{(1L << 30) - 1L, 0L}});
        writeCase(inDir, outDir, 15, new long[][]{{1L << 30, 0L}});
        writeCase(inDir, outDir, 16, new long[][]{{500_000_000L, -573_741_823L}, {500_000_000L, -573_741_824L}});
        writeCase(inDir, outDir, 17, new long[][]{{10, 9, 8, 7, 6, 5, 4, 3, 2, 1}});
        writeCase(inDir, outDir, 18, new long[][]{{1, 100, 99, 98, 200, 150, 201, 201}});
        writeCase(inDir, outDir, 19, new long[][]{{-10, -20, -5, -100, 0, -1}});

        // 20..69: Mid-range random stress cases
        for (int tc = 20; tc < 70; tc++) {
            int mode = tc % 5;
            if (mode == 0) {
                int t = 1 + rng.nextInt(30);
                long[][] tests = new long[t][];
                for (int ti = 0; ti < t; ti++) {
                    int n = 1 + rng.nextInt(300);
                    tests[ti] = new long[n];
                    for (int i = 0; i < n; i++) {
                        tests[ti][i] = randVal(rng, MIN_A, MAX_A);
                    }
                }
                writeCase(inDir, outDir, tc, tests);
            } else if (mode == 1) {
                // Mostly non-decreasing with occasional drops
                int n = 1000 + rng.nextInt(10_000);
                long[] a = new long[n];
                long cur = randVal(rng, -500_000_000L, -100_000_000L);
                for (int i = 0; i < n; i++) {
                    cur += rng.nextInt(1000);
                    if (rng.nextInt(50) == 0) {
                        a[i] = cur - (1 + rng.nextInt(1 << (1 + rng.nextInt(20))));
                    } else {
                        a[i] = Math.min(cur, MAX_A);
                    }
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (mode == 2) {
                // Small range values
                int t = 10 + rng.nextInt(50);
                long[][] tests = new long[t][];
                for (int ti = 0; ti < t; ti++) {
                    int n = 1 + rng.nextInt(200);
                    tests[ti] = new long[n];
                    for (int i = 0; i < n; i++) {
                        tests[ti][i] = randVal(rng, -50, 50);
                    }
                }
                writeCase(inDir, outDir, tc, tests);
            } else if (mode == 3) {
                // Strictly decreasing
                int n = 500 + rng.nextInt(5000);
                long[] a = new long[n];
                long step = 1 + rng.nextInt(100_000);
                long start = MAX_A - rng.nextInt(1_000_000);
                for (int i = 0; i < n; i++) {
                    a[i] = Math.max(MIN_A, start - i * step);
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else {
                // Alternating high/low spikes
                int n = 1000 + rng.nextInt(10_000);
                long[] a = new long[n];
                long span = 1L << (1 + rng.nextInt(29));
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0) ? span / 2 : -span / 2;
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            }
        }

        // 70..99: Max constraint & pathological stress cases
        for (int tc = 70; tc < 100; tc++) {
            if (tc < 75) {
                // Single max n = 100000 full range random
                long[] a = new long[MAX_N];
                for (int i = 0; i < MAX_N; i++) {
                    a[i] = randVal(rng, MIN_A, MAX_A);
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (tc == 75) {
                // Already sorted max n (answer = 0)
                long[] a = new long[MAX_N];
                for (int i = 0; i < MAX_N; i++) {
                    a[i] = MIN_A + i * 20_000L;
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (tc == 76) {
                // All equal max n (answer = 0)
                long[] a = new long[MAX_N];
                for (int i = 0; i < MAX_N; i++) {
                    a[i] = MAX_A;
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (tc == 77) {
                // Strictly decreasing across full range (maxDiff = 2e9 -> 31)
                long[] a = new long[MAX_N];
                for (int i = 0; i < MAX_N; i++) {
                    a[i] = MAX_A - (long) i * 20_000L;
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (tc == 78) {
                // First element MAX_A, last element MIN_A
                long[] a = new long[MAX_N];
                a[0] = MAX_A;
                for (int i = 1; i < MAX_N - 1; i++) {
                    a[i] = MAX_A;
                }
                a[MAX_N - 1] = MIN_A;
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (tc == 79) {
                // Alternating MAX_A and MIN_A
                long[] a = new long[MAX_N];
                for (int i = 0; i < MAX_N; i++) {
                    a[i] = (i % 2 == 0) ? MAX_A : MIN_A;
                }
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (tc < 85) {
                // Exact drop of 2^k - 1 vs 2^k at last element
                long[] a = new long[MAX_N];
                long drop = (tc % 2 == 0) ? ((1L << (26 + (tc - 80))) - 1L) : (1L << (26 + (tc - 80)));
                for (int i = 0; i < MAX_N - 1; i++) {
                    a[i] = 0L;
                }
                a[0] = drop / 2L;
                a[MAX_N - 1] = a[0] - drop;
                writeCase(inDir, outDir, tc, new long[][]{a});
            } else if (tc < 90) {
                // t = 10000, n = 10 each (sum n = 100000)
                long[][] tests = new long[MAX_T][10];
                for (int ti = 0; ti < MAX_T; ti++) {
                    for (int i = 0; i < 10; i++) {
                        tests[ti][i] = randVal(rng, MIN_A, MAX_A);
                    }
                }
                writeCase(inDir, outDir, tc, tests);
            } else if (tc < 95) {
                // t = 10000, n = 1 each (all 0)
                long[][] tests = new long[MAX_T][1];
                for (int ti = 0; ti < MAX_T; ti++) {
                    tests[ti][0] = randVal(rng, MIN_A, MAX_A);
                }
                writeCase(inDir, outDir, tc, tests);
            } else {
                // Mixed: one huge array + 999 small arrays
                long[][] tests = new long[1000][];
                tests[0] = new long[90_010];
                for (int i = 0; i < tests[0].length; i++) {
                    tests[0][i] = randVal(rng, MIN_A, MAX_A);
                }
                for (int ti = 1; ti < 1000; ti++) {
                    tests[ti] = new long[10];
                    for (int i = 0; i < 10; i++) {
                        tests[ti][i] = randVal(rng, MIN_A, MAX_A);
                    }
                }
                writeCase(inDir, outDir, tc, tests);
            }
        }
    }
}
