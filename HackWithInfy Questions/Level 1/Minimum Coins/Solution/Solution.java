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
            while (c <= ' ') {
                if (c == -1) {
                    return -1;
                }
                c = readByte();
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        if (n == -1) {
            return;
        }
        int t = fs.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) {
            coins[i] = fs.nextInt();
        }

        int ans;
        if (t == 0) {
            ans = 0;
        } else {
            int inf = t + 1;
            int[] dp = new int[t + 1];
            for (int x = 1; x <= t; x++) {
                dp[x] = inf;
            }
            for (int c : coins) {
                for (int x = c; x <= t; x++) {
                    int candidate = dp[x - c] + 1;
                    if (candidate < dp[x]) {
                        dp[x] = candidate;
                    }
                }
            }
            ans = (dp[t] > t) ? -1 : dp[t];
        }

        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        out.println(ans);
        out.flush();
    }
}
