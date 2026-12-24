import java.io.IOException;
import java.io.InputStream;

public class Solution {

    public long maxProfit(long k, int[] prices) {
        if (k <= 0 || prices.length <= 1) {
            return 0;
        }

        long[] zeroRes = solveWithPenalty(prices, 0);
        if (zeroRes[1] <= k) {
            return zeroRes[0];
        }

        long lo = 0;
        long hi = 0;
        for (int p : prices) {
            if (p > hi) hi = p;
        }

        while (lo < hi) {
            long mid = lo + (hi - lo + 1) / 2;
            if (solveWithPenalty(prices, mid)[1] >= k) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }

        long[] res = solveWithPenalty(prices, lo);
        return res[0] + lo * k;
    }

    private long[] solveWithPenalty(int[] prices, long lambda) {
        long cash = 0;
        long cashCnt = 0;
        long hold = -prices[0];
        long holdCnt = 0;

        for (int i = 1; i < prices.length; i++) {
            int p = prices[i];
            long sellProfit = hold + p - lambda;
            long sellCnt = holdCnt + 1;

            long nextCash = cash;
            long nextCashCnt = cashCnt;
            if (sellProfit > nextCash || (sellProfit == nextCash && sellCnt > nextCashCnt)) {
                nextCash = sellProfit;
                nextCashCnt = sellCnt;
            }

            long buyProfit = cash - p;
            long buyCnt = cashCnt;
            if (buyProfit > hold || (buyProfit == hold && buyCnt > holdCnt)) {
                hold = buyProfit;
                holdCnt = buyCnt;
            }

            cash = nextCash;
            cashCnt = nextCashCnt;
        }

        return new long[]{cash, cashCnt};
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
            long res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        long k = fs.nextLong();
        int n = (int) fs.nextLong();
        if (n <= 0) return;

        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = (int) fs.nextLong();
        }

        System.out.println(new Solution().maxProfit(k, prices));
    }
}
