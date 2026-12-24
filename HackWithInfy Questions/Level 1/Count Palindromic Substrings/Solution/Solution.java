import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        String s = fs.nextToken();
        if (s == null) {
            out.flush();
            return;
        }

        int n = s.length();
        int m = 2 * n + 1;
        char[] t = new char[m];
        for (int i = 0; i < n; i++) {
            t[2 * i] = '#';
            t[2 * i + 1] = s.charAt(i);
        }
        t[2 * n] = '#';

        int[] p = new int[m];
        int center = 0;
        int right = 0;
        long ans = 0L;

        for (int i = 0; i < m; i++) {
            if (i < right) {
                int mirror = 2 * center - i;
                p[i] = Math.min(right - i, p[mirror]);
            }
            int l = i - p[i] - 1;
            int r = i + p[i] + 1;
            while (l >= 0 && r < m && t[l] == t[r]) {
                p[i]++;
                l--;
                r++;
            }
            if (i + p[i] > right) {
                center = i;
                right = i + p[i];
            }
            ans += (p[i] + 1) / 2;
        }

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

        String nextToken() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return null;
            }
            StringBuilder sb = new StringBuilder(64);
            while (c > ' ') {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }
    }
}
