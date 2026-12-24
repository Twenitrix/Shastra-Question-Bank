import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class Solution {

    private static final int MOD = 1_000_000_007;

    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int k = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[k++] = sorted[i];
            }
        }

        int[] bitLen = new int[k + 1];
        int[] bitCnt = new int[k + 1];

        for (int x : nums) {
            int r = Arrays.binarySearch(sorted, 0, k, x) + 1;

            int bestLen = 0;
            int bestCnt = 0;
            for (int idx = r - 1; idx > 0; idx -= idx & -idx) {
                if (bitLen[idx] > bestLen) {
                    bestLen = bitLen[idx];
                    bestCnt = bitCnt[idx];
                } else if (bitLen[idx] == bestLen && bitLen[idx] > 0) {
                    bestCnt = (bestCnt + bitCnt[idx]) % MOD;
                }
            }

            int curLen = bestLen + 1;
            int curCnt = (bestLen == 0) ? 1 : bestCnt;

            for (int idx = r; idx <= k; idx += idx & -idx) {
                if (curLen > bitLen[idx]) {
                    bitLen[idx] = curLen;
                    bitCnt[idx] = curCnt;
                } else if (curLen == bitLen[idx]) {
                    bitCnt[idx] = (bitCnt[idx] + curCnt) % MOD;
                }
            }
        }

        int maxLen = 0;
        int totalCnt = 0;
        for (int idx = k; idx > 0; idx -= idx & -idx) {
            if (bitLen[idx] > maxLen) {
                maxLen = bitLen[idx];
                totalCnt = bitCnt[idx];
            } else if (bitLen[idx] == maxLen && bitLen[idx] > 0) {
                totalCnt = (totalCnt + bitCnt[idx]) % MOD;
            }
        }

        return totalCnt;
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
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = fs.nextInt();
        }
        System.out.println(new Solution().findNumberOfLIS(nums));
    }
}
