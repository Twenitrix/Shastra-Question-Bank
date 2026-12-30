import java.io.*;
import java.util.*;

public class Solution {
    static final int MOD = 1000000007;

    static int count(int[] limits, int k) {
        int[] dp = new int[k + 1];
        int[] next = new int[k + 1];
        dp[0] = 1;

        for (int a : limits) {
            int window = 0;
            for (int s = 0; s <= k; s++) {
                window += dp[s];
                if (window >= MOD) window -= MOD;
                int removed = s - a - 1;
                if (removed >= 0) {
                    window -= dp[removed];
                    if (window < 0) window += MOD;
                }
                next[s] = window;
            }
            int[] temp = dp;
            dp = next;
            next = temp;
        }
        return dp[k];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), k = fs.nextInt();
        int[] limits = new int[n];
        for (int i = 0; i < n; i++) limits[i] = fs.nextInt();
        return count(limits, k) + "\n";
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
