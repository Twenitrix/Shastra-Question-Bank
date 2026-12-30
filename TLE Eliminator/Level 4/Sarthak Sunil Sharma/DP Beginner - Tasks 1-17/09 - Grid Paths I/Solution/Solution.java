import java.io.*;
import java.util.*;

public class Solution {
    static final int MOD = 1000000007;

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        int[] dp = new int[n];
        dp[0] = 1;

        for (int r = 0; r < n; r++) {
            String row = fs.next();
            for (int c = 0; c < n; c++) {
                if (row.charAt(c) == '*') {
                    dp[c] = 0;
                } else if (c > 0) {
                    int ways = dp[c] + dp[c - 1];
                    if (ways >= MOD) ways -= MOD;
                    dp[c] = ways;
                }
            }
        }
        return dp[n - 1] + "\n";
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
