// Maximum XOR Path - Generator/gen.java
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
        Random rand = new Random(202606);

        // 00-02 PDF samples
        add(cases, seen, 4, new int[][]{{1,2,5},{1,3,3},{3,4,6}});
        add(cases, seen, 1, new int[0][0]);
        add(cases, seen, 2, new int[][]{{1,2,9}});

        // Edge cases
        add(cases, seen, 2, new int[][]{{1,2,0}});
        add(cases, seen, 2, new int[][]{{1,2,(1<<30)-1}});
        add(cases, seen, 5, new int[][]{{1,2,0},{1,3,0},{2,4,0},{2,5,0}});
        add(cases, seen, 4, new int[][]{{1,2,1<<29},{2,3,(1<<29)-1},{3,4,0}}); // full 30-bit all 1s

        while (cases.size() < 60) {
            int n = 3 + rand.nextInt(30);
            add(cases, seen, n, randomTree(n, (1 << 20), rand));
        }
        while (cases.size() < 90) {
            int n = 200 + rand.nextInt(2000);
            add(cases, seen, n, randomTree(n, (1 << 30), rand));
        }
        // Max cases N = 100,000
        add(cases, seen, 100000, pathTree(100000, rand));
        add(cases, seen, 100000, starTree(100000, rand));
        while (cases.size() < 100) {
            add(cases, seen, 100000, randomTree(100000, (1 << 30), rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solve(cases.get(i)));
            }
        }
        System.out.println("Q31 generated 100 unique cases!");
    }

    static int[][] pathTree(int n, Random rand) {
        int[][] e = new int[n - 1][3];
        for (int i = 1; i < n; i++) { e[i - 1][0] = i; e[i - 1][1] = i + 1; e[i - 1][2] = rand.nextInt(1 << 30); }
        return e;
    }

    static int[][] starTree(int n, Random rand) {
        int[][] e = new int[n - 1][3];
        for (int i = 2; i <= n; i++) { e[i - 2][0] = 1; e[i - 2][1] = i; e[i - 2][2] = rand.nextInt(1 << 30); }
        return e;
    }

    static int[][] randomTree(int n, int bound, Random rand) {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) perm[i] = i + 1;
        for (int i = n - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int t = perm[i]; perm[i] = perm[j]; perm[j] = t;
        }
        int[][] e = new int[n - 1][3];
        for (int i = 1; i < n; i++) {
            e[i - 1][0] = perm[rand.nextInt(i)];
            e[i - 1][1] = perm[i];
            e[i - 1][2] = rand.nextInt(bound);
        }
        return e;
    }

    static void add(List<String> cases, Set<String> seen, int n, int[][] edges) {
        StringBuilder sb = new StringBuilder();
        sb.append(n).append('\n');
        for (int[] e : edges) sb.append(e[0]).append(' ').append(e[1]).append(' ').append(e[2]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    static int solve(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        @SuppressWarnings("unchecked")
        List<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt(), v = sc.nextInt(), w = sc.nextInt();
            adj[u].add(new int[]{v, w}); adj[v].add(new int[]{u, w});
        }
        int[] pref = new int[n + 1];
        boolean[] vis = new boolean[n + 1];
        int[] q = new int[n]; int h = 0, t = 0;
        q[t++] = 1; vis[1] = true;
        while (h < t) {
            int u = q[h++];
            for (int[] e : adj[u]) if (!vis[e[0]]) { vis[e[0]] = true; pref[e[0]] = pref[u] ^ e[1]; q[t++] = e[0]; }
        }
        if (n <= 100) {
            int best = 0;
            for (int i = 1; i <= n; i++) for (int j = i + 1; j <= n; j++) best = Math.max(best, pref[i] ^ pref[j]);
            return best;
        }
        int[] c0 = new int[n * 31 + 5], c1 = new int[n * 31 + 5];
        int nodes = 1, ans = 0;
        for (int i = 1; i <= n; i++) {
            int x = pref[i], cur = 0;
            for (int b = 29; b >= 0; b--) {
                if (((x >>> b) & 1) == 0) { if (c0[cur] == 0) c0[cur] = nodes++; cur = c0[cur]; }
                else { if (c1[cur] == 0) c1[cur] = nodes++; cur = c1[cur]; }
            }
        }
        for (int i = 1; i <= n; i++) {
            int x = pref[i], cur = 0, best = 0;
            for (int b = 29; b >= 0; b--) {
                int want = 1 - ((x >>> b) & 1);
                if (want == 1 && c1[cur] != 0) { best |= (1 << b); cur = c1[cur]; }
                else if (want == 0 && c0[cur] != 0) { best |= (1 << b); cur = c0[cur]; }
                else cur = (c1[cur] != 0) ? c1[cur] : c0[cur];
            }
            if (best > ans) ans = best;
        }
        return ans;
    }
}
