import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class Solution {

    public long rollingMedianTotal(int[] a, int k) {
        int n = a.length;
        int[] unique = a.clone();
        Arrays.sort(unique);

        int u = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || unique[i] != unique[i - 1]) {
                unique[u++] = unique[i];
            }
        }

        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = Arrays.binarySearch(unique, 0, u, a[i]) + 1;
        }

        int[] bit = new int[u + 1];
        int target = (k + 1) / 2;
        int maxPow = Integer.highestOneBit(u);
        long total = 0;

        for (int i = 0; i < n; i++) {
            for (int idx = rank[i]; idx <= u; idx += idx & -idx) {
                bit[idx]++;
            }
            if (i >= k) {
                for (int idx = rank[i - k]; idx <= u; idx += idx & -idx) {
                    bit[idx]--;
                }
            }
            if (i >= k - 1) {
                int pos = 0;
                int sum = 0;
                for (int step = maxPow; step > 0; step >>= 1) {
                    if (pos + step <= u && sum + bit[pos + step] < target) {
                        pos += step;
                        sum += bit[pos];
                    }
                }
                total += unique[pos];
            }
        }

        return total;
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
        if (n <= 0) return;
        int k = fs.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextInt();
        }
        System.out.println(new Solution().rollingMedianTotal(a, k));
    }
}
