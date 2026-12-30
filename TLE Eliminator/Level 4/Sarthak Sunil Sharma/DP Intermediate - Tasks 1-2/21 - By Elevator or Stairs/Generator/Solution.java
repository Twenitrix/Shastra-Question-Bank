import java.io.*;
import java.util.*;

public class Solution {
    static String minimumTimes(int[] stairs, int[] elevator, int c) {
        long outside = 0, inside = c;
        StringBuilder out = new StringBuilder("0");

        for (int i = 0; i < stairs.length; i++) {
            long nextOutside = Math.min(outside, inside) + stairs[i];
            long nextInside = Math.min(inside, outside + c) + elevator[i];
            outside = nextOutside;
            inside = nextInside;
            out.append(' ').append(Math.min(outside, inside));
        }
        return out.append('\n').toString();
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), c = fs.nextInt();
        int[] stairs = new int[n - 1], elevator = new int[n - 1];
        for (int i = 0; i < n - 1; i++) stairs[i] = fs.nextInt();
        for (int i = 0; i < n - 1; i++) elevator[i] = fs.nextInt();
        return minimumTimes(stairs, elevator, c);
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
