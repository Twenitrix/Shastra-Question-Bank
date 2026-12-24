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

    public static boolean solve1D(String a, String b, String c) {
        if (a.length() + b.length() != c.length()) return false;
        if (a.length() < b.length()) return solve1D(b, a, c);
        int n = a.length(), m = b.length();
        boolean[] dp = new boolean[m + 1];
        dp[0] = true;
        for (int j = 1; j <= m; j++) dp[j] = dp[j - 1] && (b.charAt(j - 1) == c.charAt(j - 1));
        for (int i = 1; i <= n; i++) {
            char ac = a.charAt(i - 1);
            dp[0] = dp[0] && (ac == c.charAt(i - 1));
            for (int j = 1; j <= m; j++) {
                char cc = c.charAt(i + j - 1);
                dp[j] = (dp[j] && ac == cc) || (dp[j - 1] && b.charAt(j - 1) == cc);
            }
        }
        return dp[m];
    }

    public static boolean solve2D(String a, String b, String c) {
        int n = a.length(), m = b.length();
        if (n + m != c.length()) return false;
        boolean[][] dp = new boolean[n + 1][m + 1];
        dp[0][0] = true;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                if (i > 0 && dp[i - 1][j] && a.charAt(i - 1) == c.charAt(i + j - 1)) dp[i][j] = true;
                if (j > 0 && dp[i][j - 1] && b.charAt(j - 1) == c.charAt(i + j - 1)) dp[i][j] = true;
            }
        }
        return dp[n][m];
    }

    private static void validate(int idx, String a, String b, String c) {
        if (a.isEmpty() || a.length() > 1000 || b.isEmpty() || b.length() > 1000) {
            throw new IllegalStateException("Bad A/B len at " + idx);
        }
        if (c.isEmpty() || c.length() > 2000) {
            throw new IllegalStateException("Bad C len at " + idx);
        }
    }

    private static void emit(File inDir, File outDir, int idx, String a, String b, String c) throws IOException {
        validate(idx, a, b, c);
        boolean ans1 = solve1D(a, b, c);
        boolean ans2 = solve2D(a, b, c);
        if (ans1 != ans2) throw new IllegalStateException("Mismatch at " + idx);

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(a);
            bw.newLine();
            bw.write(b);
            bw.newLine();
            bw.write(c);
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))), StandardCharsets.UTF_8))) {
            bw.write(ans1 ? "YES" : "NO");
            bw.newLine();
        }
    }

    private static String randStr(Random rand, int len, int alphaSz) {
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) sb.append(ALPHA.charAt(rand.nextInt(alphaSz)));
        return sb.toString();
    }

    private static String interleave(Random rand, String a, String b) {
        int i = 0, j = 0, n = a.length(), m = b.length();
        StringBuilder sb = new StringBuilder(n + m);
        while (i < n || j < m) {
            if (i < n && (j == m || rand.nextBoolean())) sb.append(a.charAt(i++));
            else sb.append(b.charAt(j++));
        }
        return sb.toString();
    }

    private static String breakValid(Random rand, String c) {
        if (c.length() < 2) return c + "z";
        char[] arr = c.toCharArray();
        int p = rand.nextInt(arr.length - 1);
        // Flip a char to break count or order
        arr[p] = (arr[p] == 'z') ? 'a' : 'z';
        return new String(arr);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Merged Card Decks/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121817L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, "aabcc", "dbbca", "aadbbcbcac");
        emit(inDir, outDir, idx++, "aabcc", "dbbca", "aadbbbaccc");
        emit(inDir, outDir, idx++, "a", "b", "ab");

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, "a", "b", "ba"); // YES
        emit(inDir, outDir, idx++, "a", "a", "aa"); // YES
        emit(inDir, outDir, idx++, "a", "b", "a"); // length mismatch -> NO
        emit(inDir, outDir, idx++, "a", "b", "abc"); // length mismatch -> NO
        emit(inDir, outDir, idx++, "aa", "ab", "aaba"); // anti-greedy YES
        emit(inDir, outDir, idx++, "ab", "cd", "acdb"); // reversed B -> NO
        emit(inDir, outDir, idx++, "ab", "cd", "abcd"); // concat -> YES
        emit(inDir, outDir, idx++, "ab", "cd", "cdab"); // reverse concat -> YES
        emit(inDir, outDir, idx++, "aaaa", "aaaa", "aaaaaaaa"); // YES
        emit(inDir, outDir, idx++, "aaaa", "aaab", "aaaaaaab"); // YES
        emit(inDir, outDir, idx++, "aaaa", "aaab", "aaaabaaa"); // YES
        emit(inDir, outDir, idx++, "abab", "baba", "abbaabba"); // YES
        emit(inDir, outDir, idx++, "abab", "baba", "aaabbbba"); // count matches, order fails -> NO

        // 16 - 54: Small & Medium (|A|, |B| = 5 to 400)
        for (int i = 0; i < 39; i++) {
            int n = 5 + i * 10;
            int m = (i % 5 == 0) ? 1 : (5 + (38 - i) * 10);
            int alpha = (i % 3 == 0) ? 2 : 5;
            String a = randStr(rand, n, alpha);
            String b = randStr(rand, m, alpha);
            String c = interleave(rand, a, b);
            if (i % 3 == 1) {
                // Shuffle/perturb slightly while keeping lengths
                c = breakValid(rand, c);
            } else if (i % 6 == 5 && n + m > 2) {
                c = c.substring(0, n + m - 1); // wrong length
            }
            emit(inDir, outDir, idx++, a, b, c);
        }

        // 55 - 89: Large (|A|, |B| = 400 to 950)
        for (int i = 0; i < 35; i++) {
            int n = 400 + i * 15;
            int m = 400 + (34 - i) * 15;
            int alpha = (i % 4 == 0) ? 2 : 4;
            String a = randStr(rand, n, alpha);
            String b = randStr(rand, m, alpha);
            String c = interleave(rand, a, b);
            if (i % 2 == 1) {
                // Swap two distant different chars in C (preserves char multiset, breaks interleaving!)
                char[] arr = c.toCharArray();
                int p1 = arr.length / 4, p2 = (3 * arr.length) / 4;
                char tmp = arr[p1];
                arr[p1] = arr[p2];
                arr[p2] = tmp;
                c = new String(arr);
            }
            emit(inDir, outDir, idx++, a, b, c);
        }

        // 90 - 99: Max Constraint Stress Cases (|A| = 1000, |B| = 1000, |C| = 2000)
        // 90: All 'a's -> backtracking killer, DP YES
        emit(inDir, outDir, idx++, "a".repeat(1000), "a".repeat(1000), "a".repeat(2000));
        // 91: All 'a's + 1 'b' at end of B, 'b' placed 1 too early -> NO
        emit(inDir, outDir, idx++, "a".repeat(1000), "a".repeat(999) + "b", "a".repeat(1998) + "ba");
        // 92: |A|=1000, |B|=1000 binary random valid interleave -> YES
        {
            String a = randStr(rand, 1000, 2);
            String b = randStr(rand, 1000, 2);
            emit(inDir, outDir, idx++, a, b, interleave(rand, a, b));
        }
        // 93: |A|=1000, |B|=1000 binary swapped near middle -> likely NO
        {
            String a = randStr(rand, 1000, 2);
            String b = randStr(rand, 1000, 2);
            char[] c = interleave(rand, a, b).toCharArray();
            char tmp = c[500]; c[500] = c[1500]; c[1500] = tmp;
            emit(inDir, outDir, idx++, a, b, new String(c));
        }
        // 94: |A|=1, |B|=1000 -> YES
        {
            String b = randStr(rand, 1000, 10);
            emit(inDir, outDir, idx++, "z", b, b.substring(0, 500) + "z" + b.substring(500));
        }
        // 95: |A|=1000, |B|=1 -> YES
        {
            String a = randStr(rand, 1000, 10);
            emit(inDir, outDir, idx++, a, "z", a.substring(0, 500) + "z" + a.substring(500));
        }
        // 96: |A|=1000, |B|=1000 full 26-letter alphabet valid interleave
        {
            String a = randStr(rand, 1000, 26);
            String b = randStr(rand, 1000, 26);
            emit(inDir, outDir, idx++, a, b, interleave(rand, a, b));
        }
        // 97: Length mismatch at max boundary (|C| = 1999 != 2000)
        {
            String a = randStr(rand, 1000, 4);
            String b = randStr(rand, 1000, 4);
            emit(inDir, outDir, idx++, a, b, interleave(rand, a, b).substring(0, 1999));
        }
        // 98: Alternating "ab"*500 and "ba"*500 valid
        emit(inDir, outDir, idx++, "ab".repeat(500), "ba".repeat(500), "abba".repeat(500));
        // 99: Almost valid exponential backtracking trap failing at the very last character -> NO
        emit(inDir, outDir, idx++, "a".repeat(999) + "b", "a".repeat(999) + "c", "a".repeat(1998) + "dc");

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
