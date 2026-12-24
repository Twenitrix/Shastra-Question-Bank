import java.io.IOException;
import java.io.InputStream;

public class Solution {

    public long minMergeCost(int[] stones) {
        int n = stones.length;
        if (n <= 1) {
            return 0;
        }

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }

        long[][] dp = new long[n][n];
        int[][] opt = new int[n][n];
        for (int i = 0; i < n; i++) {
            opt[i][i] = i;
        }

        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len <= n; l++) {
                int r = l + len - 1;
                long sum = prefix[r + 1] - prefix[l];
                if (len == 2) {
                    dp[l][r] = sum;
                    opt[l][r] = l;
                    continue;
                }

                long best = Long.MAX_VALUE;
                int bestK = l;
                int startK = opt[l][r - 1];
                int endK = Math.min(r - 1, opt[l + 1][r]);
                for (int k = startK; k <= endK; k++) {
                    long cost = dp[l][k] + dp[k + 1][r] + sum;
                    if (cost < best) {
                        best = cost;
                        bestK = k;
                    }
                }
                dp[l][r] = best;
                opt[l][r] = bestK;
            }
        }

        return dp[0][n - 1];
    }

    private static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 14];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= ' ') c = readByte();
            if (c < 0) return 0;
            int res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        if (n <= 0) return;
        int[] stones = new int[n];
        for (int i = 0; i < n; i++) {
            stones[i] = fs.nextInt();
        }
        System.out.println(new Solution().minMergeCost(stones));
    }
}
