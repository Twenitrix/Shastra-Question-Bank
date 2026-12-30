import java.io.*;
import java.util.*;

public class Solution {
    static int maximumValue(int[] weights, int[] values, int capacity) {
        int totalValue = 0;
        for (int v : values) totalValue += v;

        long inf = Long.MAX_VALUE / 4;
        long[] dp = new long[totalValue + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;

        int processedValue = 0;
        for (int i = 0; i < weights.length; i++) {
            int w = weights[i], v = values[i];
            processedValue += v;
            for (int s = processedValue; s >= v; s--) {
                if (dp[s - v] != inf) {
                    dp[s] = Math.min(dp[s], dp[s - v] + w);
                }
            }
        }

        for (int s = totalValue; s >= 0; s--) {
            if (dp[s] <= capacity) return s;
        }
        return 0;
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), capacity = fs.nextInt();
        int[] weights = new int[n], values = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = fs.nextInt();
            values[i] = fs.nextInt();
        }
        return maximumValue(weights, values, capacity) + "\n";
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
