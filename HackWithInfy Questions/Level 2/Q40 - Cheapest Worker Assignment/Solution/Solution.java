// Cheapest Worker Assignment - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        long[][] cost = new long[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = scanner.nextLong();
            }
        }

        int total = 1 << n;
        long[] dp = new long[total];
        long INF = Long.MAX_VALUE / 4;
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int mask = 0; mask < total - 1; mask++) {
            if (dp[mask] == INF) continue;
            int worker = Integer.bitCount(mask);
            for (int job = 0; job < n; job++) {
                if ((mask & (1 << job)) == 0) {
                    int next = mask | (1 << job);
                    long cand = dp[mask] + cost[worker][job];
                    if (cand < dp[next]) {
                        dp[next] = cand;
                    }
                }
            }
        }

        System.out.println(dp[total - 1]);
    }
}
