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

        int nextInt() throws IOException {
            int c = readByte();
            while (c != -1 && c <= 32) {
                c = readByte();
            }
            if (c == -1) {
                return 0;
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

        long nextLong() throws IOException {
            int c = readByte();
            while (c != -1 && c <= 32) {
                c = readByte();
            }
            if (c == -1) {
                return 0L;
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = readByte();
            }
            long val = 0L;
            while (c > 32) {
                val = val * 10L + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        int t = fs.nextInt();
        for (int tc = 0; tc < t; tc++) {
            int n = fs.nextInt();
            if (n <= 0) {
                out.println(0);
                continue;
            }
            long maxVal = fs.nextLong();
            long maxDiff = 0L;
            for (int i = 1; i < n; i++) {
                long val = fs.nextLong();
                if (val < maxVal) {
                    long diff = maxVal - val;
                    if (diff > maxDiff) {
                        maxDiff = diff;
                    }
                } else {
                    maxVal = val;
                }
            }
            int ans = maxDiff == 0L ? 0 : 64 - Long.numberOfLeadingZeros(maxDiff);
            out.println(ans);
        }
        out.flush();
    }
}
