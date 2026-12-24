// Best XOR Pair - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        int maxNodes = n * 31 + 5;
        int[] c0 = new int[maxNodes];
        int[] c1 = new int[maxNodes];
        int nodes = 1;
        int best = 0;

        for (int i = 0; i < n; i++) {
            int x = scanner.nextInt();
            if (i > 0) {
                int cur = 0, xorVal = 0;
                for (int b = 29; b >= 0; b--) {
                    int want = 1 - ((x >>> b) & 1);
                    if (want == 1) {
                        if (c1[cur] != 0) {
                            xorVal |= (1 << b);
                            cur = c1[cur];
                        } else {
                            cur = c0[cur];
                        }
                    } else {
                        if (c0[cur] != 0) {
                            xorVal |= (1 << b);
                            cur = c0[cur];
                        } else {
                            cur = c1[cur];
                        }
                    }
                }
                if (xorVal > best) best = xorVal;
            }

            int cur = 0;
            for (int b = 29; b >= 0; b--) {
                if (((x >>> b) & 1) == 0) {
                    if (c0[cur] == 0) c0[cur] = nodes++;
                    cur = c0[cur];
                } else {
                    if (c1[cur] == 0) c1[cur] = nodes++;
                    cur = c1[cur];
                }
            }
        }

        System.out.println(best);
    }
}
