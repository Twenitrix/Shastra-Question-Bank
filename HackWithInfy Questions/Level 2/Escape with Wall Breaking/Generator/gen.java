import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Random;

public class gen {

    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public static int solveBestRem(char[][] grid, int k) {
        int n = grid.length, m = grid[0].length;
        if (n == 1 && m == 1) return 0;
        if (k >= n + m - 3) return n + m - 2;

        int[][] bestRem = new int[n][m];
        for (int[] row : bestRem) Arrays.fill(row, -1);
        bestRem[0][0] = k;

        int[] queue = new int[n * m * (k + 2)];
        int head = 0, tail = 0;
        queue[tail++] = (k << 12);
        int steps = 0;
        while (head < tail) {
            int levelEnd = tail;
            steps++;
            while (head < levelEnd) {
                int s = queue[head++];
                int rem = s >> 12, r = (s >> 6) & 63, c = s & 63;
                for (int d = 0; d < 4; d++) {
                    int nr = r + DR[d], nc = c + DC[d];
                    if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                    if (nr == n - 1 && nc == m - 1) return steps;
                    int nRem = rem - (grid[nr][nc] == '1' ? 1 : 0);
                    if (nRem >= 0 && nRem > bestRem[nr][nc]) {
                        bestRem[nr][nc] = nRem;
                        queue[tail++] = (nRem << 12) | (nr << 6) | nc;
                    }
                }
            }
        }
        return -1;
    }

    public static int solve3DBFS(char[][] grid, int k) {
        int n = grid.length, m = grid[0].length;
        if (n == 1 && m == 1) return 0;
        int effK = Math.min(k, n + m);
        boolean[][][] vis = new boolean[n][m][effK + 1];
        Queue<int[]> q = new ArrayDeque<>();
        vis[0][0][effK] = true;
        q.offer(new int[]{0, 0, effK, 0});
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1], rem = cur[2], dist = cur[3];
            for (int d = 0; d < 4; d++) {
                int nr = r + DR[d], nc = c + DC[d];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                int nRem = rem - (grid[nr][nc] == '1' ? 1 : 0);
                if (nRem >= 0 && !vis[nr][nc][nRem]) {
                    if (nr == n - 1 && nc == m - 1) return dist + 1;
                    vis[nr][nc][nRem] = true;
                    q.offer(new int[]{nr, nc, nRem, dist + 1});
                }
            }
        }
        return -1;
    }

    private static void validate(int idx, char[][] g, int k) {
        int n = g.length, m = g[0].length;
        if (n < 1 || n > 40 || m < 1 || m > 40 || k < 0 || k > n * m) {
            throw new IllegalStateException("Bad N/M/K at " + idx);
        }
        if (g[0][0] != '0' || g[n - 1][m - 1] != '0') {
            throw new IllegalStateException("Start/end not '0' at " + idx);
        }
        for (char[] row : g) {
            if (row.length != m) throw new IllegalStateException("Row len mismatch at " + idx);
            for (char ch : row) if (ch != '0' && ch != '1') throw new IllegalStateException("Bad cell at " + idx);
        }
    }

    private static void emit(File inDir, File outDir, int idx, char[][] g, int k) throws IOException {
        validate(idx, g, k);
        int ans1 = solveBestRem(g, k);
        int ans2 = solve3DBFS(g, k);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + ": bestRem=" + ans1 + ", bfs3d=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(g.length + " " + g[0].length + " " + k);
            bw.newLine();
            for (char[] row : g) {
                bw.write(row);
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans1));
            bw.newLine();
        }
    }

    private static char[][] fromStrings(String[] rows) {
        char[][] g = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) g[i] = rows[i].toCharArray();
        return g;
    }

    private static char[][] randMaze(Random rand, int n, int m, double wallProb) {
        char[][] g = new char[n][m];
        for (int r = 0; r < n; r++)
            for (int c = 0; c < m; c++)
                g[r][c] = (rand.nextDouble() < wallProb) ? '1' : '0';
        g[0][0] = '0';
        g[n - 1][m - 1] = '0';
        return g;
    }

    private static char[][] spiralZigZag(int n, int m) {
        // Vertical wall barriers forcing long zig-zag detours unless K walls are broken
        char[][] g = new char[n][m];
        for (int r = 0; r < n; r++) Arrays.fill(g[r], '0');
        for (int c = 1; c < m; c += 2) {
            for (int r = 0; r < n; r++) g[r][c] = '1';
            if ((c / 2) % 2 == 0) g[n - 1][c] = '0';
            else g[0][c] = '0';
        }
        g[0][0] = '0';
        g[n - 1][m - 1] = '0';
        return g;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Escape with Wall Breaking/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121821L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, fromStrings(new String[]{"000", "110", "000", "011", "000"}), 1);
        emit(inDir, outDir, idx++, fromStrings(new String[]{"010", "010", "010"}), 0);
        emit(inDir, outDir, idx++, fromStrings(new String[]{"0"}), 0);

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, fromStrings(new String[]{"0"}), 1);
        emit(inDir, outDir, idx++, fromStrings(new String[]{"00"}), 0);
        emit(inDir, outDir, idx++, fromStrings(new String[]{"0", "0"}), 0);
        emit(inDir, outDir, idx++, fromStrings(new String[]{"010", "010", "010"}), 1); // 4
        emit(inDir, outDir, idx++, fromStrings(new String[]{"0000", "1110", "0000", "0111", "0000"}), 1);
        emit(inDir, outDir, idx++, fromStrings(new String[]{"0000", "1110", "0000", "0111", "0000"}), 0); // 11
        emit(inDir, outDir, idx++, fromStrings(new String[]{"01110"}), 3); // 4
        emit(inDir, outDir, idx++, fromStrings(new String[]{"01110"}), 2); // -1
        emit(inDir, outDir, idx++, fromStrings(new String[]{"010", "111", "010"}), 1); // -1
        emit(inDir, outDir, idx++, fromStrings(new String[]{"010", "111", "010"}), 2); // 4
        emit(inDir, outDir, idx++, spiralZigZag(5, 7), 0); // long zig-zag
        emit(inDir, outDir, idx++, spiralZigZag(5, 7), 2); // shortcut by breaking 2 walls
        emit(inDir, outDir, idx++, randMaze(rand, 6, 6, 0.0), 0); // all free -> 10

        // 16 - 59: Small & Medium (up to 25x25)
        for (int i = 0; i < 44; i++) {
            int n = (i % 7 == 0) ? 1 : (3 + (i * 22) / 43);
            int m = (i % 8 == 0) ? 1 : (3 + ((43 - i) * 22) / 43);
            if (i >= 20) {
                n = 15 + rand.nextInt(11);
                m = 15 + rand.nextInt(11);
            }
            double prob = (i % 4 == 0) ? 0.65 : ((i % 4 == 1) ? 0.45 : 0.30);
            char[][] g = randMaze(rand, n, m, prob);
            int k = (i % 5 == 0) ? 0 : ((i % 5 == 1) ? n * m : rand.nextInt(n + m));
            emit(inDir, outDir, idx++, g, Math.min(k, n * m));
        }

        // 60 - 89: Large (26x26 up to 39x39)
        for (int i = 0; i < 30; i++) {
            int n = 26 + (i / 2);
            int m = 26 + ((29 - i) / 2);
            double prob = (i % 3 == 0) ? 0.60 : 0.40;
            char[][] g = (i % 7 == 0) ? spiralZigZag(n, m) : randMaze(rand, n, m, prob);
            int k = (i % 4 == 0) ? 0 : (1 + rand.nextInt(n + m));
            emit(inDir, outDir, idx++, g, Math.min(k, n * m));
        }

        // 90 - 99: Max Constraint Stress Cases (N = 40, M = 40)
        // 90: 40x40 Spiral zig-zag with K = 0 (max path length ~800!)
        emit(inDir, outDir, idx++, spiralZigZag(40, 40), 0);
        // 91: 40x40 Spiral zig-zag with K = 5
        emit(inDir, outDir, idx++, spiralZigZag(40, 40), 5);
        // 92: 40x40 Spiral zig-zag with K = 20
        emit(inDir, outDir, idx++, spiralZigZag(40, 40), 20);
        // 93: 40x40 All walls except (0,0) & (39,39), K = 77 -> 78
        {
            char[][] g = randMaze(rand, 40, 40, 1.0);
            emit(inDir, outDir, idx++, g, 77);
        }
        // 94: 40x40 All walls except (0,0) & (39,39), K = 76 -> -1
        {
            char[][] g = randMaze(rand, 40, 40, 1.0);
            emit(inDir, outDir, idx++, g, 76);
        }
        // 95: 40x40 Max K = 1600 -> shortcut 78
        emit(inDir, outDir, idx++, randMaze(rand, 40, 40, 0.70), 1600);
        // 96 - 99: 40x40 Dense random mazes with tight K
        int[] stressK = {1, 8, 18, 35};
        for (int k : stressK) {
            emit(inDir, outDir, idx++, randMaze(rand, 40, 40, 0.45), k);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
