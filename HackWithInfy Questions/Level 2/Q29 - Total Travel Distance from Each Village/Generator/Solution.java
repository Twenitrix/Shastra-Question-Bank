// Total Travel Distance from Each Village - Solution/Solution.java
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

        long[] sub = new long[n + 1];
        Arrays.fill(sub, 1L);
        long[] ans = new long[n + 1];

        for (int i = n - 1; i >= 1; i--) {
            int u = order[i];
            sub[parent[u]] += sub[u];
            ans[1] += sub[u];
        }

        for (int i = 1; i < n; i++) {
            int u = order[i];
            int p = parent[u];
            ans[u] = ans[p] + n - 2L * sub[u];
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) sb.append(' ');
            sb.append(ans[i]);
        }
        System.out.println(sb);
    }
}
