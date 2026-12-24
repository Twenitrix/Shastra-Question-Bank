import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 20260505L;
    private static final int MAX_N = 100_000;
    private static final int MAX_Q = 100_000;
    private static final long MAX_K = 1_000_000_000_000_000_000L;
    private static final int MAX_A = 1_000_000_000;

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
            long bigK,
            int q,
            int[] a,
            int[] queries) throws IOException {
        String nameIn = String.format("input%02d.txt", idx);
        String nameOut = String.format("output%02d.txt", idx);

        try (BufferedWriter bw = Files.newBufferedWriter(inputDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(n + " " + bigK + " " + q);
            bw.newLine();
            for (int i = 0; i < n; i++) {
                if (i > 0) {
                    bw.write(' ');
                }
                bw.write(Integer.toString(a[i]));
            }
            bw.newLine();
            for (int i = 0; i < q; i++) {
                if (i > 0) {
                    bw.write(' ');
                }
                bw.write(Integer.toString(queries[i]));
            }
            bw.newLine();
        }

        int k = (int) (bigK % n);
        try (BufferedWriter bw = Files.newBufferedWriter(outputDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            for (int i = 0; i < q; i++) {
                if (i > 0) {
                    bw.write(' ');
                }
                int origIdx = ((queries[i] - 1 - k) % n + n) % n;
                bw.write(Integer.toString(a[origIdx]));
            }
            bw.newLine();
        }
    }

    private static long randLong(Random rng, long boundInclusive) {
        long r = (rng.nextLong() >>> 1);
        return r % (boundInclusive + 1L);
    }

    private static void genRandom(
            Path inputDir,
            Path outputDir,
            int idx,
            int n,
            long bigK,
            int q,
            int maxA,
            Random rng) throws IOException {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = 1 + rng.nextInt(maxA);
        }
        int[] queries = new int[q];
        for (int i = 0; i < q; i++) {
            queries[i] = 1 + rng.nextInt(n);
        }
        writeCase(inputDir, outputDir, idx, n, bigK, q, a, queries);
    }

    public static void main(String[] args) throws IOException {
        Path base = resolveTestcasesDir();
        Path inputDir = base.resolve("Input");
        Path outputDir = base.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        // 00..02: Exact PDF samples
        writeCase(inputDir, outputDir, 0, 5, 2L, 3,
                new int[]{1, 2, 3, 4, 5}, new int[]{1, 2, 5});
        writeCase(inputDir, outputDir, 1, 4, 8L, 2,
                new int[]{9, 8, 7, 6}, new int[]{1, 4});
        writeCase(inputDir, outputDir, 2, 1, 1_000_000_000L, 1,
                new int[]{42}, new int[]{1});

        // 03..19: Edge and base cases
        // 03: N=1, K=0, Q=1
        writeCase(inputDir, outputDir, 3, 1, 0L, 1, new int[]{MAX_A}, new int[]{1});
        // 04: N=1, K=10^18, Q=5
        writeCase(inputDir, outputDir, 4, 1, MAX_K, 5, new int[]{777}, new int[]{1, 1, 1, 1, 1});
        // 05: K=0, N=6, full scan
        writeCase(inputDir, outputDir, 5, 6, 0L, 6,
                new int[]{10, 20, 30, 40, 50, 60}, new int[]{1, 2, 3, 4, 5, 6});
        // 06: K = N - 1 (rotate right by N-1 == rotate left by 1)
        writeCase(inputDir, outputDir, 6, 6, 5L, 6,
                new int[]{10, 20, 30, 40, 50, 60}, new int[]{1, 2, 3, 4, 5, 6});
        // 07: K = N + 1 (just past full cycle)
        writeCase(inputDir, outputDir, 7, 6, 7L, 6,
                new int[]{10, 20, 30, 40, 50, 60}, new int[]{1, 2, 3, 4, 5, 6});
        // 08: K just above 32-bit int max (tests 64-bit K)
        writeCase(inputDir, outputDir, 8, 5, (1L << 31) + 3L, 5,
                new int[]{11, 22, 33, 44, 55}, new int[]{5, 4, 3, 2, 1});
        // 09: Exact MAX_K with N=7
        writeCase(inputDir, outputDir, 9, 7, MAX_K, 7,
                new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 2, 3, 4, 5, 6, 7});
        // 10..19: Small edge random
        for (int idx = 10; idx <= 19; idx++) {
            int n = 2 + rng.nextInt(50);
            int q = 1 + rng.nextInt(60);
            long k = (idx % 3 == 0) ? 0L : randLong(rng, MAX_K);
            genRandom(inputDir, outputDir, idx, n, k, q, 1_000, rng);
        }

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 1_000 + rng.nextInt(49_000);
            int q = 1_000 + rng.nextInt(49_000);
            long k = (idx % 5 == 0) ? (long) n * (1L + rng.nextInt(1_000)) : randLong(rng, MAX_K);
            genRandom(inputDir, outputDir, idx, n, k, q, MAX_A, rng);
        }

        // 70..99: Pathological & max-constraint stress cases
        // 70: Max N, Max Q, K = MAX_K = 10^18
        genRandom(inputDir, outputDir, 70, MAX_N, MAX_K, MAX_Q, MAX_A, rng);
        // 71: Max N, Max Q, K = MAX_K - 1
        genRandom(inputDir, outputDir, 71, MAX_N, MAX_K - 1L, MAX_Q, MAX_A, rng);
        // 72: Max N, Max Q, K = MAX_N - 1
        genRandom(inputDir, outputDir, 72, MAX_N, MAX_N - 1L, MAX_Q, MAX_A, rng);
        // 73: Max N, Max Q, K = 10^13 * MAX_N (exact multiple of MAX_N!)
        genRandom(inputDir, outputDir, 73, MAX_N, 10_000_000_000_000L * MAX_N / MAX_N * MAX_N, MAX_Q, MAX_A, rng);
        // 74: Max N, Max Q, all queries ask position 1 or N alternately
        {
            int[] a = new int[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                a[i] = MAX_A - i;
            }
            int[] queries = new int[MAX_Q];
            for (int i = 0; i < MAX_Q; i++) {
                queries[i] = (i % 2 == 0) ? 1 : MAX_N;
            }
            writeCase(inputDir, outputDir, 74, MAX_N, MAX_K - 7L, MAX_Q, a, queries);
        }
        // 75..99: Large & exact-max random stress cases
        for (int idx = 75; idx <= 99; idx++) {
            int n = (idx >= 90) ? MAX_N : (70_000 + rng.nextInt(30_001));
            int q = (idx >= 90) ? MAX_Q : (70_000 + rng.nextInt(30_001));
            long k = randLong(rng, MAX_K);
            genRandom(inputDir, outputDir, idx, n, k, q, MAX_A, rng);
        }
    }
}
