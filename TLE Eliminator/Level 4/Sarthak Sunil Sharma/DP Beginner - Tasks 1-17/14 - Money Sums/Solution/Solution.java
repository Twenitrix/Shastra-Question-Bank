import java.io.*;
import java.util.*;

public class Solution {
    static String reachableSums(int[] coins) {
        int total = 0;
        for (int c : coins) total += c;

        boolean[] possible = new boolean[total + 1];
        possible[0] = true;
        int processed = 0;
        for (int c : coins) {
            processed += c;
            for (int s = processed; s >= c; s--) {
                if (possible[s - c]) possible[s] = true;
            }
        }

        int count = 0;
        for (int s = 1; s <= total; s++) {
            if (possible[s]) count++;
        }

        StringBuilder out = new StringBuilder().append(count).append('\n');
        boolean first = true;
        for (int s = 1; s <= total; s++) {
            if (possible[s]) {
                if (!first) out.append(' ');
                out.append(s);
                first = false;
            }
        }
        return out.append('\n').toString();
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) coins[i] = fs.nextInt();
        return reachableSums(coins);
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
