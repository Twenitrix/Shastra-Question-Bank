// Same Search Tree, Different Order - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int[] vals = new int[n];
        for (int i = 0; i < n; i++) vals[i] = scanner.nextInt();

        long[][] comb = new long[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            comb[i][0] = comb[i][i] = 1;
            for (int j = 1; j < i; j++) {
                comb[i][j] = (comb[i - 1][j - 1] + comb[i - 1][j]) % MOD;
            }
        }

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        for (int i = 1; i < n; i++) {
            int cur = 0;
            while (true) {
                if (vals[i] < vals[cur]) {
                    if (left[cur] == -1) { left[cur] = i; break; }
                    cur = left[cur];
                } else {
                    if (right[cur] == -1) { right[cur] = i; break; }
                    cur = right[cur];
                }
            }
        }

        int[] size = new int[n];
        long[] ways = new long[n];
        // Node i was inserted before any of its children, so reverse order is bottom-up
        for (int i = n - 1; i >= 0; i--) {
            int ls = (left[i] == -1) ? 0 : size[left[i]];
            int rs = (right[i] == -1) ? 0 : size[right[i]];
            long lw = (left[i] == -1) ? 1 : ways[left[i]];
            long rw = (right[i] == -1) ? 1 : ways[right[i]];
            size[i] = 1 + ls + rs;
            ways[i] = comb[ls + rs][ls] * lw % MOD * rw % MOD;
        }

        System.out.println(ways[0]);
    }
}
