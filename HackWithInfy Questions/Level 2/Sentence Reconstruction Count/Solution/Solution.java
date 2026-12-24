import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;

public class Solution {

    private static final int MOD = 1_000_000_007;

    public int countReconstructions(String s, String[] words) {
        int totalLen = 1;
        for (String w : words) {
            totalLen += w.length();
        }

        int[][] next = new int[totalLen][26];
        int[] fail = new int[totalLen];
        int[] exit = new int[totalLen];
        int[] wordLen = new int[totalLen];
        int nodeCount = 1;

        for (String w : words) {
            int curr = 0;
            for (int i = 0; i < w.length(); i++) {
                int c = w.charAt(i) - 'a';
                if (next[curr][c] == 0) {
                    next[curr][c] = nodeCount++;
                }
                curr = next[curr][c];
            }
            wordLen[curr] = w.length();
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int c = 0; c < 26; c++) {
            int v = next[0][c];
            if (v != 0) {
                fail[v] = 0;
                q.offer(v);
            }
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int c = 0; c < 26; c++) {
                int v = next[u][c];
                if (v != 0) {
                    int f = next[fail[u]][c];
                    fail[v] = f;
                    exit[v] = (wordLen[f] > 0) ? f : exit[f];
                    q.offer(v);
                } else {
                    next[u][c] = next[fail[u]][c];
                }
            }
        }

        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;

        int state = 0;
        for (int i = 1; i <= n; i++) {
            state = next[state][s.charAt(i - 1) - 'a'];
            long ways = 0;
            for (int u = (wordLen[state] > 0) ? state : exit[state]; u != 0; u = exit[u]) {
                ways += dp[i - wordLen[u]];
            }
            dp[i] = (int) (ways % MOD);
        }

        return dp[n];
    }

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
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        String nextToken() throws IOException {
            int c = readByte();
            while (c >= 0 && c <= ' ') {
                c = readByte();
            }
            if (c < 0) return null;
            StringBuilder sb = new StringBuilder();
            while (c > ' ') {
                sb.append((char) c);
                c = readByte();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            String tok = nextToken();
            return tok == null ? 0 : Integer.parseInt(tok);
        }
    }

    public static void main(String[] args) throws IOException {
        FastScanner fs = new FastScanner(System.in);
        String s = fs.nextToken();
        if (s == null) return;
        int n = fs.nextInt();
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = fs.nextToken();
        }
        System.out.println(new Solution().countReconstructions(s, words));
    }
}
