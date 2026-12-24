// Egg Drop Experiment - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int k = scanner.nextInt();
        long n = scanner.nextLong();

        if (k == 1) {
            System.out.println(n);
            return;
        }

        long[] dp = new long[k + 1];
        long moves = 0;
        while (dp[k] < n) {
            moves++;
            for (int e = k; e >= 1; e--) {
                dp[e] = dp[e] + dp[e - 1] + 1;
                if (dp[e] > n) dp[e] = n;
            }
        }
        System.out.println(moves);
    }
}
