import java.io.IOException;
import java.io.InputStream;
import java.util.TreeSet;

public class Solution {

    public long maxSumSubmatrix(int[][] grid, long k) {
        int n = grid.length;
        int m = grid[0].length;
        boolean transpose = n > m;
        int rows = transpose ? m : n;
        int cols = transpose ? n : m;

        long best = Long.MIN_VALUE;

        for (int r1 = 0; r1 < rows; r1++) {
            long[] sum = new long[cols];
            for (int r2 = r1; r2 < rows; r2++) {
                long kadaneCur = 0;
                long kadaneMax = Long.MIN_VALUE;
                for (int c = 0; c < cols; c++) {
                    sum[c] += transpose ? grid[c][r2] : grid[r2][c];
                    kadaneCur = Math.max(sum[c], kadaneCur + sum[c]);
                    kadaneMax = Math.max(kadaneMax, kadaneCur);
                }

                if (kadaneMax <= k) {
                    best = Math.max(best, kadaneMax);
                    if (best == k) return k;
                    continue;
                }

                TreeSet<Long> prefixes = new TreeSet<>();
                prefixes.add(0L);
                long prefix = 0;
                for (int c = 0; c < cols; c++) {
                    prefix += sum[c];
                    Long ceiling = prefixes.ceiling(prefix - k);
                    if (ceiling != null) {
                        best = Math.max(best, prefix - ceiling);
                        if (best == k) return k;
                    }
                    prefixes.add(prefix);
                }
            }
        }

        return best;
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

        long nextLong() throws IOException {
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
            long res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return neg ? -res : res;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = (int) fs.nextLong();
        if (n <= 0) return;
        int m = (int) fs.nextLong();
        long k = fs.nextLong();

        int[][] grid = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                grid[i][j] = (int) fs.nextLong();
            }
        }

        System.out.println(new Solution().maxSumSubmatrix(grid, k));
    }
}
