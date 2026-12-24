import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    private static final class FastScanner {
        private final InputStream in;
        private final byte[] buf = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buf);
                ptr = 0;
                if (len <= 0) {
                    return -1;
                }
            }
            return buf[ptr++];
        }

        String nextToken() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            while (c > ' ') {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }

        long nextLong() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                throw new IOException("Unexpected end of input");
            }
            long sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            } else if (c == '+') {
                c = readByte();
            }
            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    private static int mix(int x) {
        x ^= (x >>> 16);
        x *= 0x7feb352d;
        x ^= (x >>> 15);
        x *= 0x846ca68b;
        x ^= (x >>> 16);
        return x;
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int n = fs.nextInt();
        int k = fs.nextInt();

        int cap = 16;
        int targetCap = n * 2;
        while (cap < targetCap) {
            cap <<= 1;
        }
        int mask = cap - 1;
        int[] keys = new int[cap];
        int[] counts = new int[cap];

        long ans = 0L;
        for (int i = 0; i < n; i++) {
            int x = fs.nextInt();
            long needLong = (long) k - x;
            if (needLong >= 1L && needLong <= 1_000_000_000L) {
                int need = (int) needLong;
                int slot = mix(need) & mask;
                while (keys[slot] != 0) {
                    if (keys[slot] == need) {
                        ans += counts[slot];
                        break;
                    }
                    slot = (slot + 1) & mask;
                }
            }

            int slot = mix(x) & mask;
            while (keys[slot] != 0 && keys[slot] != x) {
                slot = (slot + 1) & mask;
            }
            keys[slot] = x;
            counts[slot]++;
        }

        out.println(ans);
        out.flush();
    }
}
