import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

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

        int nextInt() throws IOException {
            int c = readByte();
            while (c != -1 && c <= 32) {
                c = readByte();
            }
            if (c == -1) {
                return 0;
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > 32) {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }

        byte[] nextBytes() throws IOException {
            int c = readByte();
            while (c != -1 && c <= 32) {
                c = readByte();
            }
            if (c == -1) {
                return null;
            }
            byte[] out = new byte[64];
            int size = 0;
            while (c > 32) {
                if (size == out.length) {
                    out = Arrays.copyOf(out, out.length << 1);
                }
                out[size++] = (byte) c;
                c = readByte();
            }
            return Arrays.copyOf(out, size);
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int t = fs.nextInt();
        for (int tc = 0; tc < t; tc++) {
            byte[] s = fs.nextBytes();
            if (s == null) {
                break;
            }
            int r = 0;
            int p = 0;
            int sc = 0;
            for (int i = 0; i < s.length; i++) {
                if (s[i] == 'R') {
                    r++;
                } else if (s[i] == 'P') {
                    p++;
                } else {
                    sc++;
                }
            }
            char ans = 'P';
            int best = r;
            if (p > best) {
                best = p;
                ans = 'S';
            }
            if (sc > best) {
                ans = 'R';
            }
            char[] buf = new char[s.length];
            Arrays.fill(buf, ans);
            out.println(buf);
        }
        out.flush();
    }
}
