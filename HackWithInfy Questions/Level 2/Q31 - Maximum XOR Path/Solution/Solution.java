// Maximum XOR Path - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        @SuppressWarnings("unchecked")
        List<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            int w = scanner.nextInt();
            adj[u].add(new int[]{v, w});
            adj[v].add(new int[]{u, w});
        }

        int[] pref = new int[n + 1];
        boolean[] vis = new boolean[n + 1];
        int[] q = new int[n];
        int h = 0, t = 0;
        q[t++] = 1;
        vis[1] = true;

        while (h < t) {
            int u = q[h++];
            for (int[] e : adj[u]) {
                int v = e[0], w = e[1];
                if (!vis[v]) {
                    vis[v] = true;
                    pref[v] = pref[u] ^ w;
                    q[t++] = v;
                }
            }
        }

        int maxNodes = n * 31 + 5;
        int[] c0 = new int[maxNodes];
        int[] c1 = new int[maxNodes];
        int nodes = 1;

        for (int i = 1; i <= n; i++) {
            int x = pref[i];
            int cur = 0;
            for (int b = 29; b >= 0; b--) {
                int bit = (x >>> b) & 1;
                if (bit == 0) {
                    if (c0[cur] == 0) c0[cur] = nodes++;
                    cur = c0[cur];
                } else {
                    if (c1[cur] == 0) c1[cur] = nodes++;
                    cur = c1[cur];
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= n; i++) {
            int x = pref[i];
            int cur = 0;
            int best = 0;
            for (int b = 29; b >= 0; b--) {
                int bit = (x >>> b) & 1;
                int want = 1 - bit;
                if (want == 1) {
                    if (c1[cur] != 0) {
                        best |= (1 << b);
                        cur = c1[cur];
                    } else {
                        cur = c0[cur];
                    }
                } else {
                    if (c0[cur] != 0) {
                        best |= (1 << b);
                        cur = c0[cur];
                    } else {
                        cur = c1[cur];
                    }
                }
            }
            if (best > ans) ans = best;
        }

        System.out.println(ans);
    }
}
