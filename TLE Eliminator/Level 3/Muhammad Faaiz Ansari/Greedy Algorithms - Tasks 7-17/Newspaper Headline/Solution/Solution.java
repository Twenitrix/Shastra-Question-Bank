import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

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

        byte[] nextBytes() throws IOException {
            int c = readByte();
            while (c != -1 && c <= 32) {
                c = readByte();
            }
            if (c == -1) {
                return null;
            }
            byte[] out = new byte[64];
            int size = 0;
            while (c > 32) {
                if (size == out.length) {
                    out = Arrays.copyOf(out, out.length << 1);
                }
                out[size++] = (byte) c;
                c = readByte();
            }
            return Arrays.copyOf(out, size);
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(System.out);

        byte[] s1 = fs.nextBytes();
        byte[] s2 = fs.nextBytes();
        if (s1 == null || s2 == null) {
            out.flush();
            return;
        }

        int n1 = s1.length;
        int[][] next = new int[n1 + 1][26];
        Arrays.fill(next[n1], -1);
        for (int i = n1 - 1; i >= 0; i--) {
            System.arraycopy(next[i + 1], 0, next[i], 0, 26);
            next[i][s1[i] - 'a'] = i;
        }

        for (int i = 0; i < s2.length; i++) {
            if (next[0][s2[i] - 'a'] == -1) {
                out.println(-1);
                out.flush();
                return;
            }
        }

        int copies = 1;
        int pos = 0;
        for (int i = 0; i < s2.length; i++) {
            int c = s2[i] - 'a';
            if (next[pos][c] == -1) {
                copies++;
                pos = 0;
            }
            pos = next[pos][c] + 1;
        }

        out.println(copies);
        out.flush();
    }
}
