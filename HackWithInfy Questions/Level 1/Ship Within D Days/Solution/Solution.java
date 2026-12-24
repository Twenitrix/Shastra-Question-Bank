import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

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
            while (c <= ' ') {
                if (c == -1) {
                    return -1;
                }
                c = readByte();
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    private static boolean canShip(int[] weights, int daysLimit, long capacity) {
        int days = 1;
        long currentLoad = 0;
        for (int w : weights) {
            if (currentLoad + w > capacity) {
                days++;
                if (days > daysLimit) {
                    return false;
                }
                currentLoad = w;
            } else {
                currentLoad += w;
            }
        }
        return true;
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        if (n == -1) {
            return;
        }
        int d = fs.nextInt();
        int[] weights = new int[n];
        long low = 0;
        long high = 0;
        for (int i = 0; i < n; i++) {
            int w = fs.nextInt();
            weights[i] = w;
            if (w > low) {
                low = w;
            }
            high += w;
        }

        while (low < high) {
            long mid = low + ((high - low) >>> 1);
            if (canShip(weights, d, mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        out.println(low);
        out.flush();
    }
}
