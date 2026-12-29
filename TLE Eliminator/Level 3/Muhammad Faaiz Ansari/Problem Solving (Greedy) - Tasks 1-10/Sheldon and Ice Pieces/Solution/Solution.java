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

    private static int normalize(char ch) {
        if (ch == '9') {
            return 6;
        }
        if (ch == '5') {
            return 2;
        }
        return ch - '0';
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        String t = fs.next();
        if (t == null) {
            return;
        }
        String s = fs.next();
        if (s == null) {
            return;
        }

        int[] need = new int[10];
        for (int i = 0; i < t.length(); i++) {
            need[normalize(t.charAt(i))]++;
        }

        int[] avail = new int[10];
        for (int i = 0; i < s.length(); i++) {
            avail[normalize(s.charAt(i))]++;
        }

        int ans = Integer.MAX_VALUE;
        for (int d = 0; d < 10; d++) {
            if (need[d] > 0) {
                ans = Math.min(ans, avail[d] / need[d]);
            }
        }

        PrintWriter out = new PrintWriter(System.out);
        out.println(ans);
        out.flush();
    }
}
