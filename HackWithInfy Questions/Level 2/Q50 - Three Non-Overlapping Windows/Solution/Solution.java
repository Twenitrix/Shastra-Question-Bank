// Three Non-Overlapping Windows - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        long[] w = new long[n - k + 1];
        long[] a = new long[n];
        long sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextLong();
            sum += a[i];
            if (i >= k) sum -= a[i - k];
            if (i >= k - 1) w[i - k + 1] = sum;
        }

        int m = w.length;
        long[] leftBest = new long[m];
        long[] rightBest = new long[m];

        leftBest[0] = w[0];
        for (int i = 1; i < m; i++) {
            leftBest[i] = Math.max(leftBest[i - 1], w[i]);
        }

        rightBest[m - 1] = w[m - 1];
        for (int i = m - 2; i >= 0; i--) {
            rightBest[i] = Math.max(rightBest[i + 1], w[i]);
        }

        long ans = 0;
        for (int mid = k; mid <= m - 1 - k; mid++) {
            long cand = leftBest[mid - k] + w[mid] + rightBest[mid + k];
            if (cand > ans) ans = cand;
        }
        System.out.println(ans);
    }
}
