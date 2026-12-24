import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {

    private static final int MAX_N = 200_000;
    private static final int MAX_M = 200_000;

    private static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private static int[] solve(int n, int m, int[] us, int[] vs) {
        int[] parent = new int[n + 1];
        int[] size = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        int[] ans = new int[m];
        int components = n;
        for (int i = 0; i < m; i++) {
            int ru = find(parent, us[i]);
            int rv = find(parent, vs[i]);
            if (ru != rv) {
                if (size[ru] < size[rv]) {
                    int tmp = ru;
                    ru = rv;
                    rv = tmp;
                }
                parent[rv] = ru;
                size[ru] += size[rv];
                components--;
            }
            ans[i] = components;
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

    private static void writeCase(Path inDir, Path outDir, int id, int n, int[] us, int[] vs) throws IOException {
        int m = us.length;
        String nameIn = String.format("input%02d.txt", id);
        String nameOut = String.format("output%02d.txt", id);

        try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(n + " " + m);
            bw.newLine();
            for (int i = 0; i < m; i++) {
                bw.write(us[i] + " " + vs[i]);
                bw.newLine();
            }
        }

        int[] ans = solve(n, m, us, vs);
        try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m; i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(ans[i]);
            }
            bw.write(sb.toString());
            bw.newLine();
        }
    }

    public static void main(String[] args) throws Exception {
        Path base = resolveBaseDir();
        Path inDir = base.resolve("Testcases").resolve("Input");
        Path outDir = base.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(20260025L);

        // 00..02: Exact PDF samples
        writeCase(inDir, outDir, 0, 5, new int[]{1, 3, 2, 1}, new int[]{2, 4, 3, 4});
        writeCase(inDir, outDir, 1, 3, new int[]{1, 1}, new int[]{2, 2});
        writeCase(inDir, outDir, 2, 4, new int[]{2}, new int[]{3});

        // 03..19: Edge/base cases
        writeCase(inDir, outDir, 3, 1, new int[]{1}, new int[]{1});
        writeCase(inDir, outDir, 4, 1, new int[]{1, 1, 1}, new int[]{1, 1, 1});
        writeCase(inDir, outDir, 5, 2, new int[]{1, 2, 1}, new int[]{1, 2, 2});
        writeCase(inDir, outDir, 6, 5, new int[]{1, 2, 3, 4}, new int[]{2, 3, 4, 5});
        writeCase(inDir, outDir, 7, 5, new int[]{4, 3, 2, 1}, new int[]{5, 4, 3, 2});
        writeCase(inDir, outDir, 8, 6, new int[]{1, 2, 3, 4, 5, 6}, new int[]{1, 2, 3, 4, 5, 6});
        writeCase(inDir, outDir, 9, 6, new int[]{1, 3, 5, 1, 3, 1}, new int[]{2, 4, 6, 3, 5, 5});
        writeCase(inDir, outDir, 10, 7, new int[]{1, 1, 1, 1, 1, 1}, new int[]{2, 3, 4, 5, 6, 7});
        writeCase(inDir, outDir, 11, 8, new int[]{1, 2, 1, 3, 1, 4, 1, 5}, new int[]{2, 3, 3, 4, 4, 5, 5, 6});
        writeCase(inDir, outDir, 12, 10, new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 1}, new int[]{2, 3, 4, 5, 6, 7, 8, 9, 10, 10});
        writeCase(inDir, outDir, 13, 10, new int[]{1, 10, 2, 9, 3, 8, 4, 7, 5}, new int[]{10, 2, 9, 3, 8, 4, 7, 5, 6});
        writeCase(inDir, outDir, 14, 12, new int[]{1, 2, 3, 4, 5, 6}, new int[]{1, 2, 3, 4, 5, 6});
        writeCase(inDir, outDir, 15, 200_000, new int[]{1}, new int[]{200_000});
        writeCase(inDir, outDir, 16, 4, new int[]{1, 2, 3, 4, 1, 2, 3, 4}, new int[]{2, 3, 4, 1, 3, 4, 1, 2});
        writeCase(inDir, outDir, 17, 100, new int[]{50, 50, 50, 50}, new int[]{1, 2, 3, 4});
        writeCase(inDir, outDir, 18, 9, new int[]{1, 4, 7, 2, 5, 8, 3, 6}, new int[]{2, 5, 8, 3, 6, 9, 4, 7});
        writeCase(inDir, outDir, 19, 15, new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14}, new int[]{2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15});

        // 20..69: Mid-range random stress cases
        for (int t = 20; t <= 69; t++) {
            int n = 50 + rng.nextInt(9_951);
            int m = 50 + rng.nextInt(14_951);
            int[] us = new int[m];
            int[] vs = new int[m];
            int mode = t % 4;
            if (mode == 0) {
                for (int i = 0; i < m; i++) {
                    us[i] = 1 + rng.nextInt(n);
                    vs[i] = 1 + rng.nextInt(n);
                }
            } else if (mode == 1) {
                // Binary tree merges
                for (int i = 0; i < m; i++) {
                    if (i + 2 <= n) {
                        us[i] = (i + 2) / 2;
                        vs[i] = i + 2;
                    } else {
                        us[i] = 1 + rng.nextInt(n);
                        vs[i] = 1 + rng.nextInt(n);
                    }
                }
            } else if (mode == 2) {
                // Many small disjoint cliques
                int block = 10;
                for (int i = 0; i < m; i++) {
                    int baseCluster = (rng.nextInt(Math.max(1, n / block))) * block + 1;
                    int lim = Math.min(block, n - baseCluster + 1);
                    us[i] = baseCluster + rng.nextInt(lim);
                    vs[i] = baseCluster + rng.nextInt(lim);
                }
            } else {
                // Sparse edges + duplicates
                for (int i = 0; i < m; i++) {
                    if (i > 0 && rng.nextInt(3) == 0) {
                        us[i] = us[i - 1];
                        vs[i] = vs[i - 1];
                    } else {
                        us[i] = 1 + rng.nextInt(n);
                        vs[i] = 1 + rng.nextInt(n);
                    }
                }
            }
            writeCase(inDir, outDir, t, n, us, vs);
        }

        // 70..99: Pathological worst-case & max-constraint stress cases
        for (int t = 70; t <= 99; t++) {
            int n = (t >= 90 || t % 3 == 0) ? MAX_N : (150_000 + rng.nextInt(50_001));
            int m = (t >= 90 || t % 3 == 0) ? MAX_M : (150_000 + rng.nextInt(50_001));
            int[] us = new int[m];
            int[] vs = new int[m];

            if (t == 70 || t == 95) {
                // Long chain of N-1 merges then redundant queries -> tests iterative DSU depth
                for (int i = 0; i < m; i++) {
                    if (i < n - 1) {
                        us[i] = i + 1;
                        vs[i] = i + 2;
                    } else {
                        us[i] = 1;
                        vs[i] = n;
                    }
                }
            } else if (t == 71 || t == 96) {
                // Pairwise doubling merges (worst-case union-by-size balanced tree depth ~ log N)
                int idx = 0;
                for (int step = 1; step < n && idx < m; step <<= 1) {
                    for (int u = 1; u + step <= n && idx < m; u += (step << 1)) {
                        us[idx] = u;
                        vs[idx] = u + step;
                        idx++;
                    }
                }
                while (idx < m) {
                    us[idx] = 1 + rng.nextInt(n);
                    vs[idx] = 1 + rng.nextInt(n);
                    idx++;
                }
            } else if (t == 72 || t == 97) {
                // All self-loops / duplicate single edge -> components never drop past N or N-1
                for (int i = 0; i < m; i++) {
                    us[i] = (i % n) + 1;
                    vs[i] = (i % n) + 1;
                }
            } else if (t == 73 || t == 98) {
                // Star graph centered at 1 then heavy redundant edges
                for (int i = 0; i < m; i++) {
                    if (i < n - 1) {
                        us[i] = 1;
                        vs[i] = i + 2;
                    } else {
                        us[i] = 1 + rng.nextInt(n);
                        vs[i] = 1 + rng.nextInt(n);
                    }
                }
            } else {
                // Random max-scale graph
                for (int i = 0; i < m; i++) {
                    us[i] = 1 + rng.nextInt(n);
                    vs[i] = 1 + rng.nextInt(n);
                }
            }
            writeCase(inDir, outDir, t, n, us, vs);
        }
    }
}
