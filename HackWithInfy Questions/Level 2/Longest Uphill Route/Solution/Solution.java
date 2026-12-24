import java.io.IOException;
import java.io.InputStream;

public class Solution {

    public int longestIncreasingPath(int n, int m, int[] alt) {
        int total = n * m;
        byte[] indeg = new byte[total];
        int[] queue = new int[total];
        int tail = 0;

        for (int r = 0; r < n; r++) {
            int rowBase = r * m;
            for (int c = 0; c < m; c++) {
                int idx = rowBase + c;
                int v = alt[idx];
                byte deg = 0;
                if (r > 0 && alt[idx - m] < v) deg++;
                if (r + 1 < n && alt[idx + m] < v) deg++;
                if (c > 0 && alt[idx - 1] < v) deg++;
                if (c + 1 < m && alt[idx + 1] < v) deg++;
                indeg[idx] = deg;
                if (deg == 0) {
                    queue[tail++] = idx;
                }
            }
        }

        int head = 0;
        int layers = 0;
        while (head < tail) {
            int levelEnd = tail;
            layers++;
            while (head < levelEnd) {
                int u = queue[head++];
                int r = u / m;
                int c = u - r * m;
                int v = alt[u];

                if (r > 0 && alt[u - m] > v && --indeg[u - m] == 0) queue[tail++] = u - m;
                if (r + 1 < n && alt[u + m] > v && --indeg[u + m] == 0) queue[tail++] = u + m;
                if (c > 0 && alt[u - 1] > v && --indeg[u - 1] == 0) queue[tail++] = u - 1;
                if (c + 1 < m && alt[u + 1] > v && --indeg[u + 1] == 0) queue[tail++] = u + 1;
            }
        }

        return layers;
    }

    private static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        int nextInt() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= ' ') c = readByte();
            if (c < 0) return 0;
            int res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        int m = fs.nextInt();
        if (n <= 0 || m <= 0) return;

        int total = n * m;
        int[] alt = new int[total];
        for (int i = 0; i < total; i++) {
            alt[i] = fs.nextInt();
        }

        System.out.println(new Solution().longestIncreasingPath(n, m, alt));
    }
}
