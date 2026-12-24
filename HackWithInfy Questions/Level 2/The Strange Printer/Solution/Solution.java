import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {

    public int strangePrinter(String s) {
        StringBuilder compressed = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                compressed.append(s.charAt(i));
            }
        }

        int n = compressed.length();
        char[] u = compressed.toString().toCharArray();
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                int best = 1 + dp[i + 1][j];
                for (int k = i + 1; k <= j; k++) {
                    if (u[k] == u[i]) {
                        int cost = dp[i][k - 1] + (k + 1 <= j ? dp[k + 1][j] : 0);
                        if (cost < best) {
                            best = cost;
                        }
                    }
                }
                dp[i][j] = best;
            }
        }

        return dp[0][n - 1];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) s = br.readLine();
        if (s == null) return;
        System.out.println(new Solution().strangePrinter(s.trim()));
    }
}
