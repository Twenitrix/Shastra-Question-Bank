import java.io.*;
import java.util.*;

public class Solution {
    static long maximumScore(int[] a, int k, int z) {
        long[] right = new long[z + 1], left = new long[z + 1];
        long[] nextRight = new long[z + 1], nextLeft = new long[z + 1];
        Arrays.fill(right, -1);
        Arrays.fill(left, -1);
        right[0] = a[0];

        for (int s = 0; s < k; s++) {
            Arrays.fill(nextRight, -1);
            Arrays.fill(nextLeft, -1);
            for (int l = 0; l <= z; l++) {
                int pos = s - 2 * l;
                long best = Math.max(right[l], left[l]);
                if (best < 0 || pos < 0 || pos >= a.length) continue;

                if (pos + 1 < a.length) {
                    nextRight[l] = Math.max(nextRight[l], best + a[pos + 1]);
                }
                if (right[l] >= 0 && l < z && pos > 0) {
                    nextLeft[l + 1] = Math.max(nextLeft[l + 1],
                            right[l] + a[pos - 1]);
                }
            }
            long[] temp = right;
            right = nextRight;
            nextRight = temp;
            temp = left;
            left = nextLeft;
            nextLeft = temp;
        }

        long answer = 0;
        for (int l = 0; l <= z; l++) {
            answer = Math.max(answer, Math.max(right[l], left[l]));
        }
        return answer;
    }

    static String solve(FastScanner fs) throws IOException {
        int t = fs.nextInt();
        StringBuilder out = new StringBuilder();
        for (int q = 0; q < t; q++) {
            int n = fs.nextInt(), k = fs.nextInt(), z = fs.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = fs.nextInt();
            out.append(maximumScore(a, k, z)).append('\n');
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
