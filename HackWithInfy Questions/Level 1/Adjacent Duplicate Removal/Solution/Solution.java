import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

public class Solution {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        String s = fs.next();
        if (s == null) return;

        String ans = removeAdjacentDuplicates(s);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 16));
        out.println(ans);
        out.flush();
    }

    private static String removeAdjacentDuplicates(String s) {
        int n = s.length();
        char[] stack = new char[n];
        int top = 0;
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            if (top > 0 && stack[top - 1] == ch) {
                top--;
            } else {
                stack[top++] = ch;
            }
        }
        return (top == 0) ? "EMPTY" : new String(stack, 0, top);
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

        String next() throws IOException {
            int c = read();
            while (c != -1 && c <= ' ') {
                c = read();
            }
            if (c == -1) return null;
            char[] buf = new char[1024];
            int len = 0;
            while (c > ' ') {
                if (len == buf.length) {
                    buf = Arrays.copyOf(buf, buf.length << 1);
                }
                buf[len++] = (char) c;
                c = read();
            }
            return new String(buf, 0, len);
        }
    }
}
