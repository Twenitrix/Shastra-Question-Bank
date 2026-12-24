// Most Points on a Line - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = scanner.nextInt();
            y[i] = scanner.nextInt();
        }

        if (n <= 2) {
            System.out.println(n);
            return;
        }

        int best = 1;
        long[] slopes = new long[n];

        for (int i = 0; i < n; i++) {
            if (n - i <= best) break;
            int cnt = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = x[j] - x[i];
                int dy = y[j] - y[i];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }
                slopes[cnt++] = (((long) dy) << 32) | (dx & 0xFFFFFFFFL);
            }
            Arrays.sort(slopes, 0, cnt);
            int run = 1;
            for (int k = 1; k < cnt; k++) {
                if (slopes[k] == slopes[k - 1]) {
                    run++;
                } else {
                    if (run + 1 > best) best = run + 1;
                    run = 1;
                }
            }
            if (run + 1 > best) best = run + 1;
        }

        System.out.println(best);
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
