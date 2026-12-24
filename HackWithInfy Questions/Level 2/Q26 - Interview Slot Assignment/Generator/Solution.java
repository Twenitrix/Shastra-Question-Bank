// Interview Slot Assignment - Solution/Solution.java
import java.util.*;

public class Solution {
    static final int INF = 1_000_000_000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int L = scanner.nextInt();
        int R = scanner.nextInt();
        int M = scanner.nextInt();

        boolean[][] seen = new boolean[L + 1][R + 1];
        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[L + 1];
        for (int i = 1; i <= L; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            if (!seen[u][v]) {
                seen[u][v] = true;
                adj[u].add(v);
            }
        }

        int[] pairU = new int[L + 1];
        int[] pairV = new int[R + 1];
        int[] dist = new int[L + 1];
        int matching = 0;

        while (bfs(L, adj, pairU, pairV, dist)) {
            for (int u = 1; u <= L; u++) {
                if (pairU[u] == 0 && dfs(u, adj, pairU, pairV, dist)) {
                    matching++;
                }
            }
        }
        System.out.println(matching);
    }

    static boolean bfs(int L, List<Integer>[] adj, int[] pairU, int[] pairV, int[] dist) {
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int u = 1; u <= L; u++) {
            if (pairU[u] == 0) {
                dist[u] = 0;
                q.add(u);
            } else {
                dist[u] = INF;
            }
        }
        boolean found = false;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj[u]) {
                int nextU = pairV[v];
                if (nextU == 0) {
                    found = true;
                } else if (dist[nextU] == INF) {
                    dist[nextU] = dist[u] + 1;
                    q.add(nextU);
                }
            }
        }
        return found;
    }

    static boolean dfs(int u, List<Integer>[] adj, int[] pairU, int[] pairV, int[] dist) {
        for (int v : adj[u]) {
            int nextU = pairV[v];
            if (nextU == 0 || (dist[nextU] == dist[u] + 1 && dfs(nextU, adj, pairU, pairV, dist))) {
                pairV[v] = u;
                pairU[u] = v;
                return true;
            }
        }
        dist[u] = INF;
        return false;
    }
}
