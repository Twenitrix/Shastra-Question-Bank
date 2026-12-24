import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        if (!fs.hasNext()) return;

        int q = (int) fs.nextLong();
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 16));
        StringBuilder sb = new StringBuilder(1 << 14);

        for (int i = 0; i < q; i++) {
            long n = fs.nextLong();
            sb.append(countSetBitsUpTo(n)).append('\n');
            if (sb.length() >= (1 << 13)) {
                out.print(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            out.print(sb.toString());
        }
        out.flush();
    }

    private static long countSetBitsUpTo(long n) {
        long total = 0L;
        long m = n + 1L;
        for (int b = 0; b <= 30; b++) {
            long half = 1L << b;
            if (half > n) break;
            long cycle = half << 1;
            total += (m / cycle) * half + Math.max(0L, (m % cycle) - half);
        }
        return total;
    }

    static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) return -1;
            }
            return buffer[head++] & 0xFF;
        }

        boolean hasNext() throws IOException {
            int c = read();
            while (c != -1 && c <= ' ') {
                c = read();
            }
            if (c == -1) return false;
            head--;
            return true;
        }

        long nextLong() throws IOException {
            int c = read();
            while (c != -1 && c <= ' ') {
                c = read();
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = read();
            }
            long res = 0L;
            while (c >= '0' && c <= '9') {
                res = res * 10L + (c - '0');
                c = read();
            }
            return res * sign;
        }
    }
}
