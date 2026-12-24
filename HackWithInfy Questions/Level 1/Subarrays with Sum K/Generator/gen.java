import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {

    private static final int MAX_N = 200_000;
    private static final long MAX_VAL = 1_000_000_000L;

    private static final class LongIntMap {
        private final long[] keys;
        private final int[] values;
        private final boolean[] used;
        private final int mask;

        LongIntMap(int expectedEntries) {
            int cap = 16;
            long needed = (long) expectedEntries * 4L;
            while (cap < needed) {
                cap <<= 1;
            }
            this.keys = new long[cap];
            this.values = new int[cap];
            this.used = new boolean[cap];
            this.mask = cap - 1;
        }

        private static int mix(long x) {
            x ^= (x >>> 30);
            x *= 0xbf58476d1ce4e5b9L;
            x ^= (x >>> 27);
            x *= 0x94d049bb133111ebL;
            x ^= (x >>> 31);
            return (int) (x ^ (x >>> 32));
        }

        int get(long key) {
            int idx = mix(key) & mask;
            while (used[idx]) {
                if (keys[idx] == key) {
                    return values[idx];
                }
                idx = (idx + 1) & mask;
            }
            return 0;
        }

        void increment(long key) {
            int idx = mix(key) & mask;
            while (used[idx]) {
                if (keys[idx] == key) {
                    values[idx]++;
                    return;
                }
                idx = (idx + 1) & mask;
            }
            used[idx] = true;
            keys[idx] = key;
            values[idx] = 1;
        }
    }

    private static long solve(int n, long k, long[] a) {
        LongIntMap freq = new LongIntMap(n + 1);
        freq.increment(0L);
        long pref = 0L;
        long ans = 0L;
        for (int i = 0; i < n; i++) {
            pref += a[i];
            ans += freq.get(pref - k);
            freq.increment(pref);
        }
        return ans;
    }

    private static Path resolveBaseDir() {
        Path cwd = Paths.get("").toAbsolutePath().normalize();
        if (cwd.getFileName() != null && cwd.getFileName().toString().equals("Generator")) {
            return cwd.getParent();
        }
        return cwd;
    }

    private static void writeCase(Path inDir, Path outDir, int id, int n, long k, long[] a) throws IOException {
        String nameIn = String.format("input%02d.txt", id);
        String nameOut = String.format("output%02d.txt", id);

        try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(n + " " + k);
            bw.newLine();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(a[i]);
            }
            bw.write(sb.toString());
            bw.newLine();
        }

        long ans = solve(n, k, a);
        try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            bw.write(Long.toString(ans));
            bw.newLine();
        }
    }

    private static long randBetween(Random rng, long lo, long hi) {
        long span = hi - lo + 1L;
        long r = (rng.nextLong() >>> 1) % span;
        return lo + r;
    }

    public static void main(String[] args) throws Exception {
        Path base = resolveBaseDir();
        Path inDir = base.resolve("Testcases").resolve("Input");
        Path outDir = base.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(20260021L);

        // 00..02: Exact PDF samples
        writeCase(inDir, outDir, 0, 5, 7L, new long[]{3, 4, 7, 2, -3});
        writeCase(inDir, outDir, 1, 4, 0L, new long[]{0, 0, 0, 0});
        writeCase(inDir, outDir, 2, 3, 5L, new long[]{1, 2, 3});

        // 03..19: Edge/base cases
        writeCase(inDir, outDir, 3, 1, 0L, new long[]{0});
        writeCase(inDir, outDir, 4, 1, 5L, new long[]{5});
        writeCase(inDir, outDir, 5, 1, -5L, new long[]{5});
        writeCase(inDir, outDir, 6, 1, MAX_VAL, new long[]{MAX_VAL});
        writeCase(inDir, outDir, 7, 1, -MAX_VAL, new long[]{-MAX_VAL});
        writeCase(inDir, outDir, 8, 2, 0L, new long[]{1, -1});
        writeCase(inDir, outDir, 9, 2, 0L, new long[]{-1, 1});
        writeCase(inDir, outDir, 10, 6, 0L, new long[]{1, -1, 1, -1, 1, -1});
        writeCase(inDir, outDir, 11, 5, 10L, new long[]{2, 2, 2, 2, 2});
        writeCase(inDir, outDir, 12, 5, -10L, new long[]{-2, -2, -2, -2, -2});
        writeCase(inDir, outDir, 13, 10, 0L, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
        writeCase(inDir, outDir, 14, 10, MAX_VAL, new long[]{MAX_VAL, -MAX_VAL, MAX_VAL, -MAX_VAL, MAX_VAL, -MAX_VAL, MAX_VAL, -MAX_VAL, MAX_VAL, -MAX_VAL});
        writeCase(inDir, outDir, 15, 8, 3L, new long[]{-1, 4, -2, 2, 3, 0, -3, 3});
        writeCase(inDir, outDir, 16, 7, 1_000_000_000L, new long[]{500_000_000L, 500_000_000L, -500_000_000L, 500_000_000L, 500_000_000L, 0L, 1_000_000_000L});
        writeCase(inDir, outDir, 17, 15, 100L, new long[]{-10, 10, -10, 10, 100, -100, 100, 0, 0, 50, 50, -50, 50, 100, -100});
        writeCase(inDir, outDir, 18, 20, -5L, new long[]{1, -2, -3, 0, 5, -5, -5, 2, 3, -5, 1, -1, -5, 4, -9, 5, -5, 0, 10, -15});
        writeCase(inDir, outDir, 19, 12, 1L, new long[]{1, -1, 1, -1, 1, -1, 1, -1, 1, -1, 1, -1});

        // 20..69: Mid-range random stress cases
        for (int t = 20; t <= 69; t++) {
            int n = 50 + rng.nextInt(9_951);
            long[] a = new long[n];
            int mode = t % 5;
            long k;
            if (mode == 0) {
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -10L, 10L);
                }
                k = randBetween(rng, -25L, 25L);
            } else if (mode == 1) {
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -1000L, 1000L);
                }
                k = randBetween(rng, -3000L, 3000L);
            } else if (mode == 2) {
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -MAX_VAL, MAX_VAL);
                }
                int l = rng.nextInt(n);
                int r = l + rng.nextInt(n - l);
                long sum = 0;
                for (int i = l; i <= r; i++) {
                    sum += a[i];
                }
                k = Math.abs(sum) <= MAX_VAL ? sum : randBetween(rng, -MAX_VAL, MAX_VAL);
            } else if (mode == 3) {
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0 ? 1L : -1L) * (1 + rng.nextInt(5));
                }
                k = 0L;
            } else {
                for (int i = 0; i < n; i++) {
                    a[i] = rng.nextBoolean() ? 0L : randBetween(rng, -100L, 100L);
                }
                k = randBetween(rng, -50L, 50L);
            }
            writeCase(inDir, outDir, t, n, k, a);
        }

        // 70..99: Pathological worst-case & max-constraint stress cases
        for (int t = 70; t <= 99; t++) {
            int n = (t >= 90 || t % 3 == 0) ? MAX_N : (150_000 + rng.nextInt(50_001));
            long[] a = new long[n];
            long k = 0L;
            if (t == 70 || t == 95) {
                // Maximum answer: all zeros, K = 0 => N*(N+1)/2 > 2e10
                k = 0L;
            } else if (t == 71 || t == 96) {
                // Alternating +1e9, -1e9, K = 0 => huge collisions on 0 and 1e9
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0) ? MAX_VAL : -MAX_VAL;
                }
                k = 0L;
            } else if (t == 72 || t == 97) {
                // Alternating +1e9, -1e9, K = 1e9
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0) ? MAX_VAL : -MAX_VAL;
                }
                k = MAX_VAL;
            } else if (t == 73 || t == 98) {
                // All +1e9 (tests 64-bit prefix sum up to 2e14), K = 1e9
                for (int i = 0; i < n; i++) {
                    a[i] = MAX_VAL;
                }
                k = MAX_VAL;
            } else if (t == 74 || t == 99) {
                // All -1e9, K = -1e9
                for (int i = 0; i < n; i++) {
                    a[i] = -MAX_VAL;
                }
                k = -MAX_VAL;
            } else if (t % 4 == 0) {
                // Power-of-two differences to test open-addressing hash mixing
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0) ? (1L << 19) : -(1L << 19);
                }
                k = 0L;
            } else if (t % 4 == 1) {
                // Random small values => many matches
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -3L, 3L);
                }
                k = randBetween(rng, -5L, 5L);
            } else if (t % 4 == 2) {
                // Large random values => mostly distinct prefix sums
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -MAX_VAL, MAX_VAL);
                }
                k = randBetween(rng, -MAX_VAL, MAX_VAL);
            } else {
                // Dense zeros with spikes
                for (int i = 0; i < n; i++) {
                    a[i] = (rng.nextInt(20) == 0) ? randBetween(rng, -5L, 5L) : 0L;
                }
                k = randBetween(rng, -2L, 2L);
            }
            writeCase(inDir, outDir, t, n, k, a);
        }
    }
}
