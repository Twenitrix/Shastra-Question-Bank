import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    static final class FastScanner {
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

        String next() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            while (c != -1 && c > ' ') {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                throw new IOException("Unexpected EOF");
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }

        long nextLong() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                throw new IOException("Unexpected EOF");
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = readByte();
            }
            long val = 0L;
            while (c > ' ') {
                val = val * 10L + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        String first = fs.next();
        if (first == null) {
            out.flush();
            return;
        }
        int n = Integer.parseInt(first);
        String s = fs.next();
        String t = fs.next();

        int c11 = 0;
        int c10 = 0;
        int c01 = 0;
        int total = 2 * n;

        for (int i = 0; i < total; i++) {
            char a = s.charAt(i);
            char b = t.charAt(i);
            if (a == '1') {
                if (b == '1') {
                    c11++;
                } else {
                    c10++;
                }
            } else if (b == '1') {
                c01++;
            }
        }

        int p1 = (c11 + 1) / 2;
        int p2 = c11 / 2;
        int turn = c11 & 1;

        if (c10 > c01) {
            int rem = c10 - c01;
            p1 += (rem + 1 - turn) / 2;
        } else if (c01 > c10) {
            int rem = c01 - c10;
            p2 += (rem + turn) / 2;
        }

        if (p1 > p2) {
            out.println("First");
        } else if (p2 > p1) {
            out.println("Second");
        } else {
            out.println("Draw");
        }
        out.flush();
    }
}
