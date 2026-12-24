import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class Solution {

    public int calculateMinimumHP(int[][] dungeon) {
        int n = dungeon.length;
        int m = dungeon[0].length;
        int[] dp = new int[m];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[m - 1] = 1;

        for (int r = n - 1; r >= 0; r--) {
            for (int c = m - 1; c >= 0; c--) {
                int needNext = dp[c];
                if (c + 1 < m && dp[c + 1] < needNext) {
                    needNext = dp[c + 1];
                }
                dp[c] = Math.max(1, needNext - dungeon[r][c]);
            }
        }

        return dp[0];
    }

    private static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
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
            boolean neg = false;
            if (c == '-') {
                neg = true;
                c = readByte();
            } else if (c == '+') {
                c = readByte();
            }
            int res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return neg ? -res : res;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        int m = fs.nextInt();
        if (n <= 0 || m <= 0) return;

        int[][] dungeon = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                dungeon[i][j] = fs.nextInt();
            }
        }

        System.out.println(new Solution().calculateMinimumHP(dungeon));
    }
}
