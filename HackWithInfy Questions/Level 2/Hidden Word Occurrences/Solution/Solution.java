import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Solution {

    private static final int MOD = 1_000_000_007;

    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n < m) {
            return 0;
        }

        int[] dp = new int[m + 1];
        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            char sc = s.charAt(i);
            int maxJ = Math.min(m, i + 1);
            int minJ = Math.max(1, m - (n - 1 - i));
            for (int j = maxJ; j >= minJ; j--) {
                if (sc == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                    if (dp[j] >= MOD) {
                        dp[j] -= MOD;
                    }
                }
            }
        }

        return dp[m];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in), 1 << 14);
        String s = br.readLine();
        while (s != null && s.trim().isEmpty()) s = br.readLine();
        String t = br.readLine();
        while (t != null && t.trim().isEmpty()) t = br.readLine();
        if (s == null || t == null) return;

        System.out.println(new Solution().numDistinct(s.trim(), t.trim()));
    }
}
