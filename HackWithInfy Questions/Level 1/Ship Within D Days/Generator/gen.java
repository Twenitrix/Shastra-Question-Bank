import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static boolean canShip(int[] weights, int daysLimit, long capacity) {
        int days = 1;
        long currentLoad = 0;
        for (int w : weights) {
            if (currentLoad + w > capacity) {
                days++;
                if (days > daysLimit) {
                    return false;
                }
                currentLoad = w;
            } else {
                currentLoad += w;
            }
        }
        return true;
    }

    private static long solve(int n, int d, int[] weights) {
        long low = 0;
        long high = 0;
        for (int i = 0; i < n; i++) {
            if (weights[i] > low) {
                low = weights[i];
            }
            high += weights[i];
        }
        while (low < high) {
            long mid = low + ((high - low) >>> 1);
            if (canShip(weights, d, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    private static Path resolveBaseDir() {
        Path cwd = Paths.get("").toAbsolutePath().normalize();
        if (cwd.getFileName() != null && "Generator".equals(cwd.getFileName().toString())) {
            Path parent = cwd.getParent();
            if (parent != null) {
                return parent;
            }
        }
        return cwd;
    }

    private static void writeCase(Path inDir, Path outDir, int idx, int n, int d, int[] weights) throws IOException {
        StringBuilder sb = new StringBuilder(n * 6 + 32);
        sb.append(n).append(' ').append(d).append('\n');
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(weights[i]);
        }
        sb.append('\n');

        long ans = solve(n, d, weights);
        String nameIn = String.format("input%02d.txt", idx);
        String nameOut = String.format("output%02d.txt", idx);
        Files.writeString(inDir.resolve(nameIn), sb.toString(), StandardCharsets.UTF_8);
        Files.writeString(outDir.resolve(nameOut), ans + "\n", StandardCharsets.UTF_8);
    }

    private static int[] constantArray(int n, int val) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = val;
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = resolveBaseDir();
        Path inDir = baseDir.resolve("Testcases").resolve("Input");
        Path outDir = baseDir.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(1602026L);

        // 00..02: Exact PDF sample cases
        writeCase(inDir, outDir, 0, 10, 5, new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        writeCase(inDir, outDir, 1, 5, 1, new int[]{3, 2, 2, 4, 1});
        writeCase(inDir, outDir, 2, 3, 3, new int[]{9, 8, 7});

        // 03..19: Edge and base cases
        writeCase(inDir, outDir, 3, 1, 1, new int[]{1});
        writeCase(inDir, outDir, 4, 1, 1, new int[]{10000});
        writeCase(inDir, outDir, 5, 2, 1, new int[]{10000, 10000});
        writeCase(inDir, outDir, 6, 2, 2, new int[]{1, 10000});
        writeCase(inDir, outDir, 7, 5, 5, new int[]{5, 5, 5, 5, 5});
        writeCase(inDir, outDir, 8, 6, 2, new int[]{1, 1, 1, 1, 1, 10000});
        writeCase(inDir, outDir, 9, 6, 2, new int[]{10000, 1, 1, 1, 1, 1});
        writeCase(inDir, outDir, 10, 7, 3, new int[]{1, 10000, 1, 10000, 1, 10000, 1});
        writeCase(inDir, outDir, 11, 10, 10, constantArray(10, 1));
        writeCase(inDir, outDir, 12, 10, 1, constantArray(10, 10000));
        writeCase(inDir, outDir, 13, 10, 3, new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1});
        writeCase(inDir, outDir, 14, 15, 4, new int[]{7, 2, 5, 10, 8, 1, 4, 9, 3, 6, 12, 2, 8, 5, 11});
        writeCase(inDir, outDir, 15, 20, 5, constantArray(20, 7));
        writeCase(inDir, outDir, 16, 20, 6, constantArray(20, 7));
        writeCase(inDir, outDir, 17, 50, 2, constantArray(50, 100));
        writeCase(inDir, outDir, 18, 50, 49, constantArray(50, 100));
        writeCase(inDir, outDir, 19, 100, 1, constantArray(100, 10000));

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 200 + rng.nextInt(4800);
            int d;
            int mode = idx % 5;
            if (mode == 0) {
                d = 1 + rng.nextInt(Math.max(1, n / 20));
            } else if (mode == 1) {
                d = Math.max(1, n - rng.nextInt(Math.max(1, n / 10)));
            } else {
                d = 1 + rng.nextInt(n);
            }
            int[] w = new int[n];
            int maxW = (idx % 3 == 0) ? 10000 : (50 + rng.nextInt(500));
            for (int i = 0; i < n; i++) {
                w[i] = 1 + rng.nextInt(maxW);
            }
            writeCase(inDir, outDir, idx, n, d, w);
        }

        // 70..99: Pathological worst-case and boundary max-constraint stress cases
        for (int idx = 70; idx <= 99; idx++) {
            int n = 100000;
            int d;
            int[] w = new int[n];
            if (idx == 70) {
                // Max N, D = 1, all max weight => sum = 10^9
                d = 1;
                w = constantArray(n, 10000);
            } else if (idx == 71) {
                // Max N, D = N, random max weights
                d = n;
                for (int i = 0; i < n; i++) {
                    w[i] = 1 + rng.nextInt(10000);
                }
            } else if (idx == 72) {
                // Single massive spike at end
                d = 2;
                for (int i = 0; i < n - 1; i++) {
                    w[i] = 1;
                }
                w[n - 1] = 10000;
            } else if (idx == 73) {
                // Single massive spike in middle
                d = 3;
                for (int i = 0; i < n; i++) {
                    w[i] = 100;
                }
                w[n / 2] = 10000;
            } else if (idx == 74) {
                // Strictly increasing weights
                d = 500;
                for (int i = 0; i < n; i++) {
                    w[i] = 1 + (i % 10000);
                }
            } else if (idx == 75) {
                // Strictly decreasing weights
                d = 500;
                for (int i = 0; i < n; i++) {
                    w[i] = 10000 - (i % 10000);
                }
            } else if (idx == 76) {
                // Alternating extremes
                d = 25000;
                for (int i = 0; i < n; i++) {
                    w[i] = (i % 2 == 0) ? 10000 : 1;
                }
            } else if (idx == 77) {
                // All max weights, D = 33333 (exact divisibility check)
                d = 33333;
                w = constantArray(n, 10000);
            } else if (idx == 78) {
                // All 1s, D = 7
                d = 7;
                w = constantArray(n, 1);
            } else if (idx == 79) {
                // D = N - 1, all max weights => forces 2 packages on one day
                d = n - 1;
                w = constantArray(n, 10000);
            } else {
                // Max N = 100000 with varied D and random full-range weights
                int bucket = idx % 4;
                if (bucket == 0) {
                    d = 2 + rng.nextInt(20);
                } else if (bucket == 1) {
                    d = 100 + rng.nextInt(5000);
                } else if (bucket == 2) {
                    d = 50000 + rng.nextInt(49999);
                } else {
                    d = 1 + rng.nextInt(n);
                }
                for (int i = 0; i < n; i++) {
                    w[i] = 1 + rng.nextInt(10000);
                }
            }
            writeCase(inDir, outDir, idx, n, d, w);
        }
    }
}
