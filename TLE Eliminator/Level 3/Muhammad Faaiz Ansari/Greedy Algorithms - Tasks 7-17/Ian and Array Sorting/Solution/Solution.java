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

        long nextLong() throws IOException {
            int c = readByte();
            while (c <= 32) {
                if (c == -1) {
                    return Long.MIN_VALUE;
                }
                c = readByte();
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
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int t = fs.nextInt();
        if (t == Integer.MIN_VALUE) {
            out.flush();
            return;
        }

        StringBuilder sb = new StringBuilder(t * 4);
        for (int tc = 0; tc < t; tc++) {
            int n = fs.nextInt();
            long altSum = 0L;
            for (int i = 0; i < n; i++) {
                long val = fs.nextLong();
                if ((i & 1) == 0) {
                    if (i + 1 < n) {
                        altSum -= val;
                    }
                } else {
                    altSum += val;
                }
            }
            if ((n & 1) == 1 || altSum >= 0L) {
                sb.append("YES\n");
            } else {
                sb.append("NO\n");
            }
        }

        out.print(sb.toString());
        out.flush();
    }
}
