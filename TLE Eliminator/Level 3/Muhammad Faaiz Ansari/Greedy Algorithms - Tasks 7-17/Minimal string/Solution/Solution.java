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
        private final StringBuilder sb = new StringBuilder();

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
            while (c <= 32) {
                if (c == -1) {
                    return null;
                }
                c = readByte();
            }
            sb.setLength(0);
            while (c > 32) {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        String s = fs.next();
        if (s == null) {
            out.flush();
            return;
        }

        int n = s.length();
        char[] sufMin = new char[n + 1];
        sufMin[n] = (char) ('z' + 1);
        for (int i = n - 1; i >= 0; i--) {
            char ch = s.charAt(i);
            sufMin[i] = ch < sufMin[i + 1] ? ch : sufMin[i + 1];
        }

        char[] stack = new char[n];
        int top = 0;
        StringBuilder res = new StringBuilder(n);

        for (int i = 0; i < n; i++) {
            stack[top++] = s.charAt(i);
            char nextMin = sufMin[i + 1];
            while (top > 0 && stack[top - 1] <= nextMin) {
                res.append(stack[--top]);
            }
        }

        out.println(res.toString());
        out.flush();
    }
}
