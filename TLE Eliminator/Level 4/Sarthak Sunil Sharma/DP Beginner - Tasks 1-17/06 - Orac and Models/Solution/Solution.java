import java.io.*;
import java.util.*;

public class Solution {
    static int maximum(int[] sizes) {
        int n = sizes.length - 1;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 1);
        int answer = 1;

        for (int i = 1; i <= n; i++) {
            answer = Math.max(answer, dp[i]);
            for (int j = 2 * i; j <= n; j += i) {
                if (sizes[i] < sizes[j]) {
                    dp[j] = Math.max(dp[j], dp[i] + 1);
                }
            }
        }
        return answer;
    }

    static String solve(FastScanner fs) throws IOException {
        int t = fs.nextInt();
        StringBuilder out = new StringBuilder();
        for (int q = 0; q < t; q++) {
            int n = fs.nextInt();
            int[] sizes = new int[n + 1];
            for (int i = 1; i <= n; i++) sizes[i] = fs.nextInt();
            out.append(maximum(sizes)).append('\n');
        }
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
