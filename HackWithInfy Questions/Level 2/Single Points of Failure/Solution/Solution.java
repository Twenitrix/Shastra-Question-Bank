import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

public class Solution {

    public boolean[] findArticulationPoints(int n, int m, int[] uArr, int[] vArr) {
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
        int[] childCount = new int[n + 1];
        int[] stack = new int[n + 1];
        boolean[] isCut = new boolean[n + 1];
        int timer = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;

            int top = 0;
            tin[root] = low[root] = ++timer;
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
                        childCount[u]++;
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
                        if (parentNode[p] != 0 && low[u] >= tin[p]) {
                            isCut[p] = true;
                        } else if (parentNode[p] == 0 && childCount[p] >= 2) {
                            isCut[p] = true;
                        }
                    }
                }
            }
        }

        return isCut;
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

        boolean[] isCut = new Solution().findArticulationPoints(n, m, u, v);
        int cnt = 0;
        for (int i = 1; i <= n; i++) {
            if (isCut[i]) cnt++;
        }

        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        out.println(cnt);
        if (cnt > 0) {
            boolean first = true;
            for (int i = 1; i <= n; i++) {
                if (isCut[i]) {
                    if (!first) out.print(' ');
                    out.print(i);
                    first = false;
                }
            }
            out.println();
        }
        out.flush();
    }
}
