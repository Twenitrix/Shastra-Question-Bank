import java.io.IOException;
import java.io.InputStream;

public class Solution {

    /**
     * Computes twice the median of two sorted integer arrays in O(log(min(N, M))) time
     * and O(1) auxiliary space using binary search on partition.
     */
    public long findTwiceMedian(int[] a, int[] b) {
        if (a.length > b.length) {
            return findTwiceMedian(b, a);
        }

        int n = a.length;
        int m = b.length;
        int leftHalf = (n + m + 1) / 2;

        int low = 0;
        int high = n;

        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = leftHalf - cut1;

            int l1 = (cut1 == 0) ? Integer.MIN_VALUE : a[cut1 - 1];
            int l2 = (cut2 == 0) ? Integer.MIN_VALUE : b[cut2 - 1];
            int r1 = (cut1 == n) ? Integer.MAX_VALUE : a[cut1];
            int r2 = (cut2 == m) ? Integer.MAX_VALUE : b[cut2];

            if (l1 <= r2 && l2 <= r1) {
                if (((n + m) & 1) == 1) {
                    return 2L * Math.max(l1, l2);
                } else {
                    return (long) Math.max(l1, l2) + (long) Math.min(r1, r2);
                }
            } else if (l1 > r2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted.");
    }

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
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= ' ') {
                c = readByte();
            }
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

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextInt();
        }

        int[] b = new int[m];
        for (int i = 0; i < m; i++) {
            b[i] = fs.nextInt();
        }

        Solution sol = new Solution();
        System.out.println(sol.findTwiceMedian(a, b));
    }
}
