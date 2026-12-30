import java.io.*;
import java.util.*;

public class Solution {
    static int minimumSteps(int n) {
        int[] dp = new int[n + 1];
        for (int s = 1; s <= n; s++) {
            int best = s; // At most s positive subtractions are needed.
            int digits = s;
            while (digits > 0) {
                int d = digits % 10;
                if (d != 0) best = Math.min(best, 1 + dp[s - d]);
                digits /= 10;
            }
            dp[s] = best;
        }
        return dp[n];
    }

    static String solve(FastScanner fs) throws IOException {
        return minimumSteps(fs.nextInt()) + "\n";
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
