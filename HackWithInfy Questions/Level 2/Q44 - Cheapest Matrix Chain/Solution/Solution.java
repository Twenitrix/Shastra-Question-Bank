// Cheapest Matrix Chain - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        long[] d = new long[n + 1];
        for (int i = 0; i <= n; i++) d[i] = scanner.nextLong();

        long[][] dp = new long[n][n];
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                long best = Long.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    long cost = dp[i][k] + dp[k + 1][j] + d[i] * d[k + 1] * d[j + 1];
                    if (cost < best) best = cost;
                }
                dp[i][j] = best;
            }
        }
        System.out.println(dp[0][n - 1]);
    }
}
