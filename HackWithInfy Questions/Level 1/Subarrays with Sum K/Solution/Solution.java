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

        long nextLong() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= 32) {
                c = readByte();
            }
            if (c < 0) {
                return 0L;
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = readByte();
            } else if (c == '+') {
                c = readByte();
            }
            long val = 0L;
            while (c > 32) {
                val = val * 10L + (c - '0');
                c = readByte();
            }
            return val * sign;
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }
    }

    private static final class LongIntMap {
        private final long[] keys;
        private final int[] values;
        private final boolean[] used;
        private final int mask;

        LongIntMap(int expectedEntries) {
            int cap = 16;
            long needed = (long) expectedEntries * 4L;
            while (cap < needed) {
                cap <<= 1;
            }
            this.keys = new long[cap];
            this.values = new int[cap];
            this.used = new boolean[cap];
            this.mask = cap - 1;
        }

        private static int mix(long x) {
            x ^= (x >>> 30);
            x *= 0xbf58476d1ce4e5b9L;
            x ^= (x >>> 27);
            x *= 0x94d049bb133111ebL;
            x ^= (x >>> 31);
            return (int) (x ^ (x >>> 32));
        }

        int get(long key) {
            int idx = mix(key) & mask;
            while (used[idx]) {
                if (keys[idx] == key) {
                    return values[idx];
                }
                idx = (idx + 1) & mask;
            }
            return 0;
        }

        void increment(long key) {
            int idx = mix(key) & mask;
            while (used[idx]) {
                if (keys[idx] == key) {
                    values[idx]++;
                    return;
                }
                idx = (idx + 1) & mask;
            }
            used[idx] = true;
            keys[idx] = key;
            values[idx] = 1;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int n = fs.nextInt();
        long k = fs.nextLong();

        LongIntMap freq = new LongIntMap(n + 1);
        freq.increment(0L);

        long pref = 0L;
        long ans = 0L;
        for (int i = 0; i < n; i++) {
            pref += fs.nextLong();
            ans += freq.get(pref - k);
            freq.increment(pref);
        }

        out.println(ans);
        out.flush();
    }
}
