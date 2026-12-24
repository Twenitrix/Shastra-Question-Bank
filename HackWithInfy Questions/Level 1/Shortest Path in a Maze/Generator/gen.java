import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static int solve(int n, int m, byte[] gridOrig) {
        int total = n * m;
        int target = total - 1;
        if (gridOrig[0] == '1' || gridOrig[target] == '1') {
            return -1;
        }
        if (target == 0) {
            return 0;
        }

        byte[] grid = new byte[total];
        System.arraycopy(gridOrig, 0, grid, 0, total);
        int[] queue = new int[total];
        int[] dist = new int[total];
        int head = 0;
        int tail = 0;

        grid[0] = '1';
        dist[0] = 0;
        queue[tail++] = 0;

        while (head < tail) {
            int cur = queue[head++];
            int nextDist = dist[cur] + 1;
            int r = cur / m;
            int c = cur - r * m;

            if (r > 0) {
                int next = cur - m;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
            if (r + 1 < n) {
                int next = cur + m;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
            if (c > 0) {
                int next = cur - 1;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
            if (c + 1 < m) {
                int next = cur + 1;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
        }

        return -1;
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

    private static void writeCase(Path inDir, Path outDir, int idx, int n, int m, byte[] grid) throws IOException {
        StringBuilder sb = new StringBuilder(n * (m + 1) + 24);
        sb.append(n).append(' ').append(m).append('\n');
        for (int r = 0; r < n; r++) {
            int base = r * m;
            for (int c = 0; c < m; c++) {
                sb.append((char) grid[base + c]);
            }
            sb.append('\n');
        }

        int ans = solve(n, m, grid);
        Files.writeString(inDir.resolve(String.format("input%02d.txt", idx)), sb.toString(), StandardCharsets.UTF_8);
        Files.writeString(outDir.resolve(String.format("output%02d.txt", idx)), ans + "\n", StandardCharsets.UTF_8);
    }

    private static byte[] fromStrings(String[] rows) {
        int n = rows.length;
        int m = rows[0].length();
        byte[] g = new byte[n * m];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                g[r * m + c] = (byte) rows[r].charAt(c);
            }
        }
        return g;
    }

    private static byte[] fillGrid(int n, int m, byte ch) {
        byte[] g = new byte[n * m];
        for (int i = 0; i < g.length; i++) {
            g[i] = ch;
        }
        return g;
    }

    private static byte[] makeSnakeMaze(int n, int m) {
        byte[] g = fillGrid(n, m, (byte) '1');
        for (int r = 0; r < n; r++) {
            if (r % 2 == 0) {
                for (int c = 0; c < m; c++) {
                    g[r * m + c] = '0';
                }
            } else {
                int col = ((r / 2) % 2 == 0) ? (m - 1) : 0;
                g[r * m + col] = '0';
            }
        }
        // Ensure (n-1, m-1) is connected when n is even
        if (n % 2 == 0) {
            for (int c = 0; c < m; c++) {
                g[(n - 1) * m + c] = '0';
            }
        }
        return g;
    }

    private static byte[] makeVerticalSnakeMaze(int n, int m) {
        byte[] g = fillGrid(n, m, (byte) '1');
        for (int c = 0; c < m; c++) {
            if (c % 2 == 0) {
                for (int r = 0; r < n; r++) {
                    g[r * m + c] = '0';
                }
            } else {
                int row = ((c / 2) % 2 == 0) ? (n - 1) : 0;
                g[row * m + c] = '0';
            }
        }
        if (m % 2 == 0) {
            for (int r = 0; r < n; r++) {
                g[r * m + (m - 1)] = '0';
            }
        }
        return g;
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = resolveBaseDir();
        Path inDir = baseDir.resolve("Testcases").resolve("Input");
        Path outDir = baseDir.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(1802026L);

        // 00..02: Exact PDF sample cases
        writeCase(inDir, outDir, 0, 3, 3, fromStrings(new String[]{
            "000",
            "110",
            "000"
        }));
        writeCase(inDir, outDir, 1, 2, 2, fromStrings(new String[]{
            "01",
            "10"
        }));
        writeCase(inDir, outDir, 2, 1, 1, fromStrings(new String[]{
            "0"
        }));

        // 03..19: Edge and base cases
        writeCase(inDir, outDir, 3, 1, 1, fromStrings(new String[]{"1"}));
        writeCase(inDir, outDir, 4, 1, 5, fromStrings(new String[]{"00000"}));
        writeCase(inDir, outDir, 5, 1, 5, fromStrings(new String[]{"00100"}));
        writeCase(inDir, outDir, 6, 5, 1, fromStrings(new String[]{"0", "0", "0", "0", "0"}));
        writeCase(inDir, outDir, 7, 5, 1, fromStrings(new String[]{"0", "0", "0", "0", "1"}));
        writeCase(inDir, outDir, 8, 3, 3, fromStrings(new String[]{"100", "000", "000"}));
        writeCase(inDir, outDir, 9, 3, 3, fromStrings(new String[]{"000", "000", "001"}));
        writeCase(inDir, outDir, 10, 4, 4, fillGrid(4, 4, (byte) '0'));
        writeCase(inDir, outDir, 11, 4, 4, fillGrid(4, 4, (byte) '1'));
        writeCase(inDir, outDir, 12, 5, 5, fromStrings(new String[]{
            "01000",
            "01010",
            "01010",
            "00010",
            "11110"
        }));
        writeCase(inDir, outDir, 13, 6, 6, makeSnakeMaze(6, 6));
        writeCase(inDir, outDir, 14, 7, 7, makeSnakeMaze(7, 7));
        writeCase(inDir, outDir, 15, 7, 7, makeVerticalSnakeMaze(7, 7));
        writeCase(inDir, outDir, 16, 1, 1000, fillGrid(1, 1000, (byte) '0'));
        writeCase(inDir, outDir, 17, 1000, 1, fillGrid(1000, 1, (byte) '0'));

        byte[] blockedMidRow = fillGrid(1, 1000, (byte) '0');
        blockedMidRow[500] = '1';
        writeCase(inDir, outDir, 18, 1, 1000, blockedMidRow);

        writeCase(inDir, outDir, 19, 10, 10, fromStrings(new String[]{
            "0000100000",
            "1110101110",
            "0000001000",
            "0111111011",
            "0000000000",
            "1111101110",
            "0000001000",
            "0111111010",
            "0000000010",
            "1111111000"
        }));

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 20 + rng.nextInt(280);
            int m = 20 + rng.nextInt(280);
            int wallPercent = 15 + ((idx - 20) % 7) * 6; // 15%..51% obstacles
            byte[] g = new byte[n * m];
            for (int i = 0; i < g.length; i++) {
                g[i] = (byte) ((rng.nextInt(100) < wallPercent) ? '1' : '0');
            }
            if (idx % 10 != 0) {
                g[0] = '0';
                g[n * m - 1] = '0';
            }
            writeCase(inDir, outDir, idx, n, m, g);
        }

        // 70..99: Pathological worst-case and max-constraint stress cases (1000 x 1000)
        for (int idx = 70; idx <= 99; idx++) {
            int n = 1000;
            int m = 1000;
            byte[] g;
            if (idx == 70) {
                // 1000x1000 horizontal snake maze (longest path ~500,999 moves)
                g = makeSnakeMaze(n, m);
            } else if (idx == 71) {
                // 1000x1000 vertical snake maze
                g = makeVerticalSnakeMaze(n, m);
            } else if (idx == 72) {
                // Open 1000x1000 grid (shortest path = 1998, visits all 10^6 cells)
                g = fillGrid(n, m, (byte) '0');
            } else if (idx == 73) {
                // Almost open 1000x1000 grid, only target blocked -> full 10^6 BFS returning -1
                g = fillGrid(n, m, (byte) '0');
                g[n * m - 1] = '1';
            } else if (idx == 74) {
                // Open grid except wall isolating bottom-right corner -> explores almost 10^6 cells, returns -1
                g = fillGrid(n, m, (byte) '0');
                g[(n - 1) * m + (m - 2)] = '1';
                g[(n - 2) * m + (m - 1)] = '1';
            } else if (idx == 75) {
                // Snake maze with single block near end -> full snake traversal returning -1
                g = makeSnakeMaze(n, m);
                g[(n - 1) * m + (m - 2)] = '1';
                g[(n - 2) * m + (m - 1)] = '1';
            } else if (idx == 76) {
                // Concentric walls with single narrow gates forcing huge detours
                g = fillGrid(n, m, (byte) '0');
                for (int layer = 1; layer < 499; layer += 2) {
                    for (int c = layer; c < m - layer; c++) {
                        g[layer * m + c] = '1';
                        g[(n - 1 - layer) * m + c] = '1';
                    }
                    for (int r = layer; r < n - layer; r++) {
                        g[r * m + layer] = '1';
                        g[r * m + (m - 1 - layer)] = '1';
                    }
                    if ((layer / 2) % 2 == 0) {
                        g[layer * m + (m - 1 - layer - 1)] = '0';
                    } else {
                        g[(n - 1 - layer) * m + (layer + 1)] = '0';
                    }
                }
            } else {
                // Random sparse/medium-dense 1000x1000 mazes (15%..45% walls)
                int wallPercent = 15 + ((idx - 77) * 2) % 32;
                g = new byte[n * m];
                for (int i = 0; i < g.length; i++) {
                    g[i] = (byte) ((rng.nextInt(100) < wallPercent) ? '1' : '0');
                }
                g[0] = '0';
                g[n * m - 1] = '0';
            }
            writeCase(inDir, outDir, idx, n, m, g);
        }
    }
}
