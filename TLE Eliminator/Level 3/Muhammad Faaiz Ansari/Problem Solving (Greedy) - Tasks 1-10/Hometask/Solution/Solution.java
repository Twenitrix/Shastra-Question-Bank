import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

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

        String s = fs.next();
        if (s == null) {
            out.flush();
            return;
        }
        int k = fs.nextInt();

        int[] partner = new int[26];
        Arrays.fill(partner, -1);
        for (int i = 0; i < k; i++) {
            String pair = fs.next();
            int a = pair.charAt(0) - 'a';
            int b = pair.charAt(1) - 'a';
            partner[a] = b;
            partner[b] = a;
        }

        int n = s.length();
        int ans = 0;
        int i = 0;
        while (i < n) {
            int c1 = s.charAt(i) - 'a';
            if (partner[c1] == -1) {
                i++;
                continue;
            }
            int c2 = partner[c1];
            int cnt1 = 0;
            int cnt2 = 0;
            while (i < n) {
                int c = s.charAt(i) - 'a';
                if (c == c1) {
                    cnt1++;
                } else if (c == c2) {
                    cnt2++;
                } else {
                    break;
                }
                i++;
            }
            ans += Math.min(cnt1, cnt2);
        }

        out.println(ans);
        out.flush();
    }
}
