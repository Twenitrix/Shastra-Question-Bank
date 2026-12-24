import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {

    public boolean isInterleave(String a, String b, String c) {
        if (a.length() + b.length() != c.length()) {
            return false;
        }
        if (a.length() < b.length()) {
            return isInterleave(b, a, c);
        }

        int n = a.length();
        int m = b.length();
        boolean[] dp = new boolean[m + 1];
        dp[0] = true;
        for (int j = 1; j <= m; j++) {
            dp[j] = dp[j - 1] && (b.charAt(j - 1) == c.charAt(j - 1));
        }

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

    private static String nextNonEmptyLine(BufferedReader br) throws IOException {
        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) s = br.readLine();
        return s == null ? null : s.trim();
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in), 1 << 14);
        String a = nextNonEmptyLine(br);
        String b = nextNonEmptyLine(br);
        String c = nextNonEmptyLine(br);
        if (a == null || b == null || c == null) return;

        System.out.println(new Solution().isInterleave(a, b, c) ? "YES" : "NO");
    }
}
