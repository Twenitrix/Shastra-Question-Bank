// Count Fully Usable Rectangles - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[] h = new int[m];
        int[] stack = new int[m];
        long[] dp = new long[m];
        long ans = 0;

        for (int i = 0; i < n; i++) {
            String row = scanner.next();
            int top = -1;
            for (int j = 0; j < m; j++) {
                h[j] = (row.charAt(j) == '1') ? h[j] + 1 : 0;
                while (top >= 0 && h[stack[top]] >= h[j]) {
                    top--;
                }
                if (top >= 0) {
                    int prev = stack[top];
                    dp[j] = dp[prev] + (long) h[j] * (j - prev);
                } else {
                    dp[j] = (long) h[j] * (j + 1);
                }
                stack[++top] = j;
                ans += dp[j];
            }
        }
        System.out.println(ans);
    }
}
