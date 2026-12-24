import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

public class Solution {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 16));

        if (!fs.hasNext()) {
            out.flush();
            return;
        }

        int n = fs.nextInt();
        int k = fs.nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextInt();
        }

        int[] sorted = a.clone();
        long seed = 0x9E3779B97F4A7C15L;
        for (int i = n - 1; i > 0; i--) {
            seed += 0x9E3779B97F4A7C15L;
            long z = seed;
            z = (z ^ (z >>> 30)) * 0xBF58476D1CE4E5B9L;
            z = (z ^ (z >>> 27)) * 0x94D049BB133111EBL;
            z ^= (z >>> 31);
            int j = (int) ((z >>> 1) % (i + 1));
            int tmp = sorted[i];
            sorted[i] = sorted[j];
            sorted[j] = tmp;
        }
        Arrays.sort(sorted);

        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }

        for (int i = 0; i < n; i++) {
            a[i] = Arrays.binarySearch(sorted, 0, m, a[i]);
        }

        int[] freq = new int[m];
        int distinct = 0;
        for (int i = 0; i < k; i++) {
            if (freq[a[i]]++ == 0) {
                distinct++;
            }
        }

        StringBuilder sb = new StringBuilder(1 << 15);
        sb.append(distinct);

        for (int i = k; i < n; i++) {
            int outId = a[i - k];
            if (--freq[outId] == 0) {
                distinct--;
            }
            int inId = a[i];
            if (freq[inId]++ == 0) {
                distinct++;
            }
            sb.append(' ').append(distinct);
            if (sb.length() >= (1 << 14)) {
                out.print(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) {
            out.print(sb.toString());
        }
        out.println();
        out.flush();
    }

    static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int head = 0;
        private int tail = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (head >= tail) {
                head = 0;
                tail = in.read(buffer, 0, buffer.length);
                if (tail <= 0) {
                    return -1;
                }
            }
            return buffer[head++] & 0xFF;
        }

        boolean hasNext() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return false;
            }
            head--;
            return true;
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c != -1 && c <= ' ') {
                c = readByte();
            }
            if (c == -1) {
                return 0;
            }
            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            } else if (c == '+') {
                c = readByte();
            }
            int res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res * sign;
        }
    }
}
