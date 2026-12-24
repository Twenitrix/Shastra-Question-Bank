import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        if (!fs.hasNext()) {
            out.flush();
            return;
        }

        long a = fs.nextLong();
        long b = fs.nextLong();
        long c = fs.nextLong();

        if (a > b) {
            long tmp = a;
            a = b;
            b = tmp;
        }
        if (b > c) {
            long tmp = b;
            b = c;
            c = tmp;
        }
        if (a > b) {
            long tmp = a;
            a = b;
            b = tmp;
        }

        long ans = Math.min(a + b, (a + b + c) / 2L);
        out.println(ans);
        out.flush();
    }

    static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) {
                    return -1;
                }
            }
            return buffer[head++] & 0xFF;
        }

        boolean hasNext() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return false;
            }
            head--;
            return true;
        }

        long nextLong() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return 0L;
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = readByte();
            } else if (c == '+') {
                c = readByte();
            }
            long res = 0L;
            while (c >= '0' && c <= '9') {
                res = res * 10L + (c - '0');
                c = readByte();
            }
            return res * sign;
        }
    }
}
