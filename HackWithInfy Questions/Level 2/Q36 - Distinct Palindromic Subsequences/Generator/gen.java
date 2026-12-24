// Distinct Palindromic Subsequences - Generator/gen.java
import java.io.*;
import java.util.*;

public class gen {
    static final long MOD = 1_000_000_007L;
    public static void main(String[] args) throws IOException {
        String baseDir = new File("../Testcases").exists() || new File("../Problem.md").exists() ? "../Testcases" : "Testcases";
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        inputDir.mkdirs();
        outputDir.mkdirs();

        List<String> cases = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        Random rand = new Random(202611);

        // 00-02 PDF samples
        add(cases, seen, "bccb");
        add(cases, seen, "abcd");
        add(cases, seen, "aaaa");

        // Edge cases
        add(cases, seen, "a");
        add(cases, seen, "aa");
        add(cases, seen, "aba");
        add(cases, seen, "abba");
        add(cases, seen, "abcba");
        add(cases, seen, "abacaba");
        add(cases, seen, "a".repeat(1000));

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(15);
            int alpha = 2 + rand.nextInt(5);
            add(cases, seen, randStr(n, alpha, rand));
        }
        while (cases.size() < 90) {
            int n = 50 + rand.nextInt(300);
            int alpha = 2 + rand.nextInt(25);
            add(cases, seen, randStr(n, alpha, rand));
        }
        // Max cases |S| = 1000
        while (cases.size() < 100) {
            int alpha = (cases.size() % 2 == 0) ? 4 : 26;
            add(cases, seen, randStr(1000, alpha, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.println(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveAlt(cases.get(i)));
            }
        }
        System.out.println("Q36 generated 100 unique cases!");
    }

    static String randStr(int n, int alpha, Random rand) {
        StringBuilder sb = new StringBuilder(n);
        for (int i = 0; i < n; i++) sb.append((char) ('a' + rand.nextInt(alpha)));
        return sb.toString();
    }

    static void add(List<String> cases, Set<String> seen, String s) {
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Character-indexed 4-letter/26-letter DP dp[i][j] = sum_{c} ends with c
    static long solveAlt(String s) {
        int n = s.length();
        // Also verify with brute force when n <= 12
        if (n <= 12) {
            Set<String> set = new HashSet<>();
            for (int mask = 1; mask < (1 << n); mask++) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < n; i++) if (((mask >> i) & 1) != 0) sb.append(s.charAt(i));
                String sub = sb.toString();
                if (sub.equals(new StringBuilder(sub).reverse().toString())) set.add(sub);
            }
            return set.size() % MOD;
        }
        long[][] dp = new long[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1]) % MOD;
                } else {
                    int l = i + 1, r = j - 1;
                    while (l <= r && s.charAt(l) != s.charAt(i)) l++;
                    while (l <= r && s.charAt(r) != s.charAt(j)) r--;
                    if (l > r) dp[i][j] = (2 * dp[i + 1][j - 1] + 2) % MOD;
                    else if (l == r) dp[i][j] = (2 * dp[i + 1][j - 1] + 1) % MOD;
                    else dp[i][j] = (2 * dp[i + 1][j - 1] - dp[l + 1][r - 1]) % MOD;
                }
                if (dp[i][j] < 0) dp[i][j] += MOD;
            }
        }
        return dp[0][n - 1];
    }
}
