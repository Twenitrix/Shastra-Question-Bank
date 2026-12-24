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

        int n = fs.nextInt();
        int k = fs.nextInt();

        long[] win = new long[k];
        long sum = 0;
        for (int i = 0; i < k; i++) {
            long val = fs.nextLong();
            win[i] = val;
            sum += val;
        }

        long best = sum;
        int idx = 0;
        for (int i = k; i < n; i++) {
            long val = fs.nextLong();
            sum += val - win[idx];
            win[idx] = val;
            if (sum > best) {
                best = sum;
            }
            idx++;
            if (idx == k) {
                idx = 0;
            }
        }

        out.println(best);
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

        int nextInt() throws IOException {
            return (int) nextLong();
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
