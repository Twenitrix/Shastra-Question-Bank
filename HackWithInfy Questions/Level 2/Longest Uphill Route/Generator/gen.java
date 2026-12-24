import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class gen {

    private static final int MAX_ALT = 1_000_000_000;

    public static int solveKahn(int n, int m, int[] alt) {
        int total = n * m;
        byte[] indeg = new byte[total];
        int[] queue = new int[total];
        int tail = 0;

        for (int r = 0; r < n; r++) {
            int rowBase = r * m;
            for (int c = 0; c < m; c++) {
                int idx = rowBase + c;
                int v = alt[idx];
                byte deg = 0;
                if (r > 0 && alt[idx - m] < v) deg++;
                if (r + 1 < n && alt[idx + m] < v) deg++;
                if (c > 0 && alt[idx - 1] < v) deg++;
                if (c + 1 < m && alt[idx + 1] < v) deg++;
                indeg[idx] = deg;
                if (deg == 0) queue[tail++] = idx;
            }
        }

        int head = 0, layers = 0;
        while (head < tail) {
            int levelEnd = tail;
            layers++;
            while (head < levelEnd) {
                int u = queue[head++];
                int r = u / m, c = u - r * m, v = alt[u];
                if (r > 0 && alt[u - m] > v && --indeg[u - m] == 0) queue[tail++] = u - m;
                if (r + 1 < n && alt[u + m] > v && --indeg[u + m] == 0) queue[tail++] = u + m;
                if (c > 0 && alt[u - 1] > v && --indeg[u - 1] == 0) queue[tail++] = u - 1;
                if (c + 1 < m && alt[u + 1] > v && --indeg[u + 1] == 0) queue[tail++] = u + 1;
            }
        }
        return layers;
    }

    public static int solveDFS(int n, int m, int[] alt) {
        int[] memo = new int[n * m];
        int best = 0;
        for (int i = 0; i < n * m; i++) {
            best = Math.max(best, dfs(i, n, m, alt, memo));
        }
        return best;
    }

    private static int dfs(int u, int n, int m, int[] alt, int[] memo) {
        if (memo[u] != 0) return memo[u];
        int r = u / m, c = u - r * m, v = alt[u];
        int res = 1;
        if (r > 0 && alt[u - m] > v) res = Math.max(res, 1 + dfs(u - m, n, m, alt, memo));
        if (r + 1 < n && alt[u + m] > v) res = Math.max(res, 1 + dfs(u + m, n, m, alt, memo));
        if (c > 0 && alt[u - 1] > v) res = Math.max(res, 1 + dfs(u - 1, n, m, alt, memo));
        if (c + 1 < m && alt[u + 1] > v) res = Math.max(res, 1 + dfs(u + 1, n, m, alt, memo));
        return memo[u] = res;
    }

    private static void validate(int idx, int n, int m, int[] alt) {
        if (n < 1 || n > 1000 || m < 1 || m > 1000 || alt.length != n * m) {
            throw new IllegalStateException("Bad dims at " + idx);
        }
        for (int v : alt) {
            if (v < 0 || v > MAX_ALT) throw new IllegalStateException("Bad alt at " + idx + ": " + v);
        }
    }

    private static void emit(File inDir, File outDir, int idx, int n, int m, int[] alt) throws IOException {
        validate(idx, n, m, alt);
        int ans = solveKahn(n, m, alt);
        if (n * m <= 2000) {
            int ans2 = solveDFS(n, m, alt);
            if (ans != ans2) {
                throw new IllegalStateException("Mismatch at " + idx + ": kahn=" + ans + ", dfs=" + ans2);
            }
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(n + " " + m);
            bw.newLine();
            for (int r = 0; r < n; r++) {
                int base = r * m;
                for (int c = 0; c < m; c++) {
                    if (c > 0) bw.write(' ');
                    bw.write(Integer.toString(alt[base + c]));
                }
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans));
            bw.newLine();
        }
    }

    private static int[] randGrid(Random rand, int n, int m, int maxVal) {
        int[] a = new int[n * m];
        for (int i = 0; i < a.length; i++) a[i] = rand.nextInt(maxVal + 1);
        return a;
    }

    private static int[] snakeGrid(int n, int m) {
        int[] a = new int[n * m];
        int val = 0;
        for (int r = 0; r < n; r++) {
            if (r % 2 == 0) {
                for (int c = 0; c < m; c++) a[r * m + c] = val++;
            } else {
                for (int c = m - 1; c >= 0; c--) a[r * m + c] = val++;
            }
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Longest Uphill Route/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121812L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 3, 3, new int[]{9, 9, 4, 6, 6, 8, 2, 1, 1});
        emit(inDir, outDir, idx++, 1, 1, new int[]{5});
        emit(inDir, outDir, idx++, 2, 2, new int[]{3, 3, 3, 3});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 1, 1, new int[]{0});
        emit(inDir, outDir, idx++, 1, 1, new int[]{MAX_ALT});
        emit(inDir, outDir, idx++, 1, 6, new int[]{1, 2, 3, 4, 5, 6});
        emit(inDir, outDir, idx++, 6, 1, new int[]{6, 5, 4, 3, 2, 1});
        emit(inDir, outDir, idx++, 3, 3, new int[]{3, 4, 5, 3, 2, 6, 2, 2, 1});
        emit(inDir, outDir, idx++, 4, 4, snakeGrid(4, 4));
        emit(inDir, outDir, idx++, 4, 4, new int[]{0, MAX_ALT, 0, MAX_ALT, MAX_ALT, 0, MAX_ALT, 0, 0, MAX_ALT, 0, MAX_ALT, MAX_ALT, 0, MAX_ALT, 0});
        emit(inDir, outDir, idx++, 1, 10, new int[]{5, 5, 5, 6, 7, 7, 8, 9, 10, 9});
        emit(inDir, outDir, idx++, 10, 1, new int[]{10, 9, 8, 7, 6, 5, 4, 3, 2, 1});
        emit(inDir, outDir, idx++, 5, 5, randGrid(rand, 5, 5, 10));
        emit(inDir, outDir, idx++, 5, 5, randGrid(rand, 5, 5, MAX_ALT));
        emit(inDir, outDir, idx++, 3, 4, new int[]{1, 2, 3, 4, 8, 7, 6, 5, 9, 10, 11, 12});
        emit(inDir, outDir, idx++, 2, 2, new int[]{0, 1, 3, 2});

        // 16 - 54: Small & Medium (up to 60x60)
        for (int i = 0; i < 39; i++) {
            int n = (i % 7 == 0) ? 1 : (5 + i);
            int m = (i % 8 == 0) ? 1 : (5 + (38 - i));
            if (i >= 20) {
                n = 25 + rand.nextInt(36);
                m = 25 + rand.nextInt(36);
            }
            int maxV = (i % 3 == 0) ? 15 : ((i % 3 == 1) ? 1000 : MAX_ALT);
            int[] a = (i % 9 == 0) ? snakeGrid(n, m) : randGrid(rand, n, m, maxV);
            emit(inDir, outDir, idx++, n, m, a);
        }

        // 55 - 89: Large (100x100 up to 500x500)
        for (int i = 0; i < 35; i++) {
            int n, m;
            if (i % 5 == 0) {
                n = 1;
                m = 1000;
            } else if (i % 5 == 1) {
                n = 1000;
                m = 1;
            } else {
                n = 100 + i * 11;
                m = 100 + (34 - i) * 11;
            }
            int maxV = (i % 4 == 0) ? 50 : MAX_ALT;
            emit(inDir, outDir, idx++, n, m, randGrid(rand, n, m, maxV));
        }

        // 90 - 99: Max Constraint Stress Cases (N = 1000, M = 1000)
        // 90: 1000x1000 Snake path of length 1,000,000 (kills recursive DFS with StackOverflowError!)
        emit(inDir, outDir, idx++, 1000, 1000, snakeGrid(1000, 1000));
        // 91: 1000x1000 Strictly increasing rows + cols -> length 1999
        {
            int[] a = new int[1_000_000];
            for (int r = 0; r < 1000; r++)
                for (int c = 0; c < 1000; c++)
                    a[r * 1000 + c] = r + c;
            emit(inDir, outDir, idx++, 1000, 1000, a);
        }
        // 92: 1000x1000 All identical MAX_ALT -> 1
        {
            int[] a = new int[1_000_000];
            java.util.Arrays.fill(a, MAX_ALT);
            emit(inDir, outDir, idx++, 1000, 1000, a);
        }
        // 93: 1000x1000 Checkerboard 0 and MAX_ALT -> 2
        {
            int[] a = new int[1_000_000];
            for (int r = 0; r < 1000; r++)
                for (int c = 0; c < 1000; c++)
                    a[r * 1000 + c] = ((r + c) % 2 == 0) ? 0 : MAX_ALT;
            emit(inDir, outDir, idx++, 1000, 1000, a);
        }
        // 94: 1x1000 Strictly increasing -> 1000
        emit(inDir, outDir, idx++, 1, 1000, snakeGrid(1, 1000));
        // 95: 1000x1 Strictly increasing -> 1000
        emit(inDir, outDir, idx++, 1000, 1, snakeGrid(1000, 1));
        // 96 - 99: 1000x1000 Random varied densities
        emit(inDir, outDir, idx++, 1000, 1000, randGrid(rand, 1000, 1000, MAX_ALT));
        emit(inDir, outDir, idx++, 1000, 1000, randGrid(rand, 1000, 1000, 100));
        emit(inDir, outDir, idx++, 1000, 1000, randGrid(rand, 1000, 1000, 10));
        emit(inDir, outDir, idx++, 1000, 1000, randGrid(rand, 1000, 1000, MAX_ALT));

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
