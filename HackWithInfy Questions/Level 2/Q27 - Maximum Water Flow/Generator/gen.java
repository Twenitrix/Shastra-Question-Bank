// Maximum Water Flow - Generator/gen.java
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
        Random rand = new Random(202602);

        // 00-02 PDF samples
        add(cases, seen, 4, new long[][]{{1,2,3},{1,3,2},{2,3,1},{2,4,2},{3,4,3}});
        add(cases, seen, 2, new long[][]{{1,2,7}});
        add(cases, seen, 3, new long[][]{{2,3,5}});

        // Edge cases
        add(cases, seen, 2, new long[0][0]); // no edges
        add(cases, seen, 2, new long[][]{{1,2,1000000000L},{1,2,1000000000L},{1,2,1000000000L}}); // > int overflow parallel edges
        add(cases, seen, 4, new long[][]{{1,2,1000000000L},{2,3,1000000000L},{3,4,1000000000L},{4,1,1000000000L}}); // cycle
        add(cases, seen, 5, new long[][]{{1,2,100},{2,3,1},{3,4,100},{4,5,100}}); // bottleneck
        add(cases, seen, 4, new long[][]{{2,1,10},{3,4,10}}); // backward edge

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(15);
            int m = rand.nextInt(50);
            add(cases, seen, n, randomGraph(n, m, 1000, rand));
        }
        while (cases.size() < 90) {
            int n = 20 + rand.nextInt(150);
            int m = 50 + rand.nextInt(1000);
            add(cases, seen, n, randomGraph(n, m, 1000000000L, rand));
        }
        // Large / max constraint cases
        while (cases.size() < 100) {
            int n = (cases.size() >= 95) ? 500 : 300 + rand.nextInt(201);
            int m = (cases.size() >= 97) ? 5000 : 2000 + rand.nextInt(3001);
            add(cases, seen, n, randomGraph(n, m, 1000000000L, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveEdmondsKarp(cases.get(i)));
            }
        }
        System.out.println("Q27 generated 100 unique cases!");
    }

    static long[][] randomGraph(int n, int m, long maxC, Random rand) {
        long[][] e = new long[m][3];
        for (int i = 0; i < m; i++) {
            int u = 1 + rand.nextInt(n);
            int v = 1 + rand.nextInt(n);
            if (u == v) v = (v % n) + 1;
            long c = 1 + (Math.abs(rand.nextLong()) % maxC);
            e[i][0] = u; e[i][1] = v; e[i][2] = c;
        }
        return e;
    }

    static void add(List<String> cases, Set<String> seen, int n, long[][] edges) {
        StringBuilder sb = new StringBuilder();
        sb.append(n).append(' ').append(edges.length).append('\n');
        for (long[] e : edges) sb.append(e[0]).append(' ').append(e[1]).append(' ').append(e[2]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Edmonds-Karp BFS augmenting paths
    static long solveEdmondsKarp(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] head = new int[n + 1]; Arrays.fill(head, -1);
        int[] to = new int[2 * m + 2], nxt = new int[2 * m + 2];
        long[] cap = new long[2 * m + 2];
        int ec = 0;
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt(), v = sc.nextInt();
            long c = sc.nextLong();
            to[ec] = v; cap[ec] = c; nxt[ec] = head[u]; head[u] = ec++;
            to[ec] = u; cap[ec] = 0; nxt[ec] = head[v]; head[v] = ec++;
        }
        long flow = 0;
        int[] parentEdge = new int[n + 1], parentNode = new int[n + 1];
        long[] minCap = new long[n + 1];
        ArrayDeque<Integer> q = new ArrayDeque<>();
        while (true) {
            Arrays.fill(parentNode, -1);
            parentNode[1] = 0;
            minCap[1] = Long.MAX_VALUE;
            q.clear();
            q.add(1);
            boolean reached = false;
            while (!q.isEmpty() && !reached) {
                int u = q.poll();
                for (int e = head[u]; e != -1; e = nxt[e]) {
                    int v = to[e];
                    if (parentNode[v] == -1 && cap[e] > 0) {
                        parentNode[v] = u;
                        parentEdge[v] = e;
                        minCap[v] = Math.min(minCap[u], cap[e]);
                        if (v == n) { reached = true; break; }
                        q.add(v);
                    }
                }
            }
            if (!reached) break;
            long push = minCap[n];
            flow += push;
            for (int cur = n; cur != 1; cur = parentNode[cur]) {
                int e = parentEdge[cur];
                cap[e] -= push;
                cap[e ^ 1] += push;
            }
        }
        return flow;
    }
}
