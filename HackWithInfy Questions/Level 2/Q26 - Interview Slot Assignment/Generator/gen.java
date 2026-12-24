// Interview Slot Assignment - Generator/gen.java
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
        Random rand = new Random(202601);

        // 00-02: PDF samples
        add(cases, seen, 3, 3, new int[][]{{1,1},{1,2},{2,1},{3,2},{3,3}});
        add(cases, seen, 2, 1, new int[][]{{1,1},{2,1}});
        add(cases, seen, 2, 2, new int[0][0]);

        // Edge cases
        add(cases, seen, 1, 1, new int[][]{{1,1}});
        add(cases, seen, 1, 1, new int[0][0]);
        add(cases, seen, 5, 5, new int[][]{{1,1},{1,1},{1,1},{2,2},{2,2}}); // duplicates
        add(cases, seen, 1, 500, new int[][]{{1,1},{1,250},{1,500}});
        add(cases, seen, 500, 1, new int[][]{{1,1},{250,1},{500,1}});
        add(cases, seen, 10, 10, new int[][]{{1,1},{2,1},{3,1},{4,1}}); // star

        // Hall's violation & chains
        int[][] chain = new int[19][2];
        for (int i = 1; i <= 10; i++) chain[i-1] = new int[]{i, i};
        for (int i = 1; i < 10; i++) chain[10 + i - 1] = new int[]{i, i + 1};
        add(cases, seen, 10, 10, chain);

        // Random small, medium, large, max
        while (cases.size() < 60) {
            int L = 1 + rand.nextInt(25);
            int R = 1 + rand.nextInt(25);
            int M = rand.nextInt(Math.min(120, L * R * 2 + 1));
            add(cases, seen, L, R, randomEdges(L, R, M, rand));
        }
        while (cases.size() < 90) {
            int L = 50 + rand.nextInt(200);
            int R = 50 + rand.nextInt(200);
            int M = rand.nextInt(3000);
            add(cases, seen, L, R, randomEdges(L, R, M, rand));
        }
        // Sparse & dense max cases (L, R = 500, M up to 100000)
        int[] maxMs = {0, 500, 2000, 10000, 25000, 50000, 75000, 99999, 100000, 100000};
        for (int idx = 0; cases.size() < 100; idx++) {
            int M = maxMs[idx % maxMs.length];
            int[][] edges;
            if (idx == 9) {
                // Perfect matching plus random noise
                edges = new int[M][2];
                for (int i = 0; i < 500; i++) edges[i] = new int[]{i + 1, (i + 17) % 500 + 1};
                for (int i = 500; i < M; i++) edges[i] = new int[]{1 + rand.nextInt(500), 1 + rand.nextInt(500)};
            } else {
                edges = randomEdges(500, 500, M, rand);
            }
            add(cases, seen, 500, 500, edges);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveKuhn(cases.get(i)));
            }
        }
        System.out.println("Q26 generated 100 unique cases!");
    }

    static int[][] randomEdges(int L, int R, int M, Random rand) {
        int[][] e = new int[M][2];
        for (int i = 0; i < M; i++) {
            e[i][0] = 1 + rand.nextInt(L);
            e[i][1] = 1 + rand.nextInt(R);
        }
        return e;
    }

    static void add(List<String> cases, Set<String> seen, int L, int R, int[][] edges) {
        StringBuilder sb = new StringBuilder();
        sb.append(L).append(' ').append(R).append(' ').append(edges.length).append('\n');
        for (int[] e : edges) sb.append(e[0]).append(' ').append(e[1]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Kuhn's DFS augmenting path algorithm
    static int solveKuhn(String input) {
        Scanner sc = new Scanner(input);
        int L = sc.nextInt(), R = sc.nextInt(), M = sc.nextInt();
        boolean[][] seen = new boolean[L + 1][R + 1];
        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[L + 1];
        for (int i = 1; i <= L; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < M; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            if (!seen[u][v]) { seen[u][v] = true; adj[u].add(v); }
        }
        int[] matchR = new int[R + 1];
        int[] vis = new int[R + 1];
        int timer = 0, ans = 0;
        for (int u = 1; u <= L; u++) {
            timer++;
            if (kuhn(u, adj, matchR, vis, timer)) ans++;
        }
        return ans;
    }

    static boolean kuhn(int u, List<Integer>[] adj, int[] matchR, int[] vis, int timer) {
        for (int v : adj[u]) {
            if (vis[v] == timer) continue;
            vis[v] = timer;
            if (matchR[v] == 0 || kuhn(matchR[v], adj, matchR, vis, timer)) {
                matchR[v] = u;
                return true;
            }
        }
        return false;
    }
}
