import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static int solve(int n, int m, byte[] gridOrig) {
        int total = n * m;
        byte[] grid = new byte[total];
        System.arraycopy(gridOrig, 0, grid, 0, total);
        int[] queue = new int[total];
        int islands = 0;

        for (int start = 0; start < total; start++) {
            if (grid[start] != '1') {
                continue;
            }
            islands++;
            grid[start] = '0';
            int head = 0;
            int tail = 0;
            queue[tail++] = start;

            while (head < tail) {
                int cur = queue[head++];
                int r = cur / m;
                int c = cur - r * m;

                if (r > 0) {
                    int next = cur - m;
                    if (grid[next] == '1') {
                        grid[next] = '0';
                        queue[tail++] = next;
                    }
                }
                if (r + 1 < n) {
                    int next = cur + m;
                    if (grid[next] == '1') {
                        grid[next] = '0';
                        queue[tail++] = next;
                    }
                }
                if (c > 0) {
                    int next = cur - 1;
                    if (grid[next] == '1') {
                        grid[next] = '0';
                        queue[tail++] = next;
                    }
                }
                if (c + 1 < m) {
                    int next = cur + 1;
                    if (grid[next] == '1') {
                        grid[next] = '0';
                        queue[tail++] = next;
                    }
                }
            }
        }
        return islands;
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

    private static byte[] makeSnake(int n, int m) {
        byte[] g = fillGrid(n, m, (byte) '0');
        for (int r = 0; r < n; r++) {
            if (r % 2 == 0) {
                for (int c = 0; c < m; c++) {
                    g[r * m + c] = '1';
                }
            } else {
                int col = ((r / 2) % 2 == 0) ? (m - 1) : 0;
                g[r * m + col] = '1';
            }
        }
        return g;
    }

    private static byte[] makeSpiral(int n, int m) {
        byte[] g = fillGrid(n, m, (byte) '0');
        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = m - 1;
        int dir = 0;
        while (top <= bottom && left <= right) {
            if (dir == 0) {
                for (int c = left; c <= right; c++) {
                    g[top * m + c] = '1';
                }
                if (top + 1 <= bottom) {
                    g[(top + 1) * m + right] = '1';
                }
                top += 2;
            } else if (dir == 1) {
                for (int r = top - 1; r <= bottom; r++) {
                    if (r >= 0) {
                        g[r * m + right] = '1';
                    }
                }
                if (right - 1 >= left) {
                    g[bottom * m + right - 1] = '1';
                }
                right -= 2;
            } else if (dir == 2) {
                for (int c = right + 1; c >= left; c--) {
                    if (c < m) {
                        g[bottom * m + c] = '1';
                    }
                }
                if (bottom - 1 >= top) {
                    g[(bottom - 1) * m + left] = '1';
                }
                bottom -= 2;
            } else {
                for (int r = bottom + 1; r >= top; r--) {
                    if (r < n) {
                        g[r * m + left] = '1';
                    }
                }
                if (left + 1 <= right) {
                    g[top * m + left + 1] = '1';
                }
                left += 2;
            }
            dir = (dir + 1) & 3;
        }
        return g;
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = resolveBaseDir();
        Path inDir = baseDir.resolve("Testcases").resolve("Input");
        Path outDir = baseDir.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(1702026L);

        // 00..02: Exact PDF sample cases
        writeCase(inDir, outDir, 0, 4, 5, fromStrings(new String[]{
            "11000",
            "11000",
            "00100",
            "00011"
        }));
        writeCase(inDir, outDir, 1, 2, 2, fromStrings(new String[]{
            "00",
            "00"
        }));
        writeCase(inDir, outDir, 2, 1, 1, fromStrings(new String[]{
            "1"
        }));

        // 03..19: Edge and base cases
        writeCase(inDir, outDir, 3, 1, 1, fromStrings(new String[]{"0"}));
        writeCase(inDir, outDir, 4, 1, 5, fromStrings(new String[]{"10101"}));
        writeCase(inDir, outDir, 5, 5, 1, fromStrings(new String[]{"1", "0", "1", "1", "0"}));
        writeCase(inDir, outDir, 6, 3, 3, fromStrings(new String[]{"101", "010", "101"}));
        writeCase(inDir, outDir, 7, 3, 3, fromStrings(new String[]{"111", "101", "111"}));
        writeCase(inDir, outDir, 8, 4, 4, fillGrid(4, 4, (byte) '1'));
        writeCase(inDir, outDir, 9, 4, 4, fillGrid(4, 4, (byte) '0'));
        writeCase(inDir, outDir, 10, 5, 5, fromStrings(new String[]{
            "11111",
            "00001",
            "11101",
            "10001",
            "11111"
        }));
        writeCase(inDir, outDir, 11, 6, 6, makeSpiral(6, 6));
        writeCase(inDir, outDir, 12, 7, 7, makeSnake(7, 7));
        writeCase(inDir, outDir, 13, 1, 1000, fillGrid(1, 1000, (byte) '1'));
        writeCase(inDir, outDir, 14, 1000, 1, fillGrid(1000, 1, (byte) '1'));

        byte[] rowAlt = new byte[1000];
        for (int c = 0; c < 1000; c++) {
            rowAlt[c] = (byte) ((c % 2 == 0) ? '1' : '0');
        }
        writeCase(inDir, outDir, 15, 1, 1000, rowAlt);
        writeCase(inDir, outDir, 16, 1000, 1, rowAlt);

        writeCase(inDir, outDir, 17, 5, 5, fromStrings(new String[]{
            "01010",
            "10101",
            "01010",
            "10101",
            "01010"
        }));
        writeCase(inDir, outDir, 18, 5, 6, fromStrings(new String[]{
            "110110",
            "100010",
            "001000",
            "011101",
            "000001"
        }));
        writeCase(inDir, outDir, 19, 10, 10, makeSpiral(10, 10));

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 20 + rng.nextInt(280);
            int m = 20 + rng.nextInt(280);
            int densityPercent;
            int mode = idx % 5;
            if (mode == 0) {
                densityPercent = 20;
            } else if (mode == 1) {
                densityPercent = 50;
            } else if (mode == 2) {
                densityPercent = 70;
            } else if (mode == 3) {
                densityPercent = 90;
            } else {
                densityPercent = 35 + rng.nextInt(40);
            }
            byte[] g = new byte[n * m];
            for (int i = 0; i < g.length; i++) {
                g[i] = (byte) ((rng.nextInt(100) < densityPercent) ? '1' : '0');
            }
            writeCase(inDir, outDir, idx, n, m, g);
        }

        // 70..99: Pathological worst-case and max-constraint stress cases (1000 x 1000)
        for (int idx = 70; idx <= 99; idx++) {
            int n = 1000;
            int m = 1000;
            byte[] g;
            if (idx == 70) {
                // 1000x1000 snake island (~500,000 path length, breaks recursive DFS)
                g = makeSnake(n, m);
            } else if (idx == 71) {
                // 1000x1000 spiral island
                g = makeSpiral(n, m);
            } else if (idx == 72) {
                // All land (1 huge island, 10^6 cells)
                g = fillGrid(n, m, (byte) '1');
            } else if (idx == 73) {
                // All water (0 islands)
                g = fillGrid(n, m, (byte) '0');
            } else if (idx == 74) {
                // Checkerboard (500,000 isolated islands)
                g = new byte[n * m];
                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < m; c++) {
                        g[r * m + c] = (byte) (((r + c) % 2 == 0) ? '1' : '0');
                    }
                }
            } else if (idx == 75) {
                // Concentric nested square rings (500 separate ring islands)
                g = fillGrid(n, m, (byte) '0');
                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < m; c++) {
                        int d = Math.min(Math.min(r, n - 1 - r), Math.min(c, m - 1 - c));
                        if (d % 2 == 0) {
                            g[r * m + c] = '1';
                        }
                    }
                }
            } else if (idx == 76) {
                // Horizontal stripes (500 islands of width 1000)
                g = new byte[n * m];
                for (int r = 0; r < n; r++) {
                    byte ch = (byte) ((r % 2 == 0) ? '1' : '0');
                    for (int c = 0; c < m; c++) {
                        g[r * m + c] = ch;
                    }
                }
            } else if (idx == 77) {
                // Vertical stripes (500 islands of height 1000)
                g = new byte[n * m];
                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < m; c++) {
                        g[r * m + c] = (byte) ((c % 2 == 0) ? '1' : '0');
                    }
                }
            } else {
                // Max 1000x1000 random grids across percolation thresholds (40%..65%)
                int density = 30 + ((idx - 78) * 3) % 55;
                g = new byte[n * m];
                for (int i = 0; i < g.length; i++) {
                    g[i] = (byte) ((rng.nextInt(100) < density) ? '1' : '0');
                }
            }
            writeCase(inDir, outDir, idx, n, m, g);
        }
    }
}
