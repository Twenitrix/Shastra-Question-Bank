import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Random;

public class gen {

    private static final int MAX_N = 100_000;
    private static final int MAX_COORD = 1_000_000_000;

    private static Path resolveBaseDir() {
        Path cwd = Paths.get("").toAbsolutePath().normalize();
        if (cwd.getFileName() != null && cwd.getFileName().toString().equals("Generator")) {
            return cwd.getParent();
        }
        return cwd;
    }

    private static void writeCase(Path inDir, Path outDir, int id, int[] ls, int[] rs) throws IOException {
        int n = ls.length;
        String nameIn = String.format("input%02d.txt", id);
        String nameOut = String.format("output%02d.txt", id);

        try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(Integer.toString(n));
            bw.newLine();
            for (int i = 0; i < n; i++) {
                bw.write(ls[i] + " " + rs[i]);
                bw.newLine();
            }
        }

        long[] packed = new long[n];
        for (int i = 0; i < n; i++) {
            packed[i] = ((long) ls[i] << 32) | (rs[i] & 0xFFFFFFFFL);
        }
        Arrays.sort(packed);

        int curL = (int) (packed[0] >>> 32);
        int curR = (int) packed[0];
        int cnt = 0;
        for (int i = 1; i < n; i++) {
            int l = (int) (packed[i] >>> 32);
            int r = (int) packed[i];
            if (l <= curR) {
                if (r > curR) {
                    curR = r;
                }
            } else {
                packed[cnt++] = ((long) curL << 32) | (curR & 0xFFFFFFFFL);
                curL = l;
                curR = r;
            }
        }
        packed[cnt++] = ((long) curL << 32) | (curR & 0xFFFFFFFFL);

        try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            bw.write(Integer.toString(cnt));
            bw.newLine();
            for (int i = 0; i < cnt; i++) {
                int l = (int) (packed[i] >>> 32);
                int r = (int) packed[i];
                bw.write(l + " " + r);
                bw.newLine();
            }
        }
    }

    private static void shufflePairs(Random rng, int[] ls, int[] rs) {
        for (int i = ls.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tl = ls[i];
            ls[i] = ls[j];
            ls[j] = tl;
            int tr = rs[i];
            rs[i] = rs[j];
            rs[j] = tr;
        }
    }

    public static void main(String[] args) throws Exception {
        Path base = resolveBaseDir();
        Path inDir = base.resolve("Testcases").resolve("Input");
        Path outDir = base.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(20260022L);

        // 00..02: Exact PDF samples
        writeCase(inDir, outDir, 0, new int[]{1, 2, 8, 15}, new int[]{3, 6, 10, 18});
        writeCase(inDir, outDir, 1, new int[]{1, 4, 0}, new int[]{4, 5, 0});
        writeCase(inDir, outDir, 2, new int[]{5}, new int[]{5});

        // 03..19: Edge/base cases
        writeCase(inDir, outDir, 3, new int[]{0}, new int[]{0});
        writeCase(inDir, outDir, 4, new int[]{0}, new int[]{MAX_COORD});
        writeCase(inDir, outDir, 5, new int[]{MAX_COORD}, new int[]{MAX_COORD});
        writeCase(inDir, outDir, 6, new int[]{1, 1, 1, 1}, new int[]{5, 5, 5, 5});
        writeCase(inDir, outDir, 7, new int[]{1, 2, 3, 4}, new int[]{10, 8, 6, 5});
        writeCase(inDir, outDir, 8, new int[]{10, 8, 6, 4, 2}, new int[]{10, 8, 6, 4, 2});
        writeCase(inDir, outDir, 9, new int[]{0, 1, 2, 3, 4}, new int[]{1, 2, 3, 4, 5});
        writeCase(inDir, outDir, 10, new int[]{4, 2, 0, 3, 1}, new int[]{5, 3, 1, 4, 2});
        writeCase(inDir, outDir, 11, new int[]{1, 1, 1, 2, 3}, new int[]{2, 10, 5, 3, 9});
        writeCase(inDir, outDir, 12, new int[]{0, MAX_COORD - 1, MAX_COORD}, new int[]{1, MAX_COORD, MAX_COORD});
        writeCase(inDir, outDir, 13, new int[]{5, 5, 5, 1, 2}, new int[]{5, 10, 6, 5, 3});
        writeCase(inDir, outDir, 14, new int[]{100, 1, 50, 25, 75}, new int[]{101, 2, 51, 26, 76});
        writeCase(inDir, outDir, 15, new int[]{10, 20, 15, 25, 0}, new int[]{20, 30, 25, 35, 10});
        writeCase(inDir, outDir, 16, new int[]{7, 7, 7, 7, 7, 7}, new int[]{7, 7, 7, 7, 7, 7});
        writeCase(inDir, outDir, 17, new int[]{0, 10, 5, 2, 8}, new int[]{3, 12, 7, 6, 11});
        writeCase(inDir, outDir, 18, new int[]{999_999_990, 0, 500_000_000}, new int[]{MAX_COORD, 500_000_000, 999_999_990});
        writeCase(inDir, outDir, 19, new int[]{3, 1, 4, 1, 5, 9, 2, 6}, new int[]{4, 2, 4, 3, 6, 10, 3, 8});

        // 20..69: Mid-range random stress cases
        for (int t = 20; t <= 69; t++) {
            int n = 50 + rng.nextInt(4951);
            int[] ls = new int[n];
            int[] rs = new int[n];
            int mode = t % 4;
            if (mode == 0) {
                for (int i = 0; i < n; i++) {
                    int l = rng.nextInt(n * 2);
                    int len = rng.nextInt(15);
                    ls[i] = l;
                    rs[i] = Math.min(MAX_COORD, l + len);
                }
            } else if (mode == 1) {
                for (int i = 0; i < n; i++) {
                    int a = rng.nextInt(MAX_COORD + 1);
                    int b = rng.nextInt(MAX_COORD + 1);
                    ls[i] = Math.min(a, b);
                    rs[i] = Math.max(a, b);
                }
            } else if (mode == 2) {
                for (int i = 0; i < n; i++) {
                    int l = rng.nextInt(500);
                    int len = rng.nextInt(50);
                    ls[i] = l;
                    rs[i] = l + len;
                }
            } else {
                for (int i = 0; i < n; i++) {
                    int p = rng.nextInt(1000);
                    ls[i] = p;
                    rs[i] = p + (rng.nextInt(3) == 0 ? 0 : rng.nextInt(3));
                }
            }
            writeCase(inDir, outDir, t, ls, rs);
        }

        // 70..99: Pathological worst-case & max-constraint stress cases
        for (int t = 70; t <= 99; t++) {
            int n = (t >= 90 || t % 3 == 0) ? MAX_N : (75_000 + rng.nextInt(25_001));
            int[] ls = new int[n];
            int[] rs = new int[n];
            if (t == 70 || t == 95) {
                // All disjoint point/short intervals -> C = N
                for (int i = 0; i < n; i++) {
                    ls[i] = i * 2;
                    rs[i] = i * 2 + 1;
                }
                shufflePairs(rng, ls, rs);
            } else if (t == 71 || t == 96) {
                // Chain of touching intervals in reverse order -> merges into 1 [0, N]
                for (int i = 0; i < n; i++) {
                    int idx = n - 1 - i;
                    ls[i] = idx;
                    rs[i] = idx + 1;
                }
            } else if (t == 72 || t == 97) {
                // Deeply nested intervals inside [0, 1e9]
                for (int i = 0; i < n; i++) {
                    ls[i] = i;
                    rs[i] = MAX_COORD - i;
                }
                shufflePairs(rng, ls, rs);
            } else if (t == 73 || t == 98) {
                // Identical max-coordinate intervals
                for (int i = 0; i < n; i++) {
                    ls[i] = 0;
                    rs[i] = MAX_COORD;
                }
            } else if (t == 74 || t == 99) {
                // Random huge intervals at max N near 10^9 boundary
                for (int i = 0; i < n; i++) {
                    int a = MAX_COORD - rng.nextInt(200_000);
                    int b = MAX_COORD - rng.nextInt(200_000);
                    ls[i] = Math.min(a, b);
                    rs[i] = Math.max(a, b);
                }
            } else if (t % 3 == 0) {
                // Dense overlapping clusters at scale
                for (int i = 0; i < n; i++) {
                    int baseCoord = rng.nextInt(100) * 10_000_000;
                    int l = baseCoord + rng.nextInt(20_000);
                    int r = l + rng.nextInt(10_000);
                    ls[i] = l;
                    rs[i] = Math.min(MAX_COORD, r);
                }
            } else if (t % 3 == 1) {
                // Strictly sorted intervals with occasional gaps
                int cur = 0;
                for (int i = 0; i < n; i++) {
                    if (rng.nextInt(10) == 0) {
                        cur += 2;
                    }
                    ls[i] = cur;
                    int step = rng.nextInt(5);
                    rs[i] = cur + step;
                    cur += step;
                }
                shufflePairs(rng, ls, rs);
            } else {
                // Organ-pipe start times with max range
                for (int i = 0; i < n; i++) {
                    int v = (i < n / 2) ? i : (n - 1 - i);
                    ls[i] = v * 1000;
                    rs[i] = v * 1000 + rng.nextInt(1500);
                }
            }
            writeCase(inDir, outDir, t, ls, rs);
        }
    }
}
