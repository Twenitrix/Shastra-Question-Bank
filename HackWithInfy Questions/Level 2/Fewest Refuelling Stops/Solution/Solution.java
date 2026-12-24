import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.PriorityQueue;

public class Solution {

    public int minRefuelStops(long target, long startFuel, long[][] stations) {
        PriorityQueue<Long> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long reach = startFuel;
        int stops = 0;
        int n = stations.length;

        for (int i = 0; i <= n; i++) {
            long pos = (i < n) ? stations[i][0] : target;
            while (reach < pos) {
                if (maxHeap.isEmpty()) {
                    return -1;
                }
                reach += maxHeap.poll();
                stops++;
            }
            if (i < n) {
                maxHeap.offer(stations[i][1]);
            }
        }

        return stops;
    }

    private static final class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 14];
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

        long nextLong() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= ' ') c = readByte();
            if (c < 0) return 0;
            long res = 0;
            while (c >= '0' && c <= '9') {
                res = res * 10 + (c - '0');
                c = readByte();
            }
            return res;
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        long t = fs.nextLong();
        if (t <= 0) return;
        long f = fs.nextLong();
        int n = (int) fs.nextLong();

        long[][] stations = new long[n][2];
        for (int i = 0; i < n; i++) {
            stations[i][0] = fs.nextLong();
            stations[i][1] = fs.nextLong();
        }

        System.out.println(new Solution().minRefuelStops(t, f, stations));
    }
}
