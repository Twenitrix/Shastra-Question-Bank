import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

public class Solution {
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
                if (len <= 0) {
                    return -1;
                }
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c <= 32) {
                if (c == -1) {
                    return Integer.MIN_VALUE;
                }
                c = readByte();
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > 32) {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }

        long nextLong() throws IOException {
            int c = readByte();
            while (c <= 32) {
                if (c == -1) {
                    return Long.MIN_VALUE;
                }
                c = readByte();
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = readByte();
            }
            long val = 0L;
            while (c > 32) {
                val = val * 10L + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    private static long splitMix64(long seed) {
        long z = seed + 0x9E3779B97F4A7C15L;
        z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
        z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
        return z ^ (z >>> 31);
    }

    private static void shuffle(int[] arr, int n, long seed) {
        long state = seed;
        for (int i = n - 1; i > 0; i--) {
            state = splitMix64(state);
            int j = (int) ((state & Long.MAX_VALUE) % (i + 1));
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int t = fs.nextInt();
        if (t == Integer.MIN_VALUE) {
            out.flush();
            return;
        }

        int[] a = new int[100005];
        int[] b = new int[100005];
        StringBuilder sb = new StringBuilder(t * 16);

        for (int tc = 0; tc < t; tc++) {
            int n = fs.nextInt();
            long c = fs.nextLong();
            long d = fs.nextLong();
            if (n > a.length) {
                a = new int[n];
                b = new int[n];
            }
            for (int i = 0; i < n; i++) {
                a[i] = fs.nextInt();
            }

            shuffle(a, n, 0x243F6A8885A308D3L + tc * 1315423911L + n);
            Arrays.sort(a, 0, n);

            int m = 0;
            for (int i = 0; i < n; i++) {
                if (i == 0 || a[i] != a[i - 1]) {
                    b[m++] = a[i];
                }
            }

            long dupCost = (long) (n - m) * c;
            long ans = (long) n * c + d;

            for (int i = 0; i < m; i++) {
                long deletions = (long) (m - 1 - i) * c;
                long insertions = (long) (b[i] - (i + 1)) * d;
                long cost = dupCost + deletions + insertions;
                if (cost < ans) {
                    ans = cost;
                }
            }

            sb.append(ans).append('\n');
        }

        out.print(sb.toString());
        out.flush();
    }
}
