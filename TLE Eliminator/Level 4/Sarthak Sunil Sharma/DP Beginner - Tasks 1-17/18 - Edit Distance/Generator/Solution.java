import java.io.*;
import java.util.*;

public class Solution {
    static int distance(String a, String b) {
        if (a.length() < b.length()) {
            String temp = a;
            a = b;
            b = temp;
        }
        int n = a.length(), m = b.length();
        int[] dp = new int[m + 1];
        for (int j = 0; j <= m; j++) dp[j] = j;

        for (int i = 1; i <= n; i++) {
            int diagonal = dp[0];
            dp[0] = i;
            char ca = a.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                int above = dp[j];
                int cost = ca == b.charAt(j - 1) ? 0 : 1;
                dp[j] = Math.min(diagonal + cost,
                        Math.min(above + 1, dp[j - 1] + 1));
                diagonal = above;
            }
        }
        return dp[m];
    }

    static String solve(FastScanner fs) throws IOException {
        return distance(fs.next(), fs.next()) + "\n";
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
