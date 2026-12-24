import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.Arrays;

public class Solution {
    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        if (!fs.hasNext()) return;

        int n = fs.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = fs.nextInt();
        }

        int[] sorted = sortByFrequency(a);
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out, 1 << 16));
        StringBuilder sb = new StringBuilder(1 << 14);
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(' ');
            sb.append(sorted[i]);
            if (sb.length() >= (1 << 13)) {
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

    private static int[] sortByFrequency(int[] a) {
        int n = a.length;
        shuffleInts(a, n);
        Arrays.sort(a);

        long[] keys = new long[n];
        int unique = 0;
        int i = 0;
        while (i < n) {
            int val = a[i];
            int j = i + 1;
            while (j < n && a[j] == val) {
                j++;
            }
            int freq = j - i;
            keys[unique++] = ((long) (n - freq) << 32) | (val & 0xFFFFFFFFL);
            i = j;
        }

        shuffleLongs(keys, unique);
        Arrays.sort(keys, 0, unique);

        int[] res = new int[n];
        int pos = 0;
        for (int k = 0; k < unique; k++) {
            long key = keys[k];
            int freq = n - (int) (key >>> 32);
            int val = (int) key;
            for (int c = 0; c < freq; c++) {
                res[pos++] = val;
            }
        }
        return res;
    }

    private static void shuffleInts(int[] arr, int len) {
        long seed = 0x9E3779B97F4A7C15L ^ len;
        for (int i = len - 1; i > 0; i--) {
            seed ^= seed << 13;
            seed ^= seed >>> 7;
            seed ^= seed << 17;
            int j = (int) ((seed & 0x7FFFFFFFL) % (i + 1));
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

    private static void shuffleLongs(long[] arr, int len) {
        long seed = 0xD1B54A32D192ED03L ^ len;
        for (int i = len - 1; i > 0; i--) {
            seed ^= seed << 13;
            seed ^= seed >>> 7;
            seed ^= seed << 17;
            int j = (int) ((seed & 0x7FFFFFFFL) % (i + 1));
            long tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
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
