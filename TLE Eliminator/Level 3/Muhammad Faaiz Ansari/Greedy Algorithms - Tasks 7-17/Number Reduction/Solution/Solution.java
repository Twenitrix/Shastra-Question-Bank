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

        int nextInt() throws IOException {
            int c = readByte();
            while (c <= 32) {
                if (c == -1) {
                    return Integer.MIN_VALUE;
                }
                c = readByte();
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
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int t = fs.nextInt();
        if (t == Integer.MIN_VALUE) {
            out.flush();
            return;
        }

        char[] stack = new char[500005];
        StringBuilder output = new StringBuilder(Math.min(1 << 20, t * 8 + 16));

        for (int tc = 0; tc < t; tc++) {
            String x = fs.next();
            int k = fs.nextInt();
            int n = x.length();

            if (n > stack.length) {
                stack = new char[n];
            }

            int bestPos = 0;
            char bestDigit = x.charAt(0);
            for (int i = 1; i <= k; i++) {
                char ch = x.charAt(i);
                if (ch != '0' && ch < bestDigit) {
                    bestDigit = ch;
                    bestPos = i;
                }
            }

            int remK = k - bestPos;
            int top = 0;
            stack[top++] = bestDigit;

            for (int i = bestPos + 1; i < n; i++) {
                char ch = x.charAt(i);
                while (top > 1 && remK > 0 && stack[top - 1] > ch) {
                    top--;
                    remK--;
                }
                stack[top++] = ch;
            }

            output.append(stack, 0, n - k).append('\n');
        }

        out.print(output.toString());
        out.flush();
    }
}
