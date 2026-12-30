import java.io.*;
import java.util.*;

public class Solution {
    static int maximumPages(int[] prices, int[] pages, int budget) {
        int[] dp = new int[budget + 1];
        for (int i = 0; i < prices.length; i++) {
            for (int b = budget; b >= prices[i]; b--) {
                dp[b] = Math.max(dp[b], dp[b - prices[i]] + pages[i]);
            }
        }
        return dp[budget];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), x = fs.nextInt();
        int[] prices = new int[n], pages = new int[n];
        for (int i = 0; i < n; i++) prices[i] = fs.nextInt();
        for (int i = 0; i < n; i++) pages[i] = fs.nextInt();
        return maximumPages(prices, pages, x) + "\n";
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
