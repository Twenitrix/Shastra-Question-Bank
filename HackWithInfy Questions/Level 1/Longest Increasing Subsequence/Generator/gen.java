import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static int solve(int[] a) {
        int n = a.length;
        int[] tails = new int[n];
        int len = 0;
        for (int x : a) {
            int lo = 0;
            int hi = len;
            while (lo < hi) {
                int mid = lo + ((hi - lo) >>> 1);
                if (tails[mid] < x) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = x;
            if (lo == len) {
                len++;
            }
        }
        return len;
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

    private static void writeCase(Path inDir, Path outDir, int idx, int[] a) throws IOException {
        int n = a.length;
        StringBuilder sb = new StringBuilder(n * 12 + 16);
        sb.append(n).append('\n');
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(a[i]);
        }
        sb.append('\n');

        int ans = solve(a);
        Files.writeString(inDir.resolve(String.format("input%02d.txt", idx)), sb.toString(), StandardCharsets.UTF_8);
        Files.writeString(outDir.resolve(String.format("output%02d.txt", idx)), ans + "\n", StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = resolveBaseDir();
        Path inDir = baseDir.resolve("Testcases").resolve("Input");
        Path outDir = baseDir.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(1902026L);

        // 00..02: Exact PDF sample cases
        writeCase(inDir, outDir, 0, new int[]{10, 9, 2, 5, 3, 7, 101, 18});
        writeCase(inDir, outDir, 1, new int[]{5, 5, 5, 5});
        writeCase(inDir, outDir, 2, new int[]{3});

        // 03..19: Edge and base cases
        writeCase(inDir, outDir, 3, new int[]{-1000000000});
        writeCase(inDir, outDir, 4, new int[]{1000000000});
        writeCase(inDir, outDir, 5, new int[]{0});
        writeCase(inDir, outDir, 6, new int[]{1, 2});
        writeCase(inDir, outDir, 7, new int[]{2, 1});
        writeCase(inDir, outDir, 8, new int[]{-1000000000, 0, 1000000000});
        writeCase(inDir, outDir, 9, new int[]{1000000000, 0, -1000000000});
        writeCase(inDir, outDir, 10, new int[]{-5, -4, -3, -2, -1, 0, 1, 2, 3, 4});
        writeCase(inDir, outDir, 11, new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1});
        writeCase(inDir, outDir, 12, new int[]{1, 2, 2, 3, 3, 3, 4, 4, 4, 4});
        writeCase(inDir, outDir, 13, new int[]{0, 8, 4, 12, 2, 10, 6, 14, 1, 9, 5, 13, 3, 11, 7, 15});
        writeCase(inDir, outDir, 14, new int[]{1, 100, 2, 99, 3, 98, 4, 97, 5, 96});
        writeCase(inDir, outDir, 15, new int[]{-10, -10, -9, -11, -8, -8, -7, -12, -6});
        writeCase(inDir, outDir, 16, new int[]{3, 4, 5, 1, 2, 6, 7});
        writeCase(inDir, outDir, 17, new int[]{10, 20, 30, 1, 2, 3, 4, 5});
        writeCase(inDir, outDir, 18, new int[]{7, 7, 7, 8, 8, 7, 7, 9, 9, 8});
        writeCase(inDir, outDir, 19, new int[]{1000000000, -1000000000, 1000000000, -1000000000, 0});

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 200 + rng.nextInt(4800);
            int[] a = new int[n];
            int mode = idx % 5;
            if (mode == 0) {
                // Full range [-10^9, 10^9]
                for (int i = 0; i < n; i++) {
                    a[i] = rng.nextInt(2000000001) - 1000000000;
                }
            } else if (mode == 1) {
                // Small alphabet (many duplicates)
                for (int i = 0; i < n; i++) {
                    a[i] = rng.nextInt(30) - 15;
                }
            } else if (mode == 2) {
                // Noisy increasing sequence
                for (int i = 0; i < n; i++) {
                    a[i] = i * 10 + rng.nextInt(200) - 100;
                }
            } else if (mode == 3) {
                // Noisy decreasing sequence
                for (int i = 0; i < n; i++) {
                    a[i] = (n - i) * 10 + rng.nextInt(200) - 100;
                }
            } else {
                // Sawtooth waves
                int period = 10 + rng.nextInt(40);
                for (int i = 0; i < n; i++) {
                    a[i] = (i % period) + rng.nextInt(5);
                }
            }
            writeCase(inDir, outDir, idx, a);
        }

        // 70..99: Pathological worst-case and max-constraint stress cases (N = 100000)
        for (int idx = 70; idx <= 99; idx++) {
            int n = 100000;
            int[] a = new int[n];
            if (idx == 70) {
                // Strictly increasing of max length 100000
                for (int i = 0; i < n; i++) {
                    a[i] = i - 50000;
                }
            } else if (idx == 71) {
                // Strictly decreasing of length 100000 (LIS = 1)
                for (int i = 0; i < n; i++) {
                    a[i] = 100000 - i;
                }
            } else if (idx == 72) {
                // All identical extreme values (LIS = 1)
                for (int i = 0; i < n; i++) {
                    a[i] = 1000000000;
                }
            } else if (idx == 73) {
                // Alternating -10^9 and +10^9 (LIS = 2)
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0) ? -1000000000 : 1000000000;
                }
            } else if (idx == 74) {
                // Blocks of decreasing runs whose mins increase (classic O(N^2) killer, LIS ~ 316)
                int block = 316;
                int val = 0;
                for (int start = 0; start < n; start += block) {
                    int end = Math.min(n, start + block);
                    int len = end - start;
                    for (int j = 0; j < len; j++) {
                        a[start + j] = val + (len - j);
                    }
                    val += block + 1;
                }
            } else if (idx == 75) {
                // Strictly increasing with extreme bounds spanning [-10^9, +10^9]
                for (int i = 0; i < n; i++) {
                    a[i] = -1000000000 + i * 20000;
                }
            } else if (idx == 76) {
                // Two long increasing sequences interleaved
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 2 == 0) ? (i / 2) : (500000 + i / 2);
                }
            } else {
                // Random N = 100000 across full [-10^9, 10^9] and constrained ranges
                if (idx % 3 == 0) {
                    for (int i = 0; i < n; i++) {
                        a[i] = rng.nextInt(2000000001) - 1000000000;
                    }
                } else if (idx % 3 == 1) {
                    for (int i = 0; i < n; i++) {
                        a[i] = rng.nextInt(1000) - 500;
                    }
                } else {
                    for (int i = 0; i < n; i++) {
                        a[i] = (i / 3) + rng.nextInt(1000) - 500;
                    }
                }
            }
            writeCase(inDir, outDir, idx, a);
        }
    }
}
