import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class Solution {

    public int[] smallestRange(int[][] lists) {
        int k = lists.length;
        int total = 0;
        for (int[] list : lists) {
            total += list.length;
        }

        long[] items = new long[total];
        int idx = 0;
        for (int d = 0; d < k; d++) {
            for (int slot : lists[d]) {
                items[idx++] = (((long) slot) << 16) | (d & 0xFFFFL);
            }
        }
        Arrays.sort(items);

        int[] freq = new int[k];
        int covered = 0;
        int left = 0;

        long bestWidth = Long.MAX_VALUE;
        int bestL = 0;
        int bestR = 0;

        for (int right = 0; right < total; right++) {
            int rDept = (int) (items[right] & 0xFFFFL);
            if (freq[rDept]++ == 0) {
                covered++;
            }

            while (covered == k) {
                int lVal = (int) (items[left] >> 16);
                int rVal = (int) (items[right] >> 16);
                long width = (long) rVal - lVal;
                if (width < bestWidth) {
                    bestWidth = width;
                    bestL = lVal;
                    bestR = rVal;
                }

                int lDept = (int) (items[left] & 0xFFFFL);
                if (--freq[lDept] == 0) {
                    covered--;
                }
                left++;
            }
        }

        return new int[]{bestL, bestR};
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
        int k = fs.nextInt();
        if (k <= 0) return;

        int[][] lists = new int[k][];
        for (int i = 0; i < k; i++) {
            int m = fs.nextInt();
            lists[i] = new int[m];
            for (int j = 0; j < m; j++) {
                lists[i][j] = fs.nextInt();
            }
        }

        int[] res = new Solution().smallestRange(lists);
        System.out.println(res[0] + " " + res[1]);
    }
}
