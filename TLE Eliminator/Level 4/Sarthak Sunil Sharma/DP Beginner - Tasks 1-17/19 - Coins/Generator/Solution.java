import java.io.*;
import java.util.*;

public class Solution {
    static double majority(double[] p) {
        int n = p.length;
        double[] dp = new double[n + 1];
        dp[0] = 1.0;

        for (int i = 0; i < n; i++) {
            double heads = p[i], tails = 1.0 - heads;
            for (int h = i + 1; h >= 1; h--) {
                dp[h] = dp[h] * tails + dp[h - 1] * heads;
            }
            dp[0] *= tails;
        }

        double answer = 0.0;
        for (int h = n / 2 + 1; h <= n; h++) answer += dp[h];
        return Math.max(0.0, Math.min(1.0, answer));
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        double[] p = new double[n];
        for (int i = 0; i < n; i++) p[i] = Double.parseDouble(fs.next());

        double answer = majority(p);
        return java.math.BigDecimal.valueOf(answer)
                .setScale(12, java.math.RoundingMode.HALF_UP)
                .stripTrailingZeros().toPlainString() + "\n";
    }

    public static void main(String[] args) throws Exception {
        System.out.print(solve(new FastScanner(System.in)));
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        FastScanner(InputStream in) { this.in = in; }
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }
        String next() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing token");
            } while (c <= ' ');
            StringBuilder s = new StringBuilder();
            while (c > ' ') {
                s.append((char)c);
                c = read();
            }
            return s.toString();
        }
        int nextInt() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing integer");
            } while (c <= ' ');
            int n = 0;
            while (c >= '0' && c <= '9') {
                n = n * 10 + c - '0';
                c = read();
            }
            return n;
        }
    }
}
