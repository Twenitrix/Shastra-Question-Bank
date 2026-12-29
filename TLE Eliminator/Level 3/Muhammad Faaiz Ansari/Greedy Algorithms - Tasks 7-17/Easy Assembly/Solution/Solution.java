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

        int n = fs.nextInt();
        if (n == Integer.MIN_VALUE) {
            out.flush();
            return;
        }

        int[][] towers = new int[n][];
        int total = 0;
        for (int i = 0; i < n; i++) {
            int k = fs.nextInt();
            towers[i] = new int[k];
            for (int j = 0; j < k; j++) {
                towers[i][j] = fs.nextInt();
            }
            total += k;
        }

        int[] sorted = new int[total];
        int pos = 0;
        for (int i = 0; i < n; i++) {
            for (int val : towers[i]) {
                sorted[pos++] = val;
            }
        }

        shuffle(sorted, total, 0x517CC1B727220A95L + total);
        Arrays.sort(sorted);

        int splits = 0;
        for (int i = 0; i < n; i++) {
            int[] tower = towers[i];
            for (int j = 0; j + 1 < tower.length; j++) {
                int r1 = Arrays.binarySearch(sorted, tower[j]);
                int r2 = Arrays.binarySearch(sorted, tower[j + 1]);
                if (r2 != r1 + 1) {
                    splits++;
                }
            }
        }

        int combines = n + splits - 1;
        out.println(splits + " " + combines);
        out.flush();
    }
}
