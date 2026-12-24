// Guarding the Corridors - Generator/gen.java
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
        Random rand = new Random(202603);

        // 00-02 PDF samples
        add(cases, seen, 5, new int[][]{{1,2},{1,3},{3,4},{3,5}});
        add(cases, seen, 1, new int[0][0]);
        add(cases, seen, 4, new int[][]{{1,2},{2,3},{3,4}});

        // Edge shapes: stars, paths, caterpillars
        add(cases, seen, 2, new int[][]{{1,2}});
        add(cases, seen, 3, new int[][]{{1,2},{1,3}});
        add(cases, seen, 6, starTree(6));
        add(cases, seen, 7, pathTree(7));
        add(cases, seen, 10, binaryTree(10));

        while (cases.size() < 60) {
            int n = 3 + rand.nextInt(30);
            add(cases, seen, n, randomTree(n, rand));
        }
        while (cases.size() < 90) {
            int n = 100 + rand.nextInt(2000);
            add(cases, seen, n, randomTree(n, rand));
        }
        // Max size trees N = 100,000
        add(cases, seen, 100000, pathTree(100000));
        add(cases, seen, 100000, starTree(100000));
        add(cases, seen, 100000, binaryTree(100000));
        while (cases.size() < 100) {
            add(cases, seen, 100000, randomTree(100000, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveGreedy(cases.get(i)));
            }
        }
        System.out.println("Q28 generated 100 unique cases!");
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
        for (int i = 1; i < n; i++) {
            int p = rand.nextInt(i);
            e[i - 1][0] = perm[p];
            e[i - 1][1] = perm[i];
        }
        return e;
    }

    static void add(List<String> cases, Set<String> seen, int n, int[][] edges) {
        StringBuilder sb = new StringBuilder();
        sb.append(n).append('\n');
        for (int[] e : edges) sb.append(e[0]).append(' ').append(e[1]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent greedy bottom-up matching/cover solver
    static int solveGreedy(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        if (n <= 1) return 0;
        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            adj[u].add(v); adj[v].add(u);
        }
        int[] parent = new int[n + 1], order = new int[n];
        int h = 0, t = 0;
        order[t++] = 1; parent[1] = -1;
        while (h < t) {
            int u = order[h++];
            for (int v : adj[u]) if (v != parent[u]) { parent[v] = u; order[t++] = v; }
        }
        boolean[] guarded = new boolean[n + 1];
        int guards = 0;
        for (int i = n - 1; i >= 1; i--) {
            int u = order[i];
            int p = parent[u];
            if (!guarded[u] && !guarded[p]) {
                guarded[p] = true;
                guards++;
            }
        }
        return guards;
    }
}
