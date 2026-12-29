import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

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

        String next() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= 32) {
                c = readByte();
            }
            if (c < 0) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            while (c > 32) {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            String tok = next();
            if (tok == null) {
                throw new IOException("Unexpected EOF");
            }
            return Integer.parseInt(tok);
        }
    }

    private static int simulate(int n, int startH, int startType, int[] t, int[] h, int[] m) {
        boolean[] used = new boolean[n];
        int curH = startH;
        int curType = startType;
        int eaten = 0;

        while (true) {
            int bestIdx = -1;
            int bestMass = -1;
            for (int i = 0; i < n; i++) {
                if (!used[i] && t[i] == curType && h[i] <= curH) {
                    if (m[i] > bestMass) {
                        bestMass = m[i];
                        bestIdx = i;
                    }
                }
            }
            if (bestIdx == -1) {
                break;
            }
            used[bestIdx] = true;
            curH += bestMass;
            curType ^= 1;
            eaten++;
        }

        return eaten;
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        String first = fs.next();
        if (first == null) {
            return;
        }
        int n = Integer.parseInt(first);
        int x = fs.nextInt();

        int[] t = new int[n];
        int[] h = new int[n];
        int[] m = new int[n];
        for (int i = 0; i < n; i++) {
            t[i] = fs.nextInt();
            h[i] = fs.nextInt();
            m[i] = fs.nextInt();
        }

        int ans = Math.max(simulate(n, x, 0, t, h, m), simulate(n, x, 1, t, h, m));

        PrintWriter out = new PrintWriter(System.out);
        out.println(ans);
        out.flush();
    }
}
