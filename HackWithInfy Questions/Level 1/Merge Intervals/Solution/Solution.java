import java.io.BufferedOutputStream;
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

        int nextInt() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= 32) {
                c = readByte();
            }
            if (c < 0) {
                return 0;
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            } else if (c == '+') {
                c = readByte();
            }
            int val = 0;
            while (c > 32) {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        int n = fs.nextInt();
        long[] packed = new long[n];
        for (int i = 0; i < n; i++) {
            int l = fs.nextInt();
            int r = fs.nextInt();
            packed[i] = ((long) l << 32) | (r & 0xFFFFFFFFL);
        }

        Arrays.sort(packed);

        int curL = (int) (packed[0] >>> 32);
        int curR = (int) packed[0];
        int cnt = 0;

        for (int i = 1; i < n; i++) {
            int l = (int) (packed[i] >>> 32);
            int r = (int) packed[i];
            if (l <= curR) {
                if (r > curR) {
                    curR = r;
                }
            } else {
                packed[cnt++] = ((long) curL << 32) | (curR & 0xFFFFFFFFL);
                curL = l;
                curR = r;
            }
        }
        packed[cnt++] = ((long) curL << 32) | (curR & 0xFFFFFFFFL);

        out.println(cnt);
        for (int i = 0; i < cnt; i++) {
            int l = (int) (packed[i] >>> 32);
            int r = (int) packed[i];
            out.print(l);
            out.print(' ');
            out.println(r);
        }
        out.flush();
    }
}
