import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    static final class FastScanner {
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

        String next() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            while (c != -1 && c > ' ') {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                throw new IOException("Unexpected EOF");
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }

        long nextLong() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                throw new IOException("Unexpected EOF");
            }
            long sign = 1L;
            if (c == '-') {
                sign = -1L;
                c = readByte();
            }
            long val = 0L;
            while (c > ' ') {
                val = val * 10L + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        String s = fs.next();
        if (s == null) {
            out.flush();
            return;
        }

        int n = s.length();
        int[] end0 = new int[n];
        int sz0 = 0;
        int[] end1 = new int[n];
        int sz1 = 0;
        int[] head = new int[n];
        int[] tail = new int[n];
        int[] len = new int[n];
        int[] nxt = new int[n + 1];
        int numSeq = 0;

        for (int i = 1; i <= n; i++) {
            char c = s.charAt(i - 1);
            if (c == '0') {
                if (sz1 > 0) {
                    int id = end1[--sz1];
                    nxt[tail[id]] = i;
                    tail[id] = i;
                    len[id]++;
                    end0[sz0++] = id;
                } else {
                    int id = numSeq++;
                    head[id] = i;
                    tail[id] = i;
                    len[id] = 1;
                    end0[sz0++] = id;
                }
            } else {
                if (sz0 == 0) {
                    out.println(-1);
                    out.flush();
                    return;
                }
                int id = end0[--sz0];
                nxt[tail[id]] = i;
                tail[id] = i;
                len[id]++;
                end1[sz1++] = id;
            }
        }

        if (sz1 > 0) {
            out.println(-1);
            out.flush();
            return;
        }

        out.println(numSeq);
        for (int id = 0; id < numSeq; id++) {
            out.print(len[id]);
            int cur = head[id];
            while (cur != 0) {
                out.print(' ');
                out.print(cur);
                cur = nxt[cur];
            }
            out.println();
        }
        out.flush();
    }
}
