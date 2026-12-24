// Cheapest Worker Assignment - Generator/gen.java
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
        Random rand = new Random(202615);

        // 00-02 PDF samples
        add(cases, seen, new int[][]{{9,2,7},{6,4,3},{5,8,1}});
        add(cases, seen, new int[][]{{1,100},{100,1}});
        add(cases, seen, new int[][]{{5}});

        // Edge cases
        add(cases, seen, new int[][]{{0}});
        add(cases, seen, new int[][]{{1000000}});
        add(cases, seen, new int[][]{{0,0},{0,0}});
        add(cases, seen, new int[][]{{1000000,1000000},{1000000,1000000}});
        add(cases, seen, new int[][]{{1,2,3},{4,5,6},{7,8,9}});

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(7);
            add(cases, seen, randMat(n, 100, rand));
        }
        while (cases.size() < 90) {
            int n = 9 + rand.nextInt(7);
            add(cases, seen, randMat(n, 1000001, rand));
        }
        // Max cases N = 16
        for (int k = 0; k < 10; k++) {
            int bound = (k == 0) ? 10 : 1000001;
            add(cases, seen, randMat(16, bound, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveHungarian(cases.get(i)));
            }
        }
        System.out.println("Q40 generated 100 unique cases!");
    }

    static int[][] randMat(int n, int bound, Random rand) {
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = rand.nextInt(bound);
        return m;
    }

    static void add(List<String> cases, Set<String> seen, int[][] m) {
        StringBuilder sb = new StringBuilder();
        sb.append(m.length).append('\n');
        for (int[] row : m) {
            for (int j = 0; j < row.length; j++) { if (j > 0) sb.append(' '); sb.append(row[j]); }
            sb.append('\n');
        }
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: O(N^3) Hungarian algorithm
    static long solveHungarian(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        long[][] a = new long[n + 1][n + 1];
        for (int i = 1; i <= n; i++) for (int j = 1; j <= n; j++) a[i][j] = sc.nextLong();
        long[] u = new long[n + 1], v = new long[n + 1];
        int[] p = new int[n + 1], way = new int[n + 1];
        long INF = Long.MAX_VALUE / 4;
        for (int i = 1; i <= n; i++) {
            p[0] = i;
            int j0 = 0;
            long[] minv = new long[n + 1];
            Arrays.fill(minv, INF);
            boolean[] used = new boolean[n + 1];
            do {
                used[j0] = true;
                int i0 = p[j0], j1 = 0;
                long delta = INF;
                for (int j = 1; j <= n; j++) {
                    if (!used[j]) {
                        long cur = a[i0][j] - u[i0] - v[j];
                        if (cur < minv[j]) { minv[j] = cur; way[j] = j0; }
                        if (minv[j] < delta) { delta = minv[j]; j1 = j; }
                    }
                }
                for (int j = 0; j <= n; j++) {
                    if (used[j]) { u[p[j]] += delta; v[j] -= delta; }
                    else minv[j] -= delta;
                }
                j0 = j1;
            } while (p[j0] != 0);
            do {
                int j1 = way[j0];
                p[j0] = p[j1];
                j0 = j1;
            } while (j0 != 0);
        }
        return -v[0];
    }
}
