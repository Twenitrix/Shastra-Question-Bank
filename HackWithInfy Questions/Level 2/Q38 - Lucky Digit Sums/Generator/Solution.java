// Lucky Digit Sums - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNext()) return;
        String s = scanner.next();
        int k = scanner.nextInt();

        long[] dpTight = new long[k];
        long[] dpLoose = new long[k];
        dpTight[0] = 1;

        for (int i = 0; i < s.length(); i++) {
            int limit = s.charAt(i) - '0';
            long[] nextTight = new long[k];
            long[] nextLoose = new long[k];

            for (int r = 0; r < k; r++) {
                if (dpLoose[r] > 0) {
                    long ways = dpLoose[r];
                    for (int d = 0; d <= 9; d++) {
                        nextLoose[(r + d) % k] += ways;
                    }
                }
                if (dpTight[r] > 0) {
                    long ways = dpTight[r];
                    for (int d = 0; d < limit; d++) {
                        nextLoose[(r + d) % k] += ways;
                    }
                    nextTight[(r + limit) % k] += ways;
                }
            }
            dpTight = nextTight;
            dpLoose = nextLoose;
        }

        // Subtract 1 to exclude ticket number 0 (whose digit sum is 0)
        System.out.println(dpTight[0] + dpLoose[0] - 1);
    }
}
