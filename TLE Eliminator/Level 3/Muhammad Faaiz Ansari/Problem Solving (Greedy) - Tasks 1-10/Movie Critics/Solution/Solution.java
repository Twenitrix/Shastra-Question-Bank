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
        int k = fs.nextInt();

        int[] b = new int[n];
        int m = 0;
        for (int i = 0; i < n; i++) {
            int x = fs.nextInt();
            if (m == 0 || b[m - 1] != x) {
                b[m++] = x;
            }
        }

        int[] gain = new int[k + 1];
        if (m > 1) {
            gain[b[0]]++;
            gain[b[m - 1]]++;
            for (int i = 1; i < m - 1; i++) {
                gain[b[i]] += (b[i - 1] == b[i + 1]) ? 2 : 1;
            }
        }

        int best = 1;
        for (int g = 2; g <= k; g++) {
            if (gain[g] > gain[best]) {
                best = g;
            }
        }

        out.println(best);
        out.flush();
    }
}
