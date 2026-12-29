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
            while (c != -1 && c <= 32) {
                c = readByte();
            }
            if (c == -1) {
                return 0;
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }
            int val = 0;
            while (c > 32) {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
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

        int t = fs.nextInt();
        for (int tc = 0; tc < t; tc++) {
            int q = fs.nextInt();
            long lenS = 1L;
            long lenT = 1L;
            boolean otherS = false;
            boolean otherT = false;

            for (int i = 0; i < q; i++) {
                int d = fs.nextInt();
                int k = fs.nextInt();
                byte[] x = fs.nextBytes();
                if (x == null) {
                    break;
                }
                boolean hasOther = false;
                for (int j = 0; j < x.length; j++) {
                    if (x[j] != 'a') {
                        hasOther = true;
                        break;
                    }
                }
                long addLen = (long) k * x.length;
                if (d == 1) {
                    lenS += addLen;
                    if (hasOther) {
                        otherS = true;
                    }
                } else {
                    lenT += addLen;
                    if (hasOther) {
                        otherT = true;
                    }
                }

                if (otherT || (!otherS && lenS < lenT)) {
                    out.println("YES");
                } else {
                    out.println("NO");
                }
            }
        }
        out.flush();
    }
}
