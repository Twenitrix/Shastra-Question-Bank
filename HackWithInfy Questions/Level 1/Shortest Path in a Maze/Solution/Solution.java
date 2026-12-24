import java.io.BufferedOutputStream;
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

        int nextInt() throws IOException {
            int c = readByte();
            while (c <= ' ') {
                if (c == -1) {
                    return -1;
                }
                c = readByte();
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

        void readGridRow(byte[] grid, int offset, int m) throws IOException {
            int c = readByte();
            while (c <= ' ') {
                if (c == -1) {
                    return;
                }
                c = readByte();
            }
            grid[offset] = (byte) c;
            for (int j = 1; j < m; j++) {
                grid[offset + j] = (byte) readByte();
            }
        }
    }

    private static int solve(int n, int m, byte[] grid) {
        int total = n * m;
        int target = total - 1;
        if (grid[0] == '1' || grid[target] == '1') {
            return -1;
        }
        if (target == 0) {
            return 0;
        }

        int[] queue = new int[total];
        int[] dist = new int[total];
        int head = 0;
        int tail = 0;

        grid[0] = '1';
        dist[0] = 0;
        queue[tail++] = 0;

        while (head < tail) {
            int cur = queue[head++];
            int nextDist = dist[cur] + 1;
            int r = cur / m;
            int c = cur - r * m;

            if (r > 0) {
                int next = cur - m;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
            if (r + 1 < n) {
                int next = cur + m;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
            if (c > 0) {
                int next = cur - 1;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
            if (c + 1 < m) {
                int next = cur + 1;
                if (grid[next] == '0') {
                    if (next == target) {
                        return nextDist;
                    }
                    grid[next] = '1';
                    dist[next] = nextDist;
                    queue[tail++] = next;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        int n = fs.nextInt();
        if (n == -1) {
            return;
        }
        int m = fs.nextInt();
        byte[] grid = new byte[n * m];
        for (int r = 0; r < n; r++) {
            fs.readGridRow(grid, r * m, m);
        }

        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        out.println(solve(n, m, grid));
        out.flush();
    }
}
