import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

public class Solution {
    private static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        if (!fs.hasNext()) return;

        int q = fs.nextInt();
        int[] queries = new int[q];
        int maxN = 0;
        for (int i = 0; i < q; i++) {
            int n = fs.nextInt();
            queries[i] = n;
            if (n > maxN) {
                maxN = n;
            }
        }

        int[] dp = buildDp(maxN);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 16));
        StringBuilder sb = new StringBuilder(1 << 14);
        for (int i = 0; i < q; i++) {
            sb.append(dp[queries[i]]).append('\n');
            if (sb.length() >= (1 << 13)) {
                out.print(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            out.print(sb.toString());
        }
        out.flush();
    }

    private static int[] buildDp(int maxN) {
        int size = Math.max(3, maxN + 1);
        int[] dp = new int[size];
        dp[0] = 1;
        dp[1] = 1;
        dp[2] = 2;
        for (int i = 3; i <= maxN; i++) {
            long sum = (long) dp[i - 1] + dp[i - 2] + dp[i - 3];
            dp[i] = (int) (sum % MOD);
        }
        return dp;
    }

    static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int read() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) return -1;
            }
            return buffer[head++] & 0xFF;
        }

        boolean hasNext() throws IOException {
            int c = read();
            while (c != -1 && c <= ' ') {
                c = read();
            }
            if (c == -1) return false;
            head--;
            return true;
        }

        int nextInt() throws IOException {
            int c = read();
            while (c != -1 && c <= ' ') {
                c = read();
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }
            int res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = read();
            }
            return res * sign;
        }
    }
}
