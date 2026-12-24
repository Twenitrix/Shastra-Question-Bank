import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Solution {

    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public int shortestPath(char[][] grid, int k) {
        int n = grid.length;
        int m = grid[0].length;
        if (n == 1 && m == 1) {
            return 0;
        }
        if (k >= n + m - 3) {
            return n + m - 2;
        }

        int[][] bestRem = new int[n][m];
        for (int[] row : bestRem) {
            Arrays.fill(row, -1);
        }
        bestRem[0][0] = k;

        int cap = n * m * (k + 2);
        int[] queue = new int[cap];
        int head = 0, tail = 0;
        queue[tail++] = (k << 12);

        int steps = 0;
        while (head < tail) {
            int levelEnd = tail;
            steps++;
            while (head < levelEnd) {
                int state = queue[head++];
                int rem = state >> 12;
                int r = (state >> 6) & 63;
                int c = state & 63;

                for (int d = 0; d < 4; d++) {
                    int nr = r + DR[d];
                    int nc = c + DC[d];
                    if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                    if (nr == n - 1 && nc == m - 1) return steps;

                    int nRem = rem - (grid[nr][nc] == '1' ? 1 : 0);
                    if (nRem >= 0 && nRem > bestRem[nr][nc]) {
                        bestRem[nr][nc] = nRem;
                        queue[tail++] = (nRem << 12) | (nr << 6) | nc;
                    }
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        while (line != null && line.trim().isEmpty()) line = br.readLine();
        if (line == null) return;

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        char[][] grid = new char[n][];
        for (int i = 0; i < n; i++) {
            String row = br.readLine();
            while (row != null && row.trim().isEmpty()) row = br.readLine();
            grid[i] = (row == null ? "" : row.trim()).toCharArray();
        }

        System.out.println(new Solution().shortestPath(grid, k));
    }
}
