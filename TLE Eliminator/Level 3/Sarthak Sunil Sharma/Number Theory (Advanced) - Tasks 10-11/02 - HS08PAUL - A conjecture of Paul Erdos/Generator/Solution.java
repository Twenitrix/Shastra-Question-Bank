import java.io.*;
import java.util.*;

public class Solution {
    static final int LIMIT = 9999999;
    static final int[] SPECIAL = build();

    static int[] build() {
        boolean[] composite = new boolean[LIMIT + 1];
        for (int p = 3; p * p <= LIMIT; p += 2) {
            if (!composite[p]) {
                for (int j = p * p; j <= LIMIT; j += 2 * p) composite[j] = true;
            }
        }

        TreeSet<Integer> values = new TreeSet<>();
        for (int y = 1; y * y * y * y < LIMIT; y++) {
            int fourth = y * y * y * y;
            for (int x = 1; x * x + fourth <= LIMIT; x++) {
                int p = x * x + fourth;
                if (p == 2 || ((p & 1) == 1 && !composite[p])) values.add(p);
            }
        }
        int[] a = new int[values.size()];
        int i = 0;
        for (int p : values) a[i++] = p;
        return a;
    }

    static int countUpTo(int n) {
        int l = 0, r = SPECIAL.length;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (SPECIAL[m] <= n) l = m + 1;
            else r = m;
        }
        return l;
    }

    static String solve(FastScanner fs) throws IOException {
        int t = fs.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < t; i++) out.append(countUpTo(fs.nextInt())).append('\n');
        return out.toString();
    }

    public static void main(String[] args) throws Exception {
        System.out.print(solve(new FastScanner(System.in)));
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        FastScanner(InputStream in) { this.in = in; }
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }
        int nextInt() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing integer");
            } while (c <= ' ');
            int n = 0;
            while (c >= '0' && c <= '9') {
                n = n * 10 + c - '0';
                c = read();
            }
            return n;
        }
    }
}
