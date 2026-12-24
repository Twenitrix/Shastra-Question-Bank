import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class Solution {

    public long minCost(int stickLength, int[] cuts) {
        int n = cuts.length;
        int m = n + 2;
        int[] pos = new int[m];
        pos[0] = 0;
        pos[m - 1] = stickLength;
        System.arraycopy(cuts, 0, pos, 1, n);
        Arrays.sort(pos, 1, m - 1);

        long[][] dp = new long[m][m];
        int[][] opt = new int[m][m];

        for (int len = 2; len < m; len++) {
            for (int i = 0; i + len < m; i++) {
                int j = i + len;
                long seg = pos[j] - pos[i];
                if (len == 2) {
                    dp[i][j] = seg;
                    opt[i][j] = i + 1;
                    continue;
                }

                long best = Long.MAX_VALUE;
                int bestK = opt[i][j - 1];
                int loK = opt[i][j - 1];
                int hiK = opt[i + 1][j];
                for (int k = loK; k <= hiK; k++) {
                    long sub = dp[i][k] + dp[k][j];
                    if (sub < best) {
                        best = sub;
                        bestK = k;
                    }
                }
                dp[i][j] = seg + best;
                opt[i][j] = bestK;
            }
        }

        return dp[0][m - 1];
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
        int stickLen = fs.nextInt();
        int n = fs.nextInt();
        if (stickLen <= 0 || n <= 0) return;

        int[] cuts = new int[n];
        for (int i = 0; i < n; i++) {
            cuts[i] = fs.nextInt();
        }

        System.out.println(new Solution().minCost(stickLen, cuts));
    }
}
