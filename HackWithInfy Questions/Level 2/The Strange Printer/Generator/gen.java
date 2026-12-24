import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class gen {

    private static final String ALPHA = "abcdefghijklmnopqrstuvwxyz";

    public static int solveCompressed(String s) {
        StringBuilder compressed = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) compressed.append(s.charAt(i));
        }
        int n = compressed.length();
        char[] u = compressed.toString().toCharArray();
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                int best = 1 + dp[i + 1][j];
                for (int k = i + 1; k <= j; k++) {
                    if (u[k] == u[i]) {
                        int cost = dp[i][k - 1] + (k + 1 <= j ? dp[k + 1][j] : 0);
                        if (cost < best) best = cost;
                    }
                }
                dp[i][j] = best;
            }
        }
        return dp[0][n - 1];
    }

    public static int solveUncompressedAlt(String s) {
        int n = s.length();
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    dp[i][j] = dp[i][j - 1];
                } else {
                    int best = Integer.MAX_VALUE;
                    for (int k = i; k < j; k++) {
                        best = Math.min(best, dp[i][k] + dp[k + 1][j]);
                    }
                    dp[i][j] = best;
                }
            }
        }
        return dp[0][n - 1];
    }

    private static void validate(int idx, String s) {
        if (s.length() < 1 || s.length() > 100) throw new IllegalStateException("Bad len at " + idx);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 'a' || c > 'z') throw new IllegalStateException("Bad char at " + idx);
        }
    }

    private static void emit(File inDir, File outDir, int idx, String s) throws IOException {
        validate(idx, s);
        int ans1 = solveCompressed(s);
        int ans2 = solveUncompressedAlt(s);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + " on '" + s + "': comp=" + ans1 + ", uncomp=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(s);
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans1));
            bw.newLine();
        }
    }

    private static String randStr(Random rand, int len, int alphaSz) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) sb.append(ALPHA.charAt(rand.nextInt(alphaSz)));
        return sb.toString();
    }

    private static String palindromeLayer(int maxLen) {
        StringBuilder sb = new StringBuilder(maxLen);
        int half = (maxLen + 1) / 2;
        for (int i = 0; i < half; i++) sb.append((char) ('a' + (i % 26)));
        for (int i = maxLen / 2 - 1; i >= 0; i--) sb.append((char) ('a' + (i % 26)));
        return sb.toString();
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/The Strange Printer/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121818L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, "aaabbb");
        emit(inDir, outDir, idx++, "aba");
        emit(inDir, outDir, idx++, "abcabc");

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, "a");
        emit(inDir, outDir, idx++, "zzzzzz");
        emit(inDir, outDir, idx++, "ab");
        emit(inDir, outDir, idx++, "abacaba");
        emit(inDir, outDir, idx++, "tbgtgb");
        emit(inDir, outDir, idx++, "abcde");
        emit(inDir, outDir, idx++, "abcba");
        emit(inDir, outDir, idx++, "aaabbbcccaaa");
        emit(inDir, outDir, idx++, "baacdddaaddaaaaccbddbcabdaabdbbcdcbbbacbddcabcaaa");
        emit(inDir, outDir, idx++, "ababababab");
        emit(inDir, outDir, idx++, "aabbccbbaa");
        emit(inDir, outDir, idx++, "abccbaabccba");
        emit(inDir, outDir, idx++, "dcbabcd");

        // 16 - 59: Small & Medium (|S| = 10 to 65)
        for (int i = 0; i < 44; i++) {
            int len = 10 + (i * 55) / 43;
            int alpha = (i % 5 == 0) ? 2 : ((i % 5 == 1) ? 3 : ((i % 5 == 2) ? 5 : 10));
            emit(inDir, outDir, idx++, randStr(rand, len, alpha));
        }

        // 60 - 89: Large (|S| = 66 to 98)
        for (int i = 0; i < 30; i++) {
            int len = 66 + i;
            int alpha = (i % 4 == 0) ? 2 : ((i % 4 == 1) ? 4 : ((i % 4 == 2) ? 8 : 26));
            emit(inDir, outDir, idx++, randStr(rand, len, alpha));
        }

        // 90 - 99: Max Constraint Stress Cases (|S| = 100)
        // 90: All same character 'a'*100 -> 1
        emit(inDir, outDir, idx++, "a".repeat(100));
        // 91: Nested palindrome (50 distinct/cyclic halves) -> 50 or 51
        emit(inDir, outDir, idx++, palindromeLayer(100));
        // 92: Alternating "ab"*50 -> 51
        emit(inDir, outDir, idx++, "ab".repeat(50));
        // 93: 26-char cycle repeated -> high turn count
        {
            StringBuilder sb = new StringBuilder(100);
            for (int i = 0; i < 100; i++) sb.append(ALPHA.charAt(i % 26));
            emit(inDir, outDir, idx++, sb.toString());
        }
        // 94: Clustered blocks of length 2..5
        {
            StringBuilder sb = new StringBuilder(100);
            while (sb.length() < 100) {
                char c = ALPHA.charAt(rand.nextInt(6));
                int run = 1 + rand.nextInt(5);
                for (int r = 0; r < run && sb.length() < 100; r++) sb.append(c);
            }
            emit(inDir, outDir, idx++, sb.toString());
        }
        // 95 - 99: |S| = 100 random across varied alphabet sizes (2, 3, 5, 10, 26)
        int[] alphas = {2, 3, 5, 10, 26};
        for (int a : alphas) {
            emit(inDir, outDir, idx++, randStr(rand, 100, a));
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
