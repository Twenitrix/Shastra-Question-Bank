import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

public class Solution {

    private static final long INF = Long.MAX_VALUE / 4;

    private static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        long nextLong() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= 32) {
                c = readByte();
            }
            if (c < 0) {
                return 0L;
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = readByte();
            } else if (c == '+') {
                c = readByte();
            }
            long val = 0L;
            while (c > 32) {
                val = val * 10L + (c - '0');
                c = readByte();
            }
            return val * sign;
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }
    }

    private static final class MinHeap {
        long[] dist;
        int[] node;
        int size = 0;

        MinHeap(int initialCapacity) {
            int cap = Math.max(16, initialCapacity);
            this.dist = new long[cap];
            this.node = new int[cap];
        }

        void push(long d, int u) {
            if (size + 1 >= dist.length) {
                int newCap = dist.length << 1;
                dist = Arrays.copyOf(dist, newCap);
                node = Arrays.copyOf(node, newCap);
            }
            int idx = ++size;
            while (idx > 1) {
                int p = idx >>> 1;
                if (dist[p] <= d) {
                    break;
                }
                dist[idx] = dist[p];
                node[idx] = node[p];
                idx = p;
            }
            dist[idx] = d;
            node[idx] = u;
        }

        void popMin() {
            long d = dist[size];
            int u = node[size];
            size--;
            if (size == 0) {
                return;
            }
            int idx = 1;
            int half = size >>> 1;
            while (idx <= half) {
                int child = idx << 1;
                int right = child + 1;
                if (right <= size && dist[right] < dist[child]) {
                    child = right;
                }
                if (d <= dist[child]) {
                    break;
                }
                dist[idx] = dist[child];
                node[idx] = node[child];
                idx = child;
            }
            dist[idx] = d;
            node[idx] = u;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int n = fs.nextInt();
        int m = fs.nextInt();

        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int totalEdges = m << 1;
        int[] to = new int[totalEdges];
        int[] next = new int[totalEdges];
        long[] wt = new long[totalEdges];

        int edgePtr = 0;
        for (int i = 0; i < m; i++) {
            int u = fs.nextInt();
            int v = fs.nextInt();
            long w = fs.nextLong();

            to[edgePtr] = v;
            wt[edgePtr] = w;
            next[edgePtr] = head[u];
            head[u] = edgePtr++;

            to[edgePtr] = u;
            wt[edgePtr] = w;
            next[edgePtr] = head[v];
            head[v] = edgePtr++;
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[1] = 0L;

        MinHeap heap = new MinHeap(m + 2);
        heap.push(0L, 1);

        while (heap.size > 0) {
            long d = heap.dist[1];
            int u = heap.node[1];
            heap.popMin();

            if (d != dist[u]) {
                continue;
            }
            if (u == n) {
                break;
            }
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = d + wt[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    heap.push(nd, v);
                }
            }
        }

        out.println(dist[n] >= INF ? -1L : dist[n]);
        out.flush();
    }
}
