import java.io.*;
import java.util.*;

public class Solution {
    static final int LIMIT = 100000;

    static long maximumScore(long[] gain, int maxValue) {
        long prev2 = 0, prev1 = 0;
        for (int v = 1; v <= maxValue; v++) {
            long current = Math.max(prev1, prev2 + gain[v]);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        long[] gain = new long[LIMIT + 1];
        int maxValue = 0;
        for (int i = 0; i < n; i++) {
            int v = fs.nextInt();
            gain[v] += v;
            maxValue = Math.max(maxValue, v);
        }
        return maximumScore(gain, maxValue) + "\n";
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
        String next() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing token");
            } while (c <= ' ');
            StringBuilder s = new StringBuilder();
            while (c > ' ') {
                s.append((char)c);
                c = read();
            }
            return s.toString();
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
