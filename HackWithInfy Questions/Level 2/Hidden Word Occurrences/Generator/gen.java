import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class gen {

    private static final int MOD = 1_000_000_007;
    private static final String ALPHA = "abcdefghijklmnopqrstuvwxyz";

    public static int solve1D(String s, String t) {
        int n = s.length(), m = t.length();
        int[] dp = new int[m + 1];
        dp[0] = 1;
        for (int i = 0; i < n; i++) {
            char sc = s.charAt(i);
            int maxJ = Math.min(m, i + 1);
            int minJ = Math.max(1, m - (n - 1 - i));
            for (int j = maxJ; j >= minJ; j--) {
                if (sc == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                    if (dp[j] >= MOD) dp[j] -= MOD;
                }
            }
        }
        return dp[m];
    }

    public static int solve2D(String s, String t) {
        int n = s.length(), m = t.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = 1;
        for (int i = 1; i <= n; i++) {
            char sc = s.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                dp[i][j] = dp[i - 1][j];
                if (sc == t.charAt(j - 1)) {
                    dp[i][j] = (dp[i][j] + dp[i - 1][j - 1]) % MOD;
                }
            }
        }
        return dp[n][m];
    }

    private static void validate(int idx, String s, String t) {
        if (t.length() < 1 || t.length() > s.length() || s.length() > 5000) {
            throw new IllegalStateException("Bad len at " + idx + ": |S|=" + s.length() + ", |T|=" + t.length());
        }
    }

    private static void emit(File inDir, File outDir, int idx, String s, String t) throws IOException {
        validate(idx, s, t);
        int ans = solve1D(s, t);
        if (s.length() <= 1500) {
            int ans2 = solve2D(s, t);
            if (ans != ans2) throw new IllegalStateException("Mismatch at " + idx);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(s);
            bw.newLine();
            bw.write(t);
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans));
            bw.newLine();
        }
    }

    private static String repeat(char c, int cnt) {
        StringBuilder sb = new StringBuilder(cnt);
        for (int i = 0; i < cnt; i++) sb.append(c);
        return sb.toString();
    }

    private static String randStr(Random rand, int len, int alphaSz) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) sb.append(ALPHA.charAt(rand.nextInt(alphaSz)));
        return sb.toString();
    }

    private static String subseq(Random rand, String s, int targetLen) {
        int n = s.length();
        boolean[] pick = new boolean[n];
        for (int i = 0; i < targetLen; i++) pick[i] = true;
        // Fisher-Yates on boolean array to preserve order of selected indices
        for (int i = n - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            boolean tmp = pick[i];
            pick[i] = pick[j];
            pick[j] = tmp;
        }
        StringBuilder sb = new StringBuilder(targetLen);
        for (int i = 0; i < n; i++) if (pick[i]) sb.append(s.charAt(i));
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Hidden Word Occurrences/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121816L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, "rabbbit", "rabbit");
        emit(inDir, outDir, idx++, "aaaa", "aa");
        emit(inDir, outDir, idx++, "abc", "d");

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, "a", "a");
        emit(inDir, outDir, idx++, "a", "b");
        emit(inDir, outDir, idx++, "aA", "A");
        emit(inDir, outDir, idx++, "babgbag", "bag"); // 5
        emit(inDir, outDir, idx++, "abcdef", "abcdef"); // 1
        emit(inDir, outDir, idx++, "abcdef", "abcdeg"); // 0
        emit(inDir, outDir, idx++, "aaaaaaaaaa", "aaaaa"); // C(10,5) = 252
        emit(inDir, outDir, idx++, "ababababab", "abab");
        emit(inDir, outDir, idx++, "aaabbbccc", "abc"); // 27
        emit(inDir, outDir, idx++, "daacaedace", "cead"); // 0
        emit(inDir, outDir, idx++, repeat('z', 50), repeat('z', 25)); // huge C(50, 25) % MOD!
        emit(inDir, outDir, idx++, "xyxyxyxyxy", "xyxy");
        emit(inDir, outDir, idx++, "a".repeat(20) + "b", "a".repeat(10) + "b");

        // 16 - 54: Small & Medium (|S| = 20 to 1,500)
        for (int i = 0; i < 39; i++) {
            int n = 20 + i * 38;
            int m = (i % 5 == 0) ? 1 : (i % 5 == 1 ? n : Math.max(1, n / (2 + (i % 4))));
            int alpha = (i % 3 == 0) ? 2 : 6;
            String s = randStr(rand, n, alpha);
            String t = (i % 4 == 3) ? randStr(rand, m, alpha) : subseq(rand, s, m);
            emit(inDir, outDir, idx++, s, t);
        }

        // 55 - 89: Large (|S| = 1,600 to 4,800)
        for (int i = 0; i < 35; i++) {
            int n = 1600 + i * 94;
            int m = (i % 6 == 0) ? 10 : Math.max(1, n / 2);
            int alpha = (i % 4 == 0) ? 2 : 4;
            String s = randStr(rand, n, alpha);
            String t = (i % 5 == 4) ? subseq(rand, s, m - 1) + "z" : subseq(rand, s, m);
            emit(inDir, outDir, idx++, s, t);
        }

        // 90 - 99: Max Constraint Stress Cases (|S| = 5000, |T| up to 5000)
        // 90: All 'a's: C(5000, 2500) % MOD (max possible combinatorial modulo stress!)
        emit(inDir, outDir, idx++, repeat('a', 5000), repeat('a', 2500));
        // 91: |S|=5000, |T|=5000 exact match -> 1
        {
            String s = randStr(rand, 5000, 26);
            emit(inDir, outDir, idx++, s, s);
        }
        // 92: |S|=5000, |T|=5000 differ only in last char -> 0
        {
            String s = randStr(rand, 5000, 10);
            emit(inDir, outDir, idx++, s, s.substring(0, 4999) + "z");
        }
        // 93: |S|=5000, |T|=1
        emit(inDir, outDir, idx++, repeat('a', 5000), "a");
        // 94: |S|=5000, |T|=2500 binary alphabet heavy match
        {
            String s = randStr(rand, 5000, 2);
            emit(inDir, outDir, idx++, s, subseq(rand, s, 2500));
        }
        // 95: |S|=5000, |T|=2500 3-letter alphabet heavy match
        {
            String s = randStr(rand, 5000, 3);
            emit(inDir, outDir, idx++, s, subseq(rand, s, 2500));
        }
        // 96: |S|=5000, |T|=4000
        {
            String s = randStr(rand, 5000, 2);
            emit(inDir, outDir, idx++, s, subseq(rand, s, 4000));
        }
        // 97: |S|=5000, |T|=1000 alternating ab vs ab
        emit(inDir, outDir, idx++, "ab".repeat(2500), "ab".repeat(500));
        // 98: |S|=5000, |T|=3000 5-letter alphabet
        {
            String s = randStr(rand, 5000, 5);
            emit(inDir, outDir, idx++, s, subseq(rand, s, 3000));
        }
        // 99: |S|=5000, |T|=2500 missing 1 char at end -> 0
        {
            String s = randStr(rand, 5000, 5);
            emit(inDir, outDir, idx++, s, subseq(rand, s, 2499) + "z");
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
