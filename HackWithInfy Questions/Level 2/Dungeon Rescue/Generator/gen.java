import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;

public class gen {

    public static int solveReverseDP(int[][] dungeon) {
        int n = dungeon.length, m = dungeon[0].length;
        int[] dp = new int[m];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[m - 1] = 1;
        for (int r = n - 1; r >= 0; r--) {
            for (int c = m - 1; c >= 0; c--) {
                int needNext = dp[c];
                if (c + 1 < m && dp[c + 1] < needNext) needNext = dp[c + 1];
                dp[c] = Math.max(1, needNext - dungeon[r][c]);
            }
        }
        return dp[0];
    }

    public static int solveBinarySearch(int[][] dungeon) {
        int n = dungeon.length, m = dungeon[0].length;
        int lo = 1, hi = (n + m) * 1000 + 5;
        int[] dp = new int[m];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canSurvive(dungeon, mid, dp)) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    private static boolean canSurvive(int[][] dungeon, int init, int[] dp) {
        int n = dungeon.length, m = dungeon[0].length;
        Arrays.fill(dp, Integer.MIN_VALUE);
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                int bestPrev;
                if (r == 0 && c == 0) {
                    bestPrev = init;
                } else {
                    bestPrev = Integer.MIN_VALUE;
                    if (r > 0 && dp[c] > bestPrev) bestPrev = dp[c];
                    if (c > 0 && dp[c - 1] > bestPrev) bestPrev = dp[c - 1];
                }
                if (bestPrev <= 0) {
                    dp[c] = Integer.MIN_VALUE;
                } else {
                    int hp = bestPrev + dungeon[r][c];
                    dp[c] = (hp > 0) ? hp : Integer.MIN_VALUE;
                }
            }
        }
        return dp[m - 1] > 0;
    }

    private static void validate(int idx, int[][] g) {
        if (g.length < 1 || g.length > 1000 || g[0].length < 1 || g[0].length > 1000) {
            throw new IllegalStateException("Bad dims at " + idx);
        }
        for (int[] row : g) {
            for (int v : row) {
                if (Math.abs(v) > 1000) throw new IllegalStateException("Bad cell at " + idx + ": " + v);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, int[][] g) throws IOException {
        validate(idx, g);
        int ans1 = solveReverseDP(g);
        if (g.length * g[0].length <= 50_000) {
            int ans2 = solveBinarySearch(g);
            if (ans1 != ans2) {
                throw new IllegalStateException("Mismatch at " + idx + ": dp=" + ans1 + ", bs=" + ans2);
            }
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(g.length + " " + g[0].length);
            bw.newLine();
            for (int[] row : g) {
                for (int j = 0; j < row.length; j++) {
                    if (j > 0) bw.write(' ');
                    bw.write(Integer.toString(row[j]));
                }
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans1));
            bw.newLine();
        }
    }

    private static int[][] randGrid(Random rand, int n, int m, int minV, int maxV) {
        int[][] g = new int[n][m];
        int span = maxV - minV + 1;
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                g[i][j] = minV + rand.nextInt(span);
        return g;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Dungeon Rescue/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121815L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new int[][]{{-2, -3, 3}, {-5, -10, 1}, {10, 30, -5}});
        emit(inDir, outDir, idx++, new int[][]{{5}});
        emit(inDir, outDir, idx++, new int[][]{{-1, -1, -1}});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, new int[][]{{0}});
        emit(inDir, outDir, idx++, new int[][]{{-1000}});
        emit(inDir, outDir, idx++, new int[][]{{1000}});
        emit(inDir, outDir, idx++, new int[][]{{1000, -1000}});
        emit(inDir, outDir, idx++, new int[][]{{-1000, 1000}});
        emit(inDir, outDir, idx++, new int[][]{{-5}, {-10}, {-15}});
        emit(inDir, outDir, idx++, new int[][]{{10, -2, -2, -2}});
        emit(inDir, outDir, idx++, new int[][]{{0, -5, 10}, {0, 0, -5}, {0, 0, 0}});
        emit(inDir, outDir, idx++, new int[][]{{1, -3, 3}, {0, -2, 0}, {-3, -3, -3}});
        emit(inDir, outDir, idx++, new int[][]{{-2, -3, 3, -5}, {-5, -10, 1, 10}, {10, 30, -5, -10}});
        emit(inDir, outDir, idx++, randGrid(rand, 4, 4, -100, 100));
        emit(inDir, outDir, idx++, randGrid(rand, 5, 5, -1000, 1000));
        emit(inDir, outDir, idx++, new int[][]{{-1000, 1000, -1000}, {1000, -1000, 1000}, {-1000, 1000, -1000}});

        // 16 - 54: Small & Medium (up to 100x100)
        for (int i = 0; i < 39; i++) {
            int n = (i % 7 == 0) ? 1 : (5 + i * 2);
            int m = (i % 8 == 0) ? 1 : (5 + (38 - i) * 2);
            if (i >= 20) {
                n = 40 + rand.nextInt(60);
                m = 40 + rand.nextInt(60);
            }
            int[][] g = (i % 4 == 0) ? randGrid(rand, n, m, -1000, 0)
                      : ((i % 4 == 1) ? randGrid(rand, n, m, 0, 1000)
                                      : randGrid(rand, n, m, -1000, 1000));
            emit(inDir, outDir, idx++, g);
        }

        // 55 - 89: Large (150x150 up to 500x500)
        for (int i = 0; i < 35; i++) {
            int n, m;
            if (i % 5 == 0) {
                n = 1;
                m = 1000;
            } else if (i % 5 == 1) {
                n = 1000;
                m = 1;
            } else {
                n = 150 + i * 10;
                m = 150 + (34 - i) * 10;
            }
            int[][] g = (i % 3 == 0) ? randGrid(rand, n, m, -1000, 1000) : randGrid(rand, n, m, -50, 45);
            emit(inDir, outDir, idx++, g);
        }

        // 90 - 99: Max Constraint Stress Cases (1000 x 1000)
        // 90: All -1000 -> 1999 * 1000 + 1 = 1999001
        emit(inDir, outDir, idx++, randGrid(rand, 1000, 1000, -1000, -1000));
        // 91: All +1000 -> 1
        emit(inDir, outDir, idx++, randGrid(rand, 1000, 1000, 1000, 1000));
        // 92: All 0 -> 1
        emit(inDir, outDir, idx++, new int[1000][1000]);
        // 93: Checkerboard +1000 / -1000
        {
            int[][] g = new int[1000][1000];
            for (int r = 0; r < 1000; r++)
                for (int c = 0; c < 1000; c++)
                    g[r][c] = ((r + c) % 2 == 0) ? -1000 : 1000;
            emit(inDir, outDir, idx++, g);
        }
        // 94: Safe corridor along anti-diagonal / border vs traps
        {
            int[][] g = randGrid(rand, 1000, 1000, -1000, -900);
            for (int r = 0; r < 1000; r++) g[r][0] = 0;
            for (int c = 0; c < 1000; c++) g[999][c] = -1;
            emit(inDir, outDir, idx++, g);
        }
        // 95 - 99: Random 1000 x 1000 mixed
        for (int i = 0; i < 5; i++) {
            emit(inDir, outDir, idx++, randGrid(rand, 1000, 1000, -1000, 1000));
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
