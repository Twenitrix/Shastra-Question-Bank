// Last One Standing - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLong()) return;
        long n = scanner.nextLong();
        long k = scanner.nextLong();

        if (k == 1) {
            System.out.println(n);
            return;
        }

        long ans = 0; // 0-indexed survivor
        long i = 2;
        while (i <= n) {
            if (ans + k < i) {
                long steps = (i - ans - 2) / (k - 1);
                if (steps < 1) steps = 1;
                if (i + steps - 1 > n) steps = n - i + 1;
                ans += steps * k;
                i += steps;
            } else {
                ans = (ans + k) % i;
                i++;
            }
        }

        System.out.println(ans + 1);
    }
}
