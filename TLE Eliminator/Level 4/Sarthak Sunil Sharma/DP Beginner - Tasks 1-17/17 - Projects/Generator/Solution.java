import java.io.*;
import java.util.*;

public class Solution {
    static long maximumReward(int[][] projects) {
        Arrays.sort(projects, (a, b) -> Integer.compare(a[1], b[1]));
        int n = projects.length;
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; i++) {
            int start = projects[i][0], reward = projects[i][2];

            // First position in the previous projects with end >= start.
            int left = 0, right = i;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (projects[mid][1] < start) left = mid + 1;
                else right = mid;
            }

            dp[i + 1] = Math.max(dp[i], dp[left] + reward);
        }
        return dp[n];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        int[][] projects = new int[n][3];
        for (int i = 0; i < n; i++) {
            projects[i][0] = fs.nextInt();
            projects[i][1] = fs.nextInt();
            projects[i][2] = fs.nextInt();
        }
        return maximumReward(projects) + "\n";
    }

    public static void main(String[] args) throws Exception {
        System.out.print(solve(new FastScanner(System.in)));
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        FastScanner(InputStream in) { this.in = in; }
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }
        String next() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing token");
            } while (c <= ' ');
            StringBuilder s = new StringBuilder();
            while (c > ' ') {
                s.append((char)c);
                c = read();
            }
            return s.toString();
        }
        int nextInt() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing integer");
            } while (c <= ' ');
            int n = 0;
            while (c >= '0' && c <= '9') {
                n = n * 10 + c - '0';
                c = read();
            }
            return n;
        }
    }
}
