// Smallest Team Covering All Skills - Generator/gen.java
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
        Random rand = new Random(202614);

        // 00-02 PDF samples
        add(cases, seen, 4, new int[][]{{1,2},{2,3},{3,4},{4,1}});
        add(cases, seen, 3, new int[][]{{1,2,3}});
        add(cases, seen, 2, new int[][]{{1},{1}});

        // Edge cases
        add(cases, seen, 1, new int[][]{{1}});
        add(cases, seen, 1, new int[][]{{}});
        add(cases, seen, 5, new int[][]{{},{1,2},{3,4},{5}});
        add(cases, seen, 16, new int[][]{{1,2,3,4,5,6,7,8},{9,10,11,12,13,14,15,16}});
        add(cases, seen, 16, new int[][]{{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15}});

        while (cases.size() < 60) {
            int s = 2 + rand.nextInt(10);
            int n = 1 + rand.nextInt(16);
            add(cases, seen, s, randCands(s, n, 0.35, rand));
        }
        while (cases.size() < 90) {
            int s = 10 + rand.nextInt(7);
            int n = 10 + rand.nextInt(40);
            add(cases, seen, s, randCands(s, n, 0.25, rand));
        }
        // Max cases S = 16, N = 60
        while (cases.size() < 100) {
            double p = (cases.size() == 95) ? 0.05 : 0.22;
            add(cases, seen, 16, randCands(16, 60, p, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveBFS(cases.get(i)));
            }
        }
        System.out.println("Q39 generated 100 unique cases!");
    }

    static int[][] randCands(int s, int n, double p, Random rand) {
        int[][] c = new int[n][];
        for (int i = 0; i < n; i++) {
            List<Integer> list = new ArrayList<>();
            for (int k = 1; k <= s; k++) if (rand.nextDouble() < p) list.add(k);
            c[i] = new int[list.size()];
            for (int j = 0; j < list.size(); j++) c[i][j] = list.get(j);
        }
        return c;
    }

    static void add(List<String> cases, Set<String> seen, int s, int[][] c) {
        StringBuilder sb = new StringBuilder();
        sb.append(s).append(' ').append(c.length).append('\n');
        for (int[] row : c) {
            sb.append(row.length);
            for (int x : row) sb.append(' ').append(x);
            sb.append('\n');
        }
        String str = sb.toString();
        if (seen.add(str)) cases.add(str);
    }

    // Independent solver: Shortest-path BFS on the bitmask state graph
    static int solveBFS(String input) {
        Scanner sc = new Scanner(input);
        int s = sc.nextInt(), n = sc.nextInt();
        List<Integer> masks = new ArrayList<>();
        Set<Integer> uniq = new HashSet<>();
        for (int i = 0; i < n; i++) {
            int m = sc.nextInt(), mask = 0;
            for (int j = 0; j < m; j++) mask |= (1 << (sc.nextInt() - 1));
            if (mask != 0 && uniq.add(mask)) masks.add(mask);
        }
        int full = (1 << s) - 1;
        int[] dist = new int[1 << s];
        Arrays.fill(dist, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        dist[0] = 0; q.add(0);
        while (!q.isEmpty()) {
            int cur = q.poll();
            if (cur == full) return dist[cur];
            for (int cm : masks) {
                int nxt = cur | cm;
                if (dist[nxt] == -1) {
                    dist[nxt] = dist[cur] + 1;
                    q.add(nxt);
                }
            }
        }
        return -1;
    }
}
