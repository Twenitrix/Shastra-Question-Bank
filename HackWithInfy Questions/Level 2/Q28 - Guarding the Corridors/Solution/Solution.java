// Guarding the Corridors - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }

        int[] parent = new int[n + 1];
        int[] order = new int[n];
        int head = 0, tail = 0;
        order[tail++] = 1;
        parent[1] = -1;

        while (head < tail) {
            int u = order[head++];
            for (int v : adj[u]) {
                if (v != parent[u]) {
                    parent[v] = u;
                    order[tail++] = v;
                }
            }
        }

        int[] dp0 = new int[n + 1]; // u has NO guard
        int[] dp1 = new int[n + 1]; // u HAS a guard
        Arrays.fill(dp1, 1);

        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            int p = parent[u];
            if (p != -1) {
                dp0[p] += dp1[u];
                dp1[p] += Math.min(dp0[u], dp1[u]);
            }
        }

        System.out.println(Math.min(dp0[1], dp1[1]));
    }
}
