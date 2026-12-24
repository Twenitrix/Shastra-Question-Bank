// Pairs at Exact Distance - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }

        boolean[] removed = new boolean[n + 1];
        int[] parent = new int[n + 1];
        int[] sub = new int[n + 1];
        int[] compNodes = new int[n];
        int[] dist = new int[n + 1];
        int[] cnt = new int[k + 1];

        ArrayDeque<Integer> work = new ArrayDeque<>();
        work.push(1);
        long ans = 0;

        while (!work.isEmpty()) {
            int start = work.pop();
            int compSize = 0;
            compNodes[compSize++] = start;
            parent[start] = 0;

            for (int idx = 0; idx < compSize; idx++) {
                int u = compNodes[idx];
                sub[u] = 1;
                for (int v : adj[u]) {
                    if (!removed[v] && v != parent[u]) {
                        parent[v] = u;
                        compNodes[compSize++] = v;
                    }
                }
            }

            if (compSize <= k) continue;

            for (int idx = compSize - 1; idx >= 1; idx--) {
                int u = compNodes[idx];
                sub[parent[u]] += sub[u];
            }

            int centroid = start;
            int prev = 0;
            while (true) {
                int heavy = 0;
                for (int v : adj[centroid]) {
                    if (!removed[v] && v != prev && sub[v] > compSize / 2) {
                        heavy = v;
                        break;
                    }
                }
                if (heavy == 0) break;
                prev = centroid;
                centroid = heavy;
            }

            removed[centroid] = true;
            cnt[0] = 1;
            int maxSeen = 0;

            for (int nb : adj[centroid]) {
                if (removed[nb]) continue;
                int subCount = 0;
                compNodes[subCount++] = nb;
                parent[nb] = centroid;
                dist[nb] = 1;

                for (int idx = 0; idx < subCount; idx++) {
                    int u = compNodes[idx];
                    int d = dist[u];
                    if (d <= k) {
                        if (k - d <= maxSeen) {
                            ans += cnt[k - d];
                        }
                        if (d < k) {
                            for (int v : adj[u]) {
                                if (!removed[v] && v != parent[u]) {
                                    parent[v] = u;
                                    dist[v] = d + 1;
                                    compNodes[subCount++] = v;
                                }
                            }
                        }
                    }
                }

                for (int idx = 0; idx < subCount; idx++) {
                    int d = dist[compNodes[idx]];
                    if (d <= k) {
                        cnt[d]++;
                        if (d > maxSeen) maxSeen = d;
                    }
                }
            }

            for (int d = 0; d <= maxSeen; d++) cnt[d] = 0;
            for (int nb : adj[centroid]) {
                if (!removed[nb]) work.push(nb);
            }
        }

        System.out.println(ans);
    }
}
