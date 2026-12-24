import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class Solution {

    public int[] countFollowerCircles(int n, int m, int[] uArr, int[] vArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCap = Math.max(1, m);
        int[] to = new int[edgeCap];
        int[] next = new int[edgeCap];

        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            to[i] = v;
            next[i] = head[u];
            head[u] = i;
        }

        int[] curEdge = head.clone();
        int[] tin = new int[n + 1];
        int[] low = new int[n + 1];
        int[] parent = new int[n + 1];
        int[] dfsStack = new int[n + 1];
        int[] sccStack = new int[n + 1];
        boolean[] onStack = new boolean[n + 1];

        int timer = 0;
        int sccCount = 0;
        int maxSize = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;

            int dfsTop = 0;
            int sccTop = 0;
            tin[root] = low[root] = ++timer;
            parent[root] = 0;
            dfsStack[dfsTop++] = root;
            sccStack[sccTop++] = root;
            onStack[root] = true;

            while (dfsTop > 0) {
                int u = dfsStack[dfsTop - 1];
                int e = curEdge[u];
                if (e != -1) {
                    curEdge[u] = next[e];
                    int v = to[e];
                    if (tin[v] == 0) {
                        tin[v] = low[v] = ++timer;
                        parent[v] = u;
                        dfsStack[dfsTop++] = v;
                        sccStack[sccTop++] = v;
                        onStack[v] = true;
                    } else if (onStack[v] && tin[v] < low[u]) {
                        low[u] = tin[v];
                    }
                } else {
                    dfsTop--;
                    if (low[u] == tin[u]) {
                        sccCount++;
                        int size = 0;
                        while (true) {
                            int w = sccStack[--sccTop];
                            onStack[w] = false;
                            size++;
                            if (w == u) break;
                        }
                        if (size > maxSize) {
                            maxSize = size;
                        }
                    }
                    int p = parent[u];
                    if (p != 0 && low[u] < low[p]) {
                        low[p] = low[u];
                    }
                }
            }
        }

        return new int[]{sccCount, maxSize};
    }

    private static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= ' ') c = readByte();
            if (c < 0) return 0;
            int res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        if (n <= 0) return;
        int m = fs.nextInt();

        int[] u = new int[m];
        int[] v = new int[m];
        for (int i = 0; i < m; i++) {
            u[i] = fs.nextInt();
            v[i] = fs.nextInt();
        }

        int[] res = new Solution().countFollowerCircles(n, m, u, v);
        System.out.println(res[0] + " " + res[1]);
    }
}
