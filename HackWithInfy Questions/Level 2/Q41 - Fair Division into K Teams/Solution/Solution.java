// Fair Division into K Teams - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] a = new int[n];
        int total = 0, maxVal = 0;
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
            total += a[i];
            if (a[i] > maxVal) maxVal = a[i];
        }

        if (total % k != 0) {
            System.out.println("NO");
            return;
        }
        int target = total / k;
        if (maxVal > target) {
            System.out.println("NO");
            return;
        }

        int full = 1 << n;
        int[] dp = new int[full];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] == -1) continue;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && dp[mask] + a[i] <= target) {
                    int next = mask | (1 << i);
                    dp[next] = (dp[mask] + a[i]) % target;
                }
            }
        }

        System.out.println(dp[full - 1] == 0 ? "YES" : "NO");
    }
}
