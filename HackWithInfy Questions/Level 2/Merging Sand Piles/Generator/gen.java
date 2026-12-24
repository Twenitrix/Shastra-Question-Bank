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

    private static final int MAX_VAL = 10_000;

    public static long solveKnuth(int[] stones) {
        int n = stones.length;
        if (n <= 1) return 0;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + stones[i];
        long[][] dp = new long[n][n];
        int[][] opt = new int[n][n];
        for (int i = 0; i < n; i++) opt[i][i] = i;

        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len <= n; l++) {
                int r = l + len - 1;
                long sum = prefix[r + 1] - prefix[l];
                if (len == 2) {
                    dp[l][r] = sum;
                    opt[l][r] = l;
                    continue;
                }
                long best = Long.MAX_VALUE;
                int bestK = l;
                int startK = opt[l][r - 1];
                int endK = Math.min(r - 1, opt[l + 1][r]);
                for (int k = startK; k <= endK; k++) {
                    long cost = dp[l][k] + dp[k + 1][r] + sum;
                    if (cost < best) {
                        best = cost;
                        bestK = k;
                    }
                }
                dp[l][r] = best;
                opt[l][r] = bestK;
            }
        }
        return dp[0][n - 1];
    }

    public static long solveCubic(int[] stones) {
        int n = stones.length;
        if (n <= 1) return 0;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + stones[i];
        long[][] dp = new long[n][n];
        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len <= n; l++) {
                int r = l + len - 1;
                long sum = prefix[r + 1] - prefix[l];
                long best = Long.MAX_VALUE;
                for (int k = l; k < r; k++) {
                    long cost = dp[l][k] + dp[k + 1][r] + sum;
                    if (cost < best) best = cost;
                }
                dp[l][r] = best;
            }
        }
        return dp[0][n - 1];
    }

    private static void validate(int idx, int[] stones) {
        if (stones.length < 1 || stones.length > 500) throw new IllegalStateException("Bad N at " + idx);
        for (int v : stones) {
            if (v < 1 || v > MAX_VAL) throw new IllegalStateException("Bad Ai at " + idx + ": " + v);
        }
    }

    private static void emit(File inDir, File outDir, int idx, int[] stones) throws IOException {
        validate(idx, stones);
        long ans1 = solveKnuth(stones);
        long ans2 = solveCubic(stones);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + ": knuth=" + ans1 + ", cubic=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(stones.length));
            bw.newLine();
            for (int i = 0; i < stones.length; i++) {
                if (i > 0) bw.write(' ');
                bw.write(Integer.toString(stones[i]));
            }
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Long.toString(ans1));
            bw.newLine();
        }
    }

    private static int[] randArray(Random rand, int n, int minV, int maxV) {
        int[] a = new int[n];
        int span = maxV - minV + 1;
        for (int i = 0; i < n; i++) a[i] = minV + rand.nextInt(span);
        return a;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Merging Sand Piles/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121814L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new int[]{4, 1, 1, 4});
        emit(inDir, outDir, idx++, new int[]{10});
        emit(inDir, outDir, idx++, new int[]{1, 2, 3});

        // 03 - 15: Edge & Anti-Greedy Cases
        emit(inDir, outDir, idx++, new int[]{1});
        emit(inDir, outDir, idx++, new int[]{MAX_VAL});
        emit(inDir, outDir, idx++, new int[]{1, 1});
        emit(inDir, outDir, idx++, new int[]{MAX_VAL, MAX_VAL});
        emit(inDir, outDir, idx++, new int[]{6, 4, 4, 6}); // anti-greedy
        emit(inDir, outDir, idx++, new int[]{5, 1, 2, 3, 4});
        emit(inDir, outDir, idx++, new int[]{10, 1, 1, 10, 1, 1, 10});
        emit(inDir, outDir, idx++, new int[]{100, 1, 100, 1, 100});
        emit(inDir, outDir, idx++, new int[]{3, 4, 2, 5, 1});
        emit(inDir, outDir, idx++, new int[]{1, 1, 1, 1, 1, 1, 1, 1});
        emit(inDir, outDir, idx++, new int[]{9999, 10000, 9998, 10000, 9997});
        emit(inDir, outDir, idx++, new int[]{1, 2, 4, 8, 16, 32, 64, 128});
        emit(inDir, outDir, idx++, new int[]{128, 64, 32, 16, 8, 4, 2, 1});

        // 16 - 59: Small & Medium (N = 10 to 250)
        for (int i = 0; i < 44; i++) {
            int n = 10 + i * 5;
            if (i % 4 == 0) emit(inDir, outDir, idx++, randArray(rand, n, 1, 20));
            else if (i % 4 == 1) emit(inDir, outDir, idx++, randArray(rand, n, 1, MAX_VAL));
            else if (i % 4 == 2) emit(inDir, outDir, idx++, randArray(rand, n, 9000, MAX_VAL));
            else {
                // Mountain pattern
                int[] a = new int[n];
                for (int j = 0; j < n; j++) a[j] = 1 + Math.min(j, n - 1 - j) * 10;
                emit(inDir, outDir, idx++, a);
            }
        }

        // 60 - 89: Large (N = 260 to 490)
        for (int i = 0; i < 30; i++) {
            int n = 260 + i * 8;
            int maxV = (i % 3 == 0) ? 50 : MAX_VAL;
            emit(inDir, outDir, idx++, randArray(rand, n, 1, maxV));
        }

        // 90 - 99: Max Constraint Stress Cases (N = 500)
        // 90: All MAX_VAL = 10,000
        {
            int[] a = new int[500];
            Arrays.fill(a, MAX_VAL);
            emit(inDir, outDir, idx++, a);
        }
        // 91: All 1s
        {
            int[] a = new int[500];
            Arrays.fill(a, 1);
            emit(inDir, outDir, idx++, a);
        }
        // 92: Strictly increasing
        {
            int[] a = new int[500];
            for (int i = 0; i < 500; i++) a[i] = (i + 1) * 20;
            emit(inDir, outDir, idx++, a);
        }
        // 93: Strictly decreasing
        {
            int[] a = new int[500];
            for (int i = 0; i < 500; i++) a[i] = (500 - i) * 20;
            emit(inDir, outDir, idx++, a);
        }
        // 94: Alternating 1 and 10000
        {
            int[] a = new int[500];
            for (int i = 0; i < 500; i++) a[i] = (i % 2 == 0) ? 1 : MAX_VAL;
            emit(inDir, outDir, idx++, a);
        }
        // 95 - 99: Random N = 500 full & clustered weights
        for (int i = 0; i < 5; i++) {
            emit(inDir, outDir, idx++, randArray(rand, 500, 1, MAX_VAL));
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
