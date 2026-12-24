// Pairs at Exact Distance - Generator/gen.java
import java.io.*;
import java.util.*;

public class gen {
    public static void main(String[] args) throws IOException {
        String baseDir = new File("../Testcases").exists() || new File("../Problem.md").exists() ? "../Testcases" : "Testcases";
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        inputDir.mkdirs();
        outputDir.mkdirs();

        List<String> cases = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        Random rand = new Random(202605);

        // 00-02 PDF samples
        add(cases, seen, 5, 2, new int[][]{{1,2},{1,3},{2,4},{2,5}});
        add(cases, seen, 4, 1, new int[][]{{1,2},{2,3},{3,4}});
        add(cases, seen, 3, 5, new int[][]{{1,2},{2,3}});

        // Edge cases
        add(cases, seen, 1, 1, new int[0][0]);
        add(cases, seen, 2, 1, new int[][]{{1,2}});
        add(cases, seen, 2, 2, new int[][]{{1,2}});
        add(cases, seen, 10, 2, starTree(10));
        add(cases, seen, 10, 9, pathTree(10));
        add(cases, seen, 15, 3, binaryTree(15));

        while (cases.size() < 60) {
            int n = 3 + rand.nextInt(40);
            int k = 1 + rand.nextInt(Math.min(500, n + 3));
            add(cases, seen, n, k, randomTree(n, rand));
        }
        while (cases.size() < 90) {
            int n = 200 + rand.nextInt(2000);
            int k = 1 + rand.nextInt(500);
            add(cases, seen, n, k, randomTree(n, rand));
        }
        // Max cases N = 50,000, K up to 500
        add(cases, seen, 50000, 500, pathTree(50000));
        add(cases, seen, 50000, 2, starTree(50000));
        add(cases, seen, 50000, 1, binaryTree(50000));
        add(cases, seen, 50000, 500, binaryTree(50000));
        while (cases.size() < 100) {
            int k = (cases.size() % 2 == 0) ? 500 : 1 + rand.nextInt(500);
            add(cases, seen, 50000, k, randomTree(50000, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveTreeDP(cases.get(i)));
            }
        }
        System.out.println("Q30 generated 100 unique cases!");
    }

    static int[][] pathTree(int n) {
        int[][] e = new int[n - 1][2];
        for (int i = 1; i < n; i++) { e[i - 1][0] = i; e[i - 1][1] = i + 1; }
        return e;
    }

    static int[][] starTree(int n) {
        int[][] e = new int[n - 1][2];
        for (int i = 2; i <= n; i++) { e[i - 2][0] = 1; e[i - 2][1] = i; }
        return e;
    }

    static int[][] binaryTree(int n) {
        int[][] e = new int[n - 1][2];
        for (int i = 2; i <= n; i++) { e[i - 2][0] = i / 2; e[i - 2][1] = i; }
        return e;
    }

    static int[][] randomTree(int n, Random rand) {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) perm[i] = i + 1;
        for (int i = n - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int t = perm[i]; perm[i] = perm[j]; perm[j] = t;
        }
        int[][] e = new int[n - 1][2];
        for (int i = 1; i < n; i++) { e[i - 1][0] = perm[rand.nextInt(i)]; e[i - 1][1] = perm[i]; }
        return e;
    }

    static void add(List<String> cases, Set<String> seen, int n, int k, int[][] edges) {
        StringBuilder sb = new StringBuilder();
        sb.append(n).append(' ').append(k).append('\n');
        for (int[] e : edges) sb.append(e[0]).append(' ').append(e[1]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: O(NK) tree DP (plus BFS cross-check for N <= 80)
    static long solveTreeDP(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), k = sc.nextInt();
        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            adj[u].add(v); adj[v].add(u);
        }
        if (n <= 80) {
            long ans = 0;
            int[] d = new int[n + 1];
            ArrayDeque<Integer> q = new ArrayDeque<>();
            for (int s = 1; s <= n; s++) {
                Arrays.fill(d, -1); d[s] = 0; q.clear(); q.add(s);
                while (!q.isEmpty()) {
                    int u = q.poll();
                    if (d[u] == k && u > s) ans++;
                    if (d[u] < k) {
                        for (int v : adj[u]) if (d[v] == -1) { d[v] = d[u] + 1; q.add(v); }
                    }
                }
            }
            return ans;
        }
        int[] parent = new int[n + 1], order = new int[n];
        int h = 0, t = 0; order[t++] = 1; parent[1] = -1;
        while (h < t) {
            int u = order[h++];
            for (int v : adj[u]) if (v != parent[u]) { parent[v] = u; order[t++] = v; }
        }
        int[][] dp = new int[n + 1][k + 1];
        for (int i = 1; i <= n; i++) dp[i][0] = 1;
        long ans = 0;
        for (int idx = n - 1; idx >= 1; idx--) {
            int u = order[idx];
            int p = parent[u];
            for (int d = 0; d < k; d++) {
                ans += 1L * dp[u][d] * dp[p][k - 1 - d];
            }
            for (int d = 0; d < k; d++) {
                dp[p][d + 1] += dp[u][d];
            }
        }
        return ans;
    }
}
