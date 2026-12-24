import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int c = fs.skipWhitespace();
        if (c == -1) {
            out.flush();
            return;
        }

        long sum = 0;
        long len = 0;
        while (c >= '0' && c <= '9') {
            sum += (c - '0');
            len++;
            c = fs.readByte();
        }

        if (len <= 1) {
            out.println(0);
        } else {
            int steps = 1;
            while (sum >= 10) {
                long nextSum = 0;
                long temp = sum;
                while (temp > 0) {
                    nextSum += temp % 10;
                    temp /= 10;
                }
                sum = nextSum;
                steps++;
            }
            out.println(steps);
        }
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

        int readByte() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) {
                    return -1;
                }
            }
            return buffer[head++] & 0xFF;
        }

        int skipWhitespace() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            return c;
        }
    }
}
