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
        int m = fs.nextInt();
        int k = fs.nextInt();

        int[] a = new int[n];
        int maxA = 0;
        for (int i = 0; i < n; i++) {
            int v = fs.nextInt();
            a[i] = v;
            if (v > maxA) {
                maxA = v;
            }
        }

        int[] cnt = new int[maxA + 1];
        for (int i = 0; i < n; i++) {
            cnt[a[i]]++;
        }

        int[] active = new int[maxA + 1];
        int sum = 0;
        int removed = 0;

        for (int t = 1; t <= maxA; t++) {
            if (t - m >= 1) {
                sum -= active[t - m];
            }
            active[t] = cnt[t];
            sum += active[t];
            if (sum >= k) {
                int drop = sum - (k - 1);
                active[t] -= drop;
                sum -= drop;
                removed += drop;
            }
        }

        out.println(removed);
        out.flush();
    }
}
