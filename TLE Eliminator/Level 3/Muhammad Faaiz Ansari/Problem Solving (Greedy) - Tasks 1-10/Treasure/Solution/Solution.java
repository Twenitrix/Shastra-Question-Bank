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

        String next() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= 32) {
                c = readByte();
            }
            if (c < 0) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            while (c > 32) {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        String s = fs.next();
        if (s == null) {
            return;
        }

        int n = s.length();
        int open = 0;
        int close = 0;
        int hashes = 0;
        int lastHash = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                open++;
            } else if (ch == ')') {
                close++;
            } else {
                hashes++;
                lastHash = i;
            }
        }

        PrintWriter out = new PrintWriter(System.out);
        int lastVal = open - close - (hashes - 1);
        if (hashes == 0 || lastVal < 1) {
            out.println(-1);
            out.flush();
            return;
        }

        int bal = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                bal++;
            } else if (ch == ')') {
                bal--;
            } else if (i == lastHash) {
                bal -= lastVal;
            } else {
                bal--;
            }
            if (bal < 0) {
                out.println(-1);
                out.flush();
                return;
            }
        }

        if (bal != 0) {
            out.println(-1);
            out.flush();
            return;
        }

        for (int i = 0; i < hashes - 1; i++) {
            out.println(1);
        }
        out.println(lastVal);
        out.flush();
    }
}
