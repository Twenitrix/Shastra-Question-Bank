import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 20260303L;
    private static final int MAX_N = 200_000;
    private static final int MAX_VAL = 1_000_000_000;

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

    private static int mix(int x) {
        x ^= (x >>> 16);
        x *= 0x7feb352d;
        x ^= (x >>> 15);
        x *= 0x846ca68b;
        x ^= (x >>> 16);
        return x;
    }

    private static long solve(int n, int k, int[] a) {
        int cap = 16;
        int targetCap = n * 2;
        while (cap < targetCap) {
            cap <<= 1;
        }
        int mask = cap - 1;
        int[] keys = new int[cap];
        int[] counts = new int[cap];
        long ans = 0L;
        for (int i = 0; i < n; i++) {
            int x = a[i];
            long needLong = (long) k - x;
            if (needLong >= 1L && needLong <= MAX_VAL) {
                int need = (int) needLong;
                int slot = mix(need) & mask;
                while (keys[slot] != 0) {
                    if (keys[slot] == need) {
                        ans += counts[slot];
                        break;
                    }
                    slot = (slot + 1) & mask;
                }
            }
            int slot = mix(x) & mask;
            while (keys[slot] != 0 && keys[slot] != x) {
                slot = (slot + 1) & mask;
            }
            keys[slot] = x;
            counts[slot]++;
        }
        return ans;
    }

    private static void writeCase(Path inputDir, Path outputDir, int idx, int n, int k, int[] a) throws IOException {
        String nameIn = String.format("input%02d.txt", idx);
        String nameOut = String.format("output%02d.txt", idx);

        try (BufferedWriter bw = Files.newBufferedWriter(inputDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(n + " " + k);
            bw.newLine();
            for (int i = 0; i < n; i++) {
                if (i > 0) {
                    bw.write(' ');
                }
                bw.write(Integer.toString(a[i]));
            }
            bw.newLine();
        }
        long ans = solve(n, k, a);
        try (BufferedWriter bw = Files.newBufferedWriter(outputDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            bw.write(Long.toString(ans));
            bw.newLine();
        }
    }

    private static int[] makeRandomArray(int n, int maxVal, Random rng) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = 1 + rng.nextInt(maxVal);
        }
        return a;
    }

    private static int[] makePairedArray(int n, int k, int distinctBase, Random rng) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            if (rng.nextInt(4) == 0 && k > 1) {
                int v = 1 + rng.nextInt(Math.min(distinctBase, k - 1));
                a[i] = (i % 2 == 0) ? v : (k - v);
            } else {
                a[i] = 1 + rng.nextInt(MAX_VAL);
            }
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        Path base = resolveTestcasesDir();
        Path inputDir = base.resolve("Input");
        Path outputDir = base.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        // 00..02: Exact PDF samples
        writeCase(inputDir, outputDir, 0, 5, 6, new int[]{1, 5, 3, 3, 2});
        writeCase(inputDir, outputDir, 1, 4, 10, new int[]{5, 5, 5, 5});
        writeCase(inputDir, outputDir, 2, 3, 100, new int[]{1, 2, 3});

        // 03..19: Edge and base cases
        writeCase(inputDir, outputDir, 3, 1, 2, new int[]{1});
        writeCase(inputDir, outputDir, 4, 1, 1, new int[]{1});
        writeCase(inputDir, outputDir, 5, 2, 2, new int[]{1, 1});
        writeCase(inputDir, outputDir, 6, 2, 1, new int[]{1, 1});
        writeCase(inputDir, outputDir, 7, 2, MAX_VAL, new int[]{1, MAX_VAL - 1});
        writeCase(inputDir, outputDir, 8, 2, MAX_VAL, new int[]{MAX_VAL / 2, MAX_VAL / 2});
        writeCase(inputDir, outputDir, 9, 4, MAX_VAL, new int[]{MAX_VAL, MAX_VAL, 1, MAX_VAL - 1});
        writeCase(inputDir, outputDir, 10, 6, 7, new int[]{1, 6, 2, 5, 3, 4});
        writeCase(inputDir, outputDir, 11, 6, 6, new int[]{3, 3, 3, 1, 5, 3});
        writeCase(inputDir, outputDir, 12, 5, 1, new int[]{1, 2, 3, 4, 5});
        for (int idx = 13; idx <= 19; idx++) {
            int n = 10 + rng.nextInt(90);
            int k = 10 + rng.nextInt(100);
            writeCase(inputDir, outputDir, idx, n, k, makeRandomArray(n, 50, rng));
        }

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 1_000 + rng.nextInt(49_000);
            int k = (idx % 3 == 0) ? 200 : (1 + rng.nextInt(MAX_VAL));
            int[] a = (idx % 2 == 0)
                    ? makePairedArray(n, k, 1_000, rng)
                    : makeRandomArray(n, (idx % 3 == 0) ? 199 : MAX_VAL, rng);
            writeCase(inputDir, outputDir, idx, n, k, a);
        }

        // 70..99: Pathological and max-constraint stress cases
        // 70: All N = 2*10^5 elements equal 5*10^8, K = 10^9 -> ~2*10^10 pairs (overflows int!)
        {
            int[] a = new int[MAX_N];
            java.util.Arrays.fill(a, 500_000_000);
            writeCase(inputDir, outputDir, 70, MAX_N, MAX_VAL, a);
        }
        // 71: Half 1, half MAX_VAL - 1, K = MAX_VAL -> 10^10 pairs (overflows int!)
        {
            int[] a = new int[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                a[i] = (i % 2 == 0) ? 1 : (MAX_VAL - 1);
            }
            writeCase(inputDir, outputDir, 71, MAX_N, MAX_VAL, a);
        }
        // 72: Power-of-two multiples (hash collision torture test)
        {
            int[] a = new int[MAX_N];
            int k = (1 << 20);
            for (int i = 0; i < MAX_N; i++) {
                int shift = (i % 19);
                a[i] = 1 + ((i * (1 << 12)) % (k - 1));
                if (shift == 0 && i > 0) {
                    a[i] = k - a[i - 1];
                }
            }
            writeCase(inputDir, outputDir, 72, MAX_N, k, a);
        }
        // 73: All elements > K (0 pairs, max N)
        {
            int[] a = new int[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                a[i] = 100 + rng.nextInt(MAX_VAL - 100);
            }
            writeCase(inputDir, outputDir, 73, MAX_N, 50, a);
        }
        // 74: All distinct values 1..MAX_N summing to MAX_N + 1
        {
            int[] a = new int[MAX_N];
            for (int i = 0; i < MAX_N; i++) {
                a[i] = i + 1;
            }
            writeCase(inputDir, outputDir, 74, MAX_N, MAX_N + 1, a);
        }
        // 75..99: Max-constraint random stress cases
        for (int idx = 75; idx <= 99; idx++) {
            int n = (idx >= 90) ? MAX_N : (150_000 + rng.nextInt(50_001));
            int k = (idx % 2 == 0) ? MAX_VAL : (100_000 + rng.nextInt(MAX_VAL - 100_000));
            int[] a = (idx % 3 == 0)
                    ? makePairedArray(n, k, 50_000, rng)
                    : makeRandomArray(n, MAX_VAL, rng);
            writeCase(inputDir, outputDir, idx, n, k, a);
        }
    }
}
