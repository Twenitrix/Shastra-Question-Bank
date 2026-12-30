import java.io.*;
import java.util.*;

public class Solution {
    static final int MOD = 1000000007;

    static int count(int n) {
        int[] recent = new int[6];
        recent[0] = 1;
        int window = 1;
        int answer = 1;

        for (int s = 1; s <= n; s++) {
            answer = window;
            int slot = s % 6;
            int old = recent[slot];
            recent[slot] = answer;

            window += answer;
            if (window >= MOD) window -= MOD;
            window -= old;
            if (window < 0) window += MOD;
        }
        return answer;
    }

    static String solve(FastScanner fs) throws IOException {
        return count(fs.nextInt()) + "\n";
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
