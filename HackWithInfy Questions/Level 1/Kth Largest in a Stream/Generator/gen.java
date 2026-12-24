import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {

    private static final int MAX_N = 200_000;
    private static final long MAX_VAL_32 = 1_000_000_000L;
    private static final long MAX_VAL_64 = 1_000_000_000_000_000L;

    private static void siftUp(long[] heap, int idx) {
        long val = heap[idx];
        while (idx > 1) {
            int parent = idx >>> 1;
            if (heap[parent] <= val) {
                break;
            }
            heap[idx] = heap[parent];
            idx = parent;
        }
        heap[idx] = val;
    }

    private static void siftDown(long[] heap, int size, int idx) {
        long val = heap[idx];
        int half = size >>> 1;
        while (idx <= half) {
            int child = idx << 1;
            int right = child + 1;
            if (right <= size && heap[right] < heap[child]) {
                child = right;
            }
            if (val <= heap[child]) {
                break;
            }
            heap[idx] = heap[child];
            idx = child;
        }
        heap[idx] = val;
    }

    private static long[] solve(int n, int k, long[] a) {
        long[] ans = new long[n];
        long[] heap = new long[k + 1];
        int size = 0;
        for (int i = 0; i < n; i++) {
            long x = a[i];
            if (size < k) {
                heap[++size] = x;
                siftUp(heap, size);
            } else if (x > heap[1]) {
                heap[1] = x;
                siftDown(heap, size, 1);
            }
            ans[i] = (size < k) ? -1L : heap[1];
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

    private static void writeCase(Path inDir, Path outDir, int id, int n, int k, long[] a) throws IOException {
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

        long[] ans = solve(n, k, a);
        try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(ans[i]);
            }
            bw.write(sb.toString());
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

        Random rng = new Random(20260023L);

        // 00..02: Exact PDF samples
        writeCase(inDir, outDir, 0, 6, 3, new long[]{4, 5, 8, 2, 9, 1});
        writeCase(inDir, outDir, 1, 3, 3, new long[]{1, 1, 1});
        writeCase(inDir, outDir, 2, 4, 1, new long[]{3, 1, 4, 1});

        // 03..19: Edge/base cases
        writeCase(inDir, outDir, 3, 1, 1, new long[]{42});
        writeCase(inDir, outDir, 4, 1, 1, new long[]{-MAX_VAL_64});
        writeCase(inDir, outDir, 5, 1, 1, new long[]{MAX_VAL_64});
        writeCase(inDir, outDir, 6, 5, 1, new long[]{5, 4, 3, 2, 1});
        writeCase(inDir, outDir, 7, 5, 1, new long[]{1, 2, 3, 4, 5});
        writeCase(inDir, outDir, 8, 5, 5, new long[]{10, -2, 7, -1, 0});
        writeCase(inDir, outDir, 9, 6, 2, new long[]{-1, -1, -1, -2, 0, -1});
        writeCase(inDir, outDir, 10, 7, 4, new long[]{-10, -20, -5, -15, -1, -30, 0});
        writeCase(inDir, outDir, 11, 8, 3, new long[]{MAX_VAL_32, -MAX_VAL_32, MAX_VAL_32, 0, MAX_VAL_32 - 1, -1, 5, 10});
        writeCase(inDir, outDir, 12, 8, 4, new long[]{MAX_VAL_64, MAX_VAL_64 - 1, -MAX_VAL_64, MAX_VAL_64 - 2, MAX_VAL_64, 0, 1, 2});
        writeCase(inDir, outDir, 13, 10, 5, new long[]{5, 5, 5, 5, 5, 5, 5, 5, 5, 5});
        writeCase(inDir, outDir, 14, 10, 2, new long[]{100, 90, 80, 70, 60, 50, 40, 30, 20, 10});
        writeCase(inDir, outDir, 15, 10, 2, new long[]{10, 20, 30, 40, 50, 60, 70, 80, 90, 100});
        writeCase(inDir, outDir, 16, 12, 6, new long[]{1, 100, 2, 99, 3, 98, 4, 97, 5, 96, 6, 95});
        writeCase(inDir, outDir, 17, 15, 7, new long[]{-5, -4, -3, -2, -1, 0, 1, 2, 3, 4, 5, -1, -1, 10, 10});
        writeCase(inDir, outDir, 18, 9, 8, new long[]{9, 8, 7, 6, 5, 4, 3, 2, 1});
        writeCase(inDir, outDir, 19, 10, 10, new long[]{10, 20, 30, 40, 50, 60, 70, 80, 90, 100});

        // 20..69: Mid-range random stress cases
        for (int t = 20; t <= 69; t++) {
            int n = 50 + rng.nextInt(9_951);
            int k;
            int mode = t % 5;
            if (mode == 0) {
                k = 1;
            } else if (mode == 1) {
                k = n;
            } else if (mode == 2) {
                k = 1 + rng.nextInt(Math.min(n, 50));
            } else if (mode == 3) {
                k = Math.max(1, n / 2);
            } else {
                k = 1 + rng.nextInt(n);
            }
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                if (t % 3 == 0) {
                    a[i] = randBetween(rng, -MAX_VAL_32, MAX_VAL_32);
                } else if (t % 3 == 1) {
                    a[i] = randBetween(rng, -MAX_VAL_64, MAX_VAL_64);
                } else {
                    a[i] = 1 + rng.nextInt(1_000_000_000);
                }
            }
            writeCase(inDir, outDir, t, n, k, a);
        }

        // 70..99: Pathological worst-case & max-constraint stress cases
        for (int t = 70; t <= 99; t++) {
            int n = (t >= 90 || t % 3 == 0) ? MAX_N : (150_000 + rng.nextInt(50_001));
            int k;
            long[] a = new long[n];
            if (t == 70 || t == 95) {
                // Strictly increasing with K = N/2 -> forces heap replacement on EVERY arrival
                k = n / 2;
                for (int i = 0; i < n; i++) {
                    a[i] = (long) i * 1_000_000_000L - MAX_VAL_64 / 2;
                }
            } else if (t == 71 || t == 96) {
                // Strictly decreasing with K = N/2 -> tests early ignore path
                k = n / 2;
                for (int i = 0; i < n; i++) {
                    a[i] = MAX_VAL_64 - (long) i * 1_000_000L;
                }
            } else if (t == 72 || t == 97) {
                // K = 1 at max N
                k = 1;
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -MAX_VAL_64, MAX_VAL_64);
                }
            } else if (t == 73 || t == 98) {
                // K = N at max N
                k = n;
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -MAX_VAL_32, MAX_VAL_32);
                }
            } else if (t == 74 || t == 99) {
                // All identical 64-bit extremes with K = N/3
                k = n / 3;
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0) ? MAX_VAL_64 : -MAX_VAL_64;
                }
            } else if (t % 2 == 0) {
                // Large K = N - 10 with noisy upward drift
                k = Math.max(1, n - 10);
                for (int i = 0; i < n; i++) {
                    a[i] = (long) i * 100_000L + randBetween(rng, -5_000_000L, 5_000_000L);
                }
            } else {
                // Random K and 64-bit values
                k = 1 + rng.nextInt(n);
                for (int i = 0; i < n; i++) {
                    a[i] = randBetween(rng, -MAX_VAL_64, MAX_VAL_64);
                }
            }
            writeCase(inDir, outDir, t, n, k, a);
        }
    }
}
