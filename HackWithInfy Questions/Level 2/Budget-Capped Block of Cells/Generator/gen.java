import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.TreeSet;

public class gen {

    public static long solveOptimal(int[][] grid, long k) {
        int n = grid.length;
        int m = grid[0].length;
        boolean transpose = n > m;
        int rows = transpose ? m : n;
        int cols = transpose ? n : m;
        long best = Long.MIN_VALUE;

        for (int r1 = 0; r1 < rows; r1++) {
            long[] sum = new long[cols];
            for (int r2 = r1; r2 < rows; r2++) {
                long kadaneCur = 0, kadaneMax = Long.MIN_VALUE;
                for (int c = 0; c < cols; c++) {
                    sum[c] += transpose ? grid[c][r2] : grid[r2][c];
                    kadaneCur = Math.max(sum[c], kadaneCur + sum[c]);
                    kadaneMax = Math.max(kadaneMax, kadaneCur);
                }
                if (kadaneMax <= k) {
                    best = Math.max(best, kadaneMax);
                    if (best == k) return k;
                    continue;
                }
                TreeSet<Long> prefixes = new TreeSet<>();
                prefixes.add(0L);
                long prefix = 0;
                for (int c = 0; c < cols; c++) {
                    prefix += sum[c];
                    Long ceiling = prefixes.ceiling(prefix - k);
                    if (ceiling != null) {
                        best = Math.max(best, prefix - ceiling);
                        if (best == k) return k;
                    }
                    prefixes.add(prefix);
                }
            }
        }
        return best;
    }

    public static long solveBruteForce(int[][] grid, long k) {
        int n = grid.length, m = grid[0].length;
        long[][] pref = new long[n + 1][m + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                pref[i + 1][j + 1] = grid[i][j] + pref[i][j + 1] + pref[i + 1][j] - pref[i][j];
            }
        }
        long best = Long.MIN_VALUE;
        for (int r1 = 0; r1 < n; r1++) {
            for (int r2 = r1; r2 < n; r2++) {
                for (int c1 = 0; c1 < m; c1++) {
                    for (int c2 = c1; c2 < m; c2++) {
                        long s = pref[r2 + 1][c2 + 1] - pref[r1][c2 + 1] - pref[r2 + 1][c1] + pref[r1][c1];
                        if (s <= k && s > best) best = s;
                    }
                }
            }
        }
        return best;
    }

    private static void validate(int idx, int[][] grid, long k) {
        int n = grid.length, m = grid[0].length;
        if (n < 1 || n > 100 || m < 1 || m > 100) throw new IllegalStateException("Bad dims at " + idx);
        if (Math.abs(k) > 1_000_000_000L) throw new IllegalStateException("Bad K at " + idx);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (Math.abs(grid[i][j]) > 10_000) throw new IllegalStateException("Bad cell at " + idx);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, int[][] grid, long k) throws IOException {
        validate(idx, grid, k);
        long ans = solveOptimal(grid, k);
        if (ans == Long.MIN_VALUE) {
            throw new IllegalStateException("No valid rectangle <= K at case " + idx);
        }
        if (grid.length <= 35 && grid[0].length <= 35) {
            long bf = solveBruteForce(grid, k);
            if (ans != bf) {
                throw new IllegalStateException("Mismatch at " + idx + ": opt=" + ans + ", bf=" + bf);
            }
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(grid.length + " " + grid[0].length + " " + k);
            bw.newLine();
            for (int[] row : grid) {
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
            bw.write(Long.toString(ans));
            bw.newLine();
        }
    }

    private static int[][] randGrid(Random rand, int n, int m, int minV, int maxV) {
        int[][] g = new int[n][m];
        int span = maxV - minV + 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                g[i][j] = minV + rand.nextInt(span);
            }
        }
        return g;
    }

    private static long minCell(int[][] g) {
        long mn = Long.MAX_VALUE;
        for (int[] r : g) for (int v : r) mn = Math.min(mn, v);
        return mn;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Budget-Capped Block of Cells/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121806L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new int[][]{{1, 0, 1}, {-2, 3, 2}}, 2);
        emit(inDir, outDir, idx++, new int[][]{{-5, 2}, {3, -4}}, -1);
        emit(inDir, outDir, idx++, new int[][]{{0}}, 0);

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, new int[][]{{-10000}}, -10000);
        emit(inDir, outDir, idx++, new int[][]{{10000}}, 1000000000L);
        emit(inDir, outDir, idx++, new int[][]{{-5, -3, -8}, {-2, -9, -1}}, -3);
        emit(inDir, outDir, idx++, new int[][]{{2, 2, -1}}, 0);
        emit(inDir, outDir, idx++, new int[][]{{2}, {2}, {-1}}, 0);
        emit(inDir, outDir, idx++, new int[][]{{5, -4, -3, 4}, {-3, -4, 4, 5}, {5, 1, 5, -4}}, 8);
        emit(inDir, outDir, idx++, new int[][]{{5, -4, -3, 4}, {-3, -4, 4, 5}, {5, 1, 5, -4}}, 10);
        emit(inDir, outDir, idx++, new int[][]{{10000, 10000}, {10000, -10000}}, 10000);
        emit(inDir, outDir, idx++, new int[][]{{-10000, -10000}, {-10000, -10000}}, -40000);
        emit(inDir, outDir, idx++, new int[][]{{1, -2, 3}, {-4, 5, -6}, {7, -8, 9}}, -5);
        emit(inDir, outDir, idx++, new int[][]{{0, 0, 0}, {0, 0, 0}}, 0);
        emit(inDir, outDir, idx++, new int[][]{{1, 2, 3, 4, 5}}, 7);
        emit(inDir, outDir, idx++, new int[][]{{1}, {2}, {3}, {4}, {5}}, 7);

        // 16 - 59: Small & Medium grids (2x5 up to 50x50)
        for (int i = 0; i < 44; i++) {
            int n = (i % 6 == 0) ? 1 : 2 + rand.nextInt(33);
            int m = (i % 7 == 0) ? 1 : 2 + rand.nextInt(33);
            if (i >= 24) {
                n = 20 + rand.nextInt(30);
                m = 20 + rand.nextInt(30);
            }
            int[][] g = (i % 4 == 0)
                    ? randGrid(rand, n, m, -10000, -1)
                    : ((i % 4 == 1) ? randGrid(rand, n, m, -10000, 10000)
                                    : randGrid(rand, n, m, -500, 500));
            long mn = minCell(g);
            long k;
            if (i % 5 == 0) k = mn;
            else if (i % 5 == 1) k = mn + rand.nextInt(1000);
            else if (i % 5 == 2) k = 1_000_000_000L;
            else k = mn + Math.abs(rand.nextInt(20000));
            emit(inDir, outDir, idx++, g, Math.min(k, 1_000_000_000L));
        }

        // 60 - 89: Large grids (60x60 up to 95x95, rectangular N>>M and M>>N)
        for (int i = 0; i < 30; i++) {
            int n, m;
            if (i % 3 == 0) {
                n = 100;
                m = 5 + rand.nextInt(20);
            } else if (i % 3 == 1) {
                n = 5 + rand.nextInt(20);
                m = 100;
            } else {
                n = 60 + rand.nextInt(36);
                m = 60 + rand.nextInt(36);
            }
            int[][] g = randGrid(rand, n, m, -10000, 10000);
            long mn = minCell(g);
            long k = (i % 4 == 0) ? mn : ((i % 4 == 1) ? 0 : ((i % 4 == 2) ? 50000 : -50000));
            if (k < mn) k = mn;
            emit(inDir, outDir, idx++, g, k);
        }

        // 90 - 99: Max Constraint Stress Cases (N = 100, M = 100)
        // 90: 100x100 all +10000, K = 10^9 -> 10^8
        emit(inDir, outDir, idx++, randGrid(rand, 100, 100, 10000, 10000), 1_000_000_000L);
        // 91: 100x100 all -10000, K = -10^9 -> -10000 (1x1 cell)
        emit(inDir, outDir, idx++, randGrid(rand, 100, 100, -10000, -10000), -10000L);
        // 92: 100x100 all -10000, K = -10^8 -> -10^8 (entire matrix!)
        emit(inDir, outDir, idx++, randGrid(rand, 100, 100, -10000, -10000), -100_000_000L);
        // 93: 100x100 checkerboard +10000 / -10000, K = 10000
        {
            int[][] g = new int[100][100];
            for (int i = 0; i < 100; i++)
                for (int j = 0; j < 100; j++)
                    g[i][j] = ((i + j) % 2 == 0) ? 10000 : -9999;
            emit(inDir, outDir, idx++, g, 15000L);
        }
        // 94: 1x100 random mixed, tight K
        {
            int[][] g = randGrid(rand, 1, 100, -10000, 10000);
            emit(inDir, outDir, idx++, g, Math.max(minCell(g), 123L));
        }
        // 95: 100x1 random mixed, tight K (tests transpose!)
        {
            int[][] g = randGrid(rand, 100, 1, -10000, 10000);
            emit(inDir, outDir, idx++, g, Math.max(minCell(g), 123L));
        }
        // 96 - 99: 100x100 dense random mixed triggering heavy TreeSet lookups
        for (int i = 0; i < 4; i++) {
            int[][] g = randGrid(rand, 100, 100, -10000, 10000);
            long[] ks = {0L, -12345L, 54321L, minCell(g) + 500L};
            long k = Math.max(minCell(g), ks[i]);
            emit(inDir, outDir, idx++, g, k);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
