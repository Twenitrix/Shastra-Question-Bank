import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

public class Solution {

    public long[] findCriticalCables(int n, int m, int[] uArr, int[] vArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCap = Math.max(1, 2 * m);
        int[] to = new int[edgeCap];
        int[] next = new int[edgeCap];

        int ptr = 0;
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            to[ptr] = v; next[ptr] = head[u]; head[u] = ptr++;
            to[ptr] = u; next[ptr] = head[v]; head[v] = ptr++;
        }

        int[] curEdge = head.clone();
        int[] tin = new int[n + 1];
        int[] low = new int[n + 1];
        int[] parentNode = new int[n + 1];
        int[] parentEdge = new int[n + 1];
        int[] stack = new int[n + 1];

        long[] bridges = new long[Math.max(1, m)];
        int bridgeCount = 0;
        int timer = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;

            int top = 0;
            tin[root] = low[root] = ++timer;
            parentNode[root] = 0;
            parentEdge[root] = -1;
            stack[top++] = root;

            while (top > 0) {
                int u = stack[top - 1];
                int e = curEdge[u];
                if (e != -1) {
                    curEdge[u] = next[e];
                    int eid = e >> 1;
                    if (eid == parentEdge[u]) continue;

                    int v = to[e];
                    if (tin[v] != 0) {
                        if (tin[v] < low[u]) low[u] = tin[v];
                    } else {
                        tin[v] = low[v] = ++timer;
                        parentNode[v] = u;
                        parentEdge[v] = eid;
                        stack[top++] = v;
                    }
                } else {
                    top--;
                    int p = parentNode[u];
                    if (p != 0) {
                        if (low[u] < low[p]) low[p] = low[u];
                        if (low[u] > tin[p]) {
                            int a = Math.min(p, u);
                            int b = Math.max(p, u);
                            bridges[bridgeCount++] = (((long) a) << 20) | b;
                        }
                    }
                }
            }
        }

        long[] res = Arrays.copyOf(bridges, bridgeCount);
        Arrays.sort(res);
        return res;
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

        long[] bridges = new Solution().findCriticalCables(n, m, u, v);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        out.println(bridges.length);
        for (long packed : bridges) {
            int a = (int) (packed >>> 20);
            int b = (int) (packed & 0xFFFFFL);
            out.println(a + " " + b);
        }
        out.flush();
    }
}
