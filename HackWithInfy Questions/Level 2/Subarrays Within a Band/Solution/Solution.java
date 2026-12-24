import java.io.IOException;
import java.io.InputStream;

public class Solution {

    public long countRangeSum(int[] nums, long lo, long hi) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        long[] temp = new long[n + 1];
        return sortAndCount(prefix, temp, 0, n, lo, hi);
    }

    private long sortAndCount(long[] prefix, long[] temp, int left, int right, long lo, long hi) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        long count = sortAndCount(prefix, temp, left, mid, lo, hi)
                   + sortAndCount(prefix, temp, mid + 1, right, lo, hi);

        int loPtr = mid + 1;
        int hiPtr = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (loPtr <= right && prefix[loPtr] - prefix[i] < lo) {
                loPtr++;
            }
            while (hiPtr <= right && prefix[hiPtr] - prefix[i] <= hi) {
                hiPtr++;
            }
            count += (hiPtr - loPtr);
        }

        int p1 = left, p2 = mid + 1, idx = left;
        while (p1 <= mid && p2 <= right) {
            temp[idx++] = (prefix[p1] <= prefix[p2]) ? prefix[p1++] : prefix[p2++];
        }
        while (p1 <= mid) {
            temp[idx++] = prefix[p1++];
        }
        while (p2 <= right) {
            temp[idx++] = prefix[p2++];
        }
        System.arraycopy(temp, left, prefix, left, right - left + 1);

        return count;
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
        long lo = fs.nextLong();
        long hi = fs.nextLong();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = (int) fs.nextLong();
        }
        System.out.println(new Solution().countRangeSum(a, lo, hi));
    }
}
