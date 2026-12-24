import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class Solution {

    private static final int MOD = 1_000_000_007;
    private static final long INF = Long.MAX_VALUE / 4;

    public String countFastestRoutes(int n, int m, int[] uArr, int[] vArr, int[] wArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCount = 2 * m;
        int[] to = new int[edgeCount];
        int[] next = new int[edgeCount];
        int[] weight = new int[edgeCount];

        int ptr = 0;
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i], w = wArr[i];
            to[ptr] = v; weight[ptr] = w; next[ptr] = head[u]; head[u] = ptr++;
            to[ptr] = u; weight[ptr] = w; next[ptr] = head[v]; head[v] = ptr++;
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        int[] ways = new int[n + 1];
        dist[1] = 0;
        ways[1] = 1;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0L, 1L});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];
            if (d > dist[u]) continue;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = d + weight[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    ways[v] = ways[u];
                    pq.offer(new long[]{nd, v});
                } else if (nd == dist[v]) {
                    ways[v] += ways[u];
                    if (ways[v] >= MOD) ways[v] -= MOD;
                }
            }
        }

        return dist[n] >= INF ? "-1" : (dist[n] + " " + ways[n]);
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
        int[] w = new int[m];
        for (int i = 0; i < m; i++) {
            u[i] = fs.nextInt();
            v[i] = fs.nextInt();
            w[i] = fs.nextInt();
        }

        System.out.println(new Solution().countFastestRoutes(n, m, u, v, w));
    }
}
