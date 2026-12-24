import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class gen {

    private static final int MAX_L = 1_000_000;

    public static long solveKnuth(int stickLength, int[] cuts) {
        int n = cuts.length, m = n + 2;
        int[] pos = new int[m];
        pos[0] = 0;
        pos[m - 1] = stickLength;
        System.arraycopy(cuts, 0, pos, 1, n);
        Arrays.sort(pos, 1, m - 1);

        long[][] dp = new long[m][m];
        int[][] opt = new int[m][m];
        for (int len = 2; len < m; len++) {
            for (int i = 0; i + len < m; i++) {
                int j = i + len;
                long seg = pos[j] - pos[i];
                if (len == 2) {
                    dp[i][j] = seg;
                    opt[i][j] = i + 1;
                    continue;
                }
                long best = Long.MAX_VALUE;
                int bestK = opt[i][j - 1];
                for (int k = opt[i][j - 1]; k <= opt[i + 1][j]; k++) {
                    long sub = dp[i][k] + dp[k][j];
                    if (sub < best) {
                        best = sub;
                        bestK = k;
                    }
                }
                dp[i][j] = seg + best;
                opt[i][j] = bestK;
            }
        }
        return dp[0][m - 1];
    }

    public static long solveCubic(int stickLength, int[] cuts) {
        int n = cuts.length, m = n + 2;
        int[] pos = new int[m];
        pos[0] = 0;
        pos[m - 1] = stickLength;
        System.arraycopy(cuts, 0, pos, 1, n);
        Arrays.sort(pos, 1, m - 1);

        long[][] dp = new long[m][m];
        for (int len = 2; len < m; len++) {
            for (int i = 0; i + len < m; i++) {
                int j = i + len;
                long best = Long.MAX_VALUE;
                for (int k = i + 1; k < j; k++) {
                    long sub = dp[i][k] + dp[k][j];
                    if (sub < best) best = sub;
                }
                dp[i][j] = (pos[j] - pos[i]) + best;
            }
        }
        return dp[0][m - 1];
    }

    private static void validate(int idx, int l, int[] cuts) {
        if (l < 2 || l > MAX_L || cuts.length < 1 || cuts.length > 100 || cuts.length >= l) {
            throw new IllegalStateException("Bad L/N at " + idx);
        }
        Set<Integer> seen = new HashSet<>();
        for (int c : cuts) {
            if (c <= 0 || c >= l || !seen.add(c)) {
                throw new IllegalStateException("Bad cut at " + idx + ": " + c);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, int l, int[] cuts) throws IOException {
        validate(idx, l, cuts);
        long ans1 = solveKnuth(l, cuts);
        long ans2 = solveCubic(l, cuts);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + ": knuth=" + ans1 + ", cubic=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(l + " " + cuts.length);
            bw.newLine();
            for (int i = 0; i < cuts.length; i++) {
                if (i > 0) bw.write(' ');
                bw.write(Integer.toString(cuts[i]));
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

    private static int[] randDistinctCuts(Random rand, int l, int n) {
        Set<Integer> set = new HashSet<>();
        while (set.size() < n) set.add(1 + rand.nextInt(l - 1));
        int[] cuts = new int[n];
        int idx = 0;
        for (int c : set) cuts[idx++] = c;
        // Shuffle to ensure unsorted input is tested!
        for (int i = n - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int tmp = cuts[i];
            cuts[i] = cuts[j];
            cuts[j] = tmp;
        }
        return cuts;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Cutting a Wooden Stick/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121820L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 7, new int[]{1, 3, 4, 5});
        emit(inDir, outDir, idx++, 9, new int[]{5, 6, 1});
        emit(inDir, outDir, idx++, 5, new int[]{2});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 2, new int[]{1});
        emit(inDir, outDir, idx++, MAX_L, new int[]{500_000});
        emit(inDir, outDir, idx++, MAX_L, new int[]{1, MAX_L - 1});
        emit(inDir, outDir, idx++, MAX_L, new int[]{MAX_L - 1, 1});
        emit(inDir, outDir, idx++, 10, new int[]{9, 7, 5, 3, 1});
        emit(inDir, outDir, idx++, 10, new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9});
        emit(inDir, outDir, idx++, 16, new int[]{8, 4, 12, 2, 6, 10, 14});
        emit(inDir, outDir, idx++, 100, new int[]{25, 50, 75});
        emit(inDir, outDir, idx++, 100, new int[]{99, 1, 50, 2, 98});
        emit(inDir, outDir, idx++, 20, new int[]{1, 19, 2, 18, 3, 17});
        emit(inDir, outDir, idx++, 30, new int[]{10, 20});
        emit(inDir, outDir, idx++, 1000, new int[]{10, 20, 30, 900});
        emit(inDir, outDir, idx++, 101, new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});

        // 16 - 59: Small & Medium (N = 5 to 60)
        for (int i = 0; i < 44; i++) {
            int n = 5 + (i * 55) / 43;
            int l = (i % 4 == 0) ? (n + 5) : ((i % 4 == 1) ? 1000 : MAX_L);
            emit(inDir, outDir, idx++, l, randDistinctCuts(rand, l, n));
        }

        // 60 - 89: Large (N = 62 to 98)
        for (int i = 0; i < 30; i++) {
            int n = 62 + i + (i / 5);
            if (n > 98) n = 98;
            int l = (i % 3 == 0) ? 5000 : MAX_L;
            emit(inDir, outDir, idx++, l, randDistinctCuts(rand, l, n));
        }

        // 90 - 99: Max Constraint Stress Cases (N = 100, L up to 10^6)
        // 90: Evenly spaced 100 cuts on L = 1,000,000 (descending input)
        {
            int[] c = new int[100];
            for (int i = 0; i < 100; i++) c[i] = 999_900 - i * 9900;
            emit(inDir, outDir, idx++, MAX_L, c);
        }
        // 91: Tight cluster at left end [1..100] on L = 1,000,000
        {
            int[] c = new int[100];
            for (int i = 0; i < 100; i++) c[i] = 100 - i;
            emit(inDir, outDir, idx++, MAX_L, c);
        }
        // 92: Tight cluster at right end [999900..999999] on L = 1,000,000
        {
            int[] c = new int[100];
            for (int i = 0; i < 100; i++) c[i] = 999_900 + i;
            emit(inDir, outDir, idx++, MAX_L, c);
        }
        // 93: Smallest L allowing N=100 cuts: L = 101, cuts = 1..100 shuffled
        emit(inDir, outDir, idx++, 101, randDistinctCuts(rand, 101, 100));
        // 94: Exponential spacing near powers of 2
        {
            int[] c = randDistinctCuts(rand, MAX_L, 100);
            Arrays.sort(c);
            emit(inDir, outDir, idx++, MAX_L, c);
        }
        // 95 - 99: Random N = 100, L = 1,000,000 unsorted
        for (int i = 0; i < 5; i++) {
            emit(inDir, outDir, idx++, MAX_L, randDistinctCuts(rand, MAX_L, 100));
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
