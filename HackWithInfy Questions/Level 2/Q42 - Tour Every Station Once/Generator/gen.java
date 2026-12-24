// Tour Every Station Once - Generator/gen.java
import java.io.*;
import java.util.*;

public class gen {
    static final long MOD = 1_000_000_007L;
    public static void main(String[] args) throws IOException {
        String baseDir = new File("../Testcases").exists() || new File("../Problem.md").exists() ? "../Testcases" : "Testcases";
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        inputDir.mkdirs();
        outputDir.mkdirs();

        List<String> cases = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        Random rand = new Random(202617);

        // 00-02 PDF samples
        add(cases, seen, 3, new int[][]{{1,2},{2,3},{1,3}});
        add(cases, seen, 3, new int[][]{{1,2},{2,3},{3,1},{1,3}});
        add(cases, seen, 1, new int[0][0]);

        // Edge cases
        add(cases, seen, 2, new int[0][0]);
        add(cases, seen, 2, new int[][]{{1,2},{2,1}});
        add(cases, seen, 5, completeDir(5));
        add(cases, seen, 16, new int[0][0]);
        add(cases, seen, 16, completeDir(16)); // 16! mod 10^9+7

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(7);
            add(cases, seen, n, randDir(n, 0.4 + rand.nextDouble() * 0.5, rand));
        }
        while (cases.size() < 90) {
            int n = 9 + rand.nextInt(7);
            add(cases, seen, n, randDir(n, 0.35 + rand.nextDouble() * 0.4, rand));
        }
        // Max cases N = 16
        while (cases.size() < 100) {
            double p = 0.25 + rand.nextDouble() * 0.65;
            add(cases, seen, 16, randDir(16, p, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveAlt(cases.get(i)));
            }
        }
        System.out.println("Q42 generated 100 unique cases!");
    }

    static int[][] completeDir(int n) {
        int[][] e = new int[n * (n - 1)][2];
        int idx = 0;
        for (int i = 1; i <= n; i++) for (int j = 1; j <= n; j++) if (i != j) { e[idx][0] = i; e[idx][1] = j; idx++; }
        return e;
    }

    static int[][] randDir(int n, double p, Random rand) {
        List<int[]> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) for (int j = 1; j <= n; j++) if (i != j && rand.nextDouble() < p) list.add(new int[]{i, j});
        return list.toArray(new int[0][]);
    }

    static void add(List<String> cases, Set<String> seen, int n, int[][] e) {
        StringBuilder sb = new StringBuilder();
        sb.append(n).append(' ').append(e.length).append('\n');
        for (int[] row : e) sb.append(row[0]).append(' ').append(row[1]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // DFS backtracking for small N <= 8, DP over incoming edges for larger N
    static long solveAlt(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), m = sc.nextInt();
        boolean[][] g = new boolean[n][n];
        int[] inMask = new int[n];
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt() - 1, v = sc.nextInt() - 1;
            g[u][v] = true;
            inMask[v] |= (1 << u);
        }
        if (n <= 8) {
            return dfsCount(0, 0, -1, n, g);
        }
        int full = 1 << n;
        long[][] dp = new long[full][n];
        for (int u = 0; u < n; u++) dp[1 << u][u] = 1;
        for (int mask = 1; mask < full; mask++) {
            for (int v = 0; v < n; v++) {
                if ((mask & (1 << v)) == 0 || Integer.bitCount(mask) == 1) continue;
                int prevMask = mask ^ (1 << v);
                int cands = inMask[v] & prevMask;
                long sum = 0;
                while (cands != 0) {
                    int b = cands & -cands;
                    sum += dp[prevMask][Integer.numberOfTrailingZeros(b)];
                    cands ^= b;
                }
                dp[mask][v] = sum % MOD;
            }
        }
        long ans = 0;
        for (int u = 0; u < n; u++) ans = (ans + dp[full - 1][u]) % MOD;
        return ans;
    }

    static long dfsCount(int mask, int cnt, int last, int n, boolean[][] g) {
        if (cnt == n) return 1;
        long res = 0;
        for (int nxt = 0; nxt < n; nxt++) {
            if ((mask & (1 << nxt)) == 0 && (last == -1 || g[last][nxt])) {
                res += dfsCount(mask | (1 << nxt), cnt + 1, nxt, n, g);
            }
        }
        return res;
    }
}
