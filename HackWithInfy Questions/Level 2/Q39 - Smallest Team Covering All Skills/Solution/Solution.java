// Smallest Team Covering All Skills - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int s = scanner.nextInt();
        int n = scanner.nextInt();

        Set<Integer> uniqueMasks = new HashSet<>();
        for (int i = 0; i < n; i++) {
            int m = scanner.nextInt();
            int mask = 0;
            for (int j = 0; j < m; j++) {
                int skill = scanner.nextInt();
                mask |= (1 << (skill - 1));
            }
            if (mask != 0) uniqueMasks.add(mask);
        }

        int full = (1 << s) - 1;
        int[] dp = new int[1 << s];
        int INF = 1_000_000;
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int cmask : uniqueMasks) {
            for (int mask = full; mask >= 0; mask--) {
                if (dp[mask] == INF) continue;
                int next = mask | cmask;
                if (dp[mask] + 1 < dp[next]) {
                    dp[next] = dp[mask] + 1;
                }
            }
        }

        System.out.println(dp[full] >= INF ? -1 : dp[full]);
    }
}
