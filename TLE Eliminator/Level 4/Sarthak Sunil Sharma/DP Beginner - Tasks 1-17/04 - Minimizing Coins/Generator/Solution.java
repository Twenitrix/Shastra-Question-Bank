import java.io.*;
import java.util.*;

public class Solution {
    static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    static int minimum(int[] coins, int target) {
        int g = 0;
        for (int c : coins) g = gcd(g, c);
        if (target % g != 0) return -1;

        target /= g;
        for (int i = 0; i < coins.length; i++) coins[i] /= g;
        Arrays.sort(coins);

        int inf = target + 1;
        int[] dp = new int[target + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;
        for (int s = 1; s <= target; s++) {
            int best = inf;
            for (int c : coins) {
                if (c > s) break;
                if (dp[s - c] < inf) best = Math.min(best, dp[s - c] + 1);
            }
            dp[s] = best;
        }
        return dp[target] == inf ? -1 : dp[target];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), x = fs.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) coins[i] = fs.nextInt();
        return minimum(coins, x) + "\n";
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
