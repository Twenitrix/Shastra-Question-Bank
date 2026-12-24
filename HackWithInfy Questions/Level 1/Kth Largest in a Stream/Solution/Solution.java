import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {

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

    private static void siftUp(long[] heap, int idx) {
        long val = heap[idx];
        while (idx > 1) {
            int parent = idx >>> 1;
            if (heap[parent] <= val) {
                break;
            }
            heap[idx] = heap[parent];
            idx = parent;
        }
        heap[idx] = val;
    }

    private static void siftDown(long[] heap, int size, int idx) {
        long val = heap[idx];
        int half = size >>> 1;
        while (idx <= half) {
            int child = idx << 1;
            int right = child + 1;
            if (right <= size && heap[right] < heap[child]) {
                child = right;
            }
            if (val <= heap[child]) {
                break;
            }
            heap[idx] = heap[child];
            idx = child;
        }
        heap[idx] = val;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int n = fs.nextInt();
        int k = fs.nextInt();

        long[] heap = new long[k + 1];
        int size = 0;

        for (int i = 0; i < n; i++) {
            long x = fs.nextLong();
            if (size < k) {
                heap[++size] = x;
                siftUp(heap, size);
            } else if (x > heap[1]) {
                heap[1] = x;
                siftDown(heap, size, 1);
            }
            if (i > 0) {
                out.print(' ');
            }
            out.print(size < k ? -1L : heap[1]);
        }
        out.println();
        out.flush();
    }
}
