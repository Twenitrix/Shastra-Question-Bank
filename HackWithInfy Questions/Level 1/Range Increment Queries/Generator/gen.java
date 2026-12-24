import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 20260101L;
    private static final long MAX_VAL = 1_000_000_000L;
    private static final int MAX_N = 200_000;
    private static final int MAX_Q = 200_000;

    private static Path resolveTestcasesDir() {
        Path direct = Paths.get("Testcases");
        if (Files.isDirectory(direct)) {
            return direct;
        }
        Path parent = Paths.get("..", "Testcases");
        if (Files.isDirectory(parent)) {
            return parent;
        }
        Path cwdName = Paths.get("").toAbsolutePath().getFileName();
        if (cwdName != null && "Generator".equals(cwdName.toString())) {
            return parent;
        }
        return direct;
    }

    private static void writeCase(
            Path inputDir,
            Path outputDir,
            int idx,
            int n,
            int q,
            long[] a,
            int[] lArr,
            int[] rArr,
            long[] xArr) throws IOException {
        String nameIn = String.format("input%02d.txt", idx);
        String nameOut = String.format("output%02d.txt", idx);

        try (BufferedWriter bw = Files.newBufferedWriter(inputDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(n + " " + q);
            bw.newLine();
            for (int i = 1; i <= n; i++) {
                if (i > 1) {
                    bw.write(' ');
                }
                bw.write(Long.toString(a[i]));
            }
            bw.newLine();
            for (int i = 0; i < q; i++) {
                bw.write(lArr[i] + " " + rArr[i] + " " + xArr[i]);
                bw.newLine();
            }
        }

        long[] diff = new long[n + 2];
        for (int i = 0; i < q; i++) {
            diff[lArr[i]] += xArr[i];
            diff[rArr[i] + 1] -= xArr[i];
        }

        try (BufferedWriter bw = Files.newBufferedWriter(outputDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            long running = 0L;
            for (int i = 1; i <= n; i++) {
                running += diff[i];
                if (i > 1) {
                    bw.write(' ');
                }
                bw.write(Long.toString(a[i] + running));
            }
            bw.newLine();
        }
    }

    private static long randRange(Random rng, long lo, long hi) {
        long span = hi - lo + 1L;
        long r = (rng.nextLong() >>> 1) % span;
        return lo + r;
    }

    private static void genRandom(
            Path inputDir,
            Path outputDir,
            int idx,
            int n,
            int q,
            long valBound,
            Random rng) throws IOException {
        long[] a = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            a[i] = randRange(rng, -valBound, valBound);
        }
        int[] lArr = new int[q];
        int[] rArr = new int[q];
        long[] xArr = new long[q];
        for (int i = 0; i < q; i++) {
            int u = 1 + rng.nextInt(n);
            int v = 1 + rng.nextInt(n);
            lArr[i] = Math.min(u, v);
            rArr[i] = Math.max(u, v);
            xArr[i] = randRange(rng, -valBound, valBound);
        }
        writeCase(inputDir, outputDir, idx, n, q, a, lArr, rArr, xArr);
    }

    public static void main(String[] args) throws IOException {
        Path base = resolveTestcasesDir();
        Path inputDir = base.resolve("Input");
        Path outputDir = base.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        // 00..02: Exact PDF samples
        writeCase(inputDir, outputDir, 0, 5, 2,
                new long[]{0, 1, 2, 3, 4, 5},
                new int[]{1, 2}, new int[]{3, 5}, new long[]{10, -1});
        writeCase(inputDir, outputDir, 1, 3, 1,
                new long[]{0, 0, 0, 0},
                new int[]{1}, new int[]{3}, new long[]{5});
        writeCase(inputDir, outputDir, 2, 1, 2,
                new long[]{0, 7},
                new int[]{1, 1}, new int[]{1, 1}, new long[]{1, -8});

        // 03..19: Edge and base cases
        // 03: Min N=1, Q=1, X=0
        writeCase(inputDir, outputDir, 3, 1, 1,
                new long[]{0, 0}, new int[]{1}, new int[]{1}, new long[]{0});
        // 04: Min N=1, Q=1, max positive overflow beyond int
        writeCase(inputDir, outputDir, 4, 1, 3,
                new long[]{0, MAX_VAL},
                new int[]{1, 1, 1}, new int[]{1, 1, 1}, new long[]{MAX_VAL, MAX_VAL, MAX_VAL});
        // 05: Min N=1, Q=3, max negative beyond -int
        writeCase(inputDir, outputDir, 5, 1, 3,
                new long[]{0, -MAX_VAL},
                new int[]{1, 1, 1}, new int[]{1, 1, 1}, new long[]{-MAX_VAL, -MAX_VAL, -MAX_VAL});
        // 06: Canceling updates
        writeCase(inputDir, outputDir, 6, 5, 4,
                new long[]{0, 10, -20, 30, -40, 50},
                new int[]{1, 1, 2, 2}, new int[]{5, 5, 4, 4}, new long[]{MAX_VAL, -MAX_VAL, -123456789L, 123456789L});
        // 07: All single-point updates L == R
        {
            int n = 10, q = 10;
            long[] a = new long[n + 1];
            int[] l = new int[q], r = new int[q];
            long[] x = new long[q];
            for (int i = 1; i <= n; i++) {
                a[i] = i * 100L;
                l[i - 1] = i;
                r[i - 1] = i;
                x[i - 1] = (i % 2 == 0) ? -MAX_VAL : MAX_VAL;
            }
            writeCase(inputDir, outputDir, 7, n, q, a, l, r, x);
        }
        // 08: Updates only at boundaries (first and last)
        writeCase(inputDir, outputDir, 8, 8, 4,
                new long[]{0, 1, 2, 3, 4, 5, 6, 7, 8},
                new int[]{1, 8, 1, 8}, new int[]{1, 8, 8, 8}, new long[]{50, -50, 0, 100});
        // 09..19: Small edge random / alternating signs / zero initial
        for (int idx = 9; idx <= 19; idx++) {
            int n = (idx <= 12) ? idx - 7 : 10 + rng.nextInt(90);
            int q = (idx <= 12) ? 1 : 10 + rng.nextInt(90);
            long bound = (idx % 2 == 0) ? MAX_VAL : 100L;
            genRandom(inputDir, outputDir, idx, n, q, bound, rng);
        }

        // 20..69: Mid-range stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 1_000 + rng.nextInt(49_000);
            int q = 1_000 + rng.nextInt(49_000);
            long bound = (idx % 3 == 0) ? 10_000L : MAX_VAL;
            genRandom(inputDir, outputDir, idx, n, q, bound, rng);
        }

        // 70..99: Pathological & max-constraint stress cases
        for (int idx = 70; idx <= 99; idx++) {
            if (idx == 70 || idx == 71 || idx == 72) {
                // Pathological: all Q updates cover full [1, MAX_N] with MAX_VAL or -MAX_VAL
                int n = MAX_N, q = MAX_Q;
                long[] a = new long[n + 1];
                int[] l = new int[q], r = new int[q];
                long[] x = new long[q];
                long sign = (idx == 71) ? -1L : 1L;
                for (int i = 1; i <= n; i++) {
                    a[i] = sign * MAX_VAL;
                }
                for (int i = 0; i < q; i++) {
                    l[i] = 1;
                    r[i] = n;
                    x[i] = (idx == 72) ? ((i % 2 == 0) ? MAX_VAL : -MAX_VAL) : sign * MAX_VAL;
                }
                writeCase(inputDir, outputDir, idx, n, q, a, l, r, x);
            } else if (idx == 73 || idx == 74) {
                // Pathological: nested/pyramid overlapping ranges at max constraints
                int n = MAX_N, q = MAX_Q;
                long[] a = new long[n + 1];
                int[] l = new int[q], r = new int[q];
                long[] x = new long[q];
                for (int i = 1; i <= n; i++) {
                    a[i] = randRange(rng, -MAX_VAL, MAX_VAL);
                }
                for (int i = 0; i < q; i++) {
                    int margin = i % (n / 2);
                    l[i] = 1 + margin;
                    r[i] = n - margin;
                    x[i] = (idx == 73) ? MAX_VAL : -MAX_VAL;
                }
                writeCase(inputDir, outputDir, idx, n, q, a, l, r, x);
            } else if (idx >= 90) {
                // Exact max N, Q random stress
                genRandom(inputDir, outputDir, idx, MAX_N, MAX_Q, MAX_VAL, rng);
            } else {
                int n = 150_000 + rng.nextInt(50_001);
                int q = 150_000 + rng.nextInt(50_001);
                genRandom(inputDir, outputDir, idx, n, q, MAX_VAL, rng);
            }
        }
    }
}
