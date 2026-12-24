// Distinct Palindromic Subsequences - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNext()) return;
        String s = scanner.next();
        int n = s.length();

        int[] nextSame = new int[n];
        int[] prevSame = new int[n];
        int[] last = new int[256];
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            prevSame[i] = last[c];
            last[c] = i;
        }
        Arrays.fill(last, n);
        for (int i = n - 1; i >= 0; i--) {
            char c = s.charAt(i);
            nextSame[i] = last[c];
            last[c] = i;
        }

        long[][] dp = new long[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1]) % MOD;
                } else {
                    int l = nextSame[i];
                    int r = prevSame[j];
                    if (l > r) {
                        dp[i][j] = (2 * dp[i + 1][j - 1] + 2) % MOD;
                    } else if (l == r) {
                        dp[i][j] = (2 * dp[i + 1][j - 1] + 1) % MOD;
                    } else {
                        dp[i][j] = (2 * dp[i + 1][j - 1] - dp[l + 1][r - 1]) % MOD;
                    }
                }
                if (dp[i][j] < 0) dp[i][j] += MOD;
            }
        }

        System.out.println(dp[0][n - 1]);
    }
}
