import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Locale;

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

        int nextInt() throws IOException {
            String tok = next();
            if (tok == null) {
                throw new IOException("Unexpected EOF");
            }
            return Integer.parseInt(tok);
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        String first = fs.next();
        if (first == null) {
            return;
        }
        int n = Integer.parseInt(first);
        int k = fs.nextInt();

        int[] a = new int[n];
        int maxA = 0;
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextInt();
            if (a[i] > maxA) {
                maxA = a[i];
            }
        }

        double lo = 0.0;
        double hi = maxA;
        for (int iter = 0; iter < 100; iter++) {
            double mid = lo + (hi - lo) * 0.5;
            long cnt = 0L;
            for (int len : a) {
                cnt += (long) (len / mid);
                if (cnt >= k) {
                    break;
                }
            }
            if (cnt >= k) {
                lo = mid;
            } else {
                hi = mid;
            }
        }

        PrintWriter out = new PrintWriter(System.out);
        out.println(String.format(Locale.US, "%.10f", lo));
        out.flush();
    }
}
