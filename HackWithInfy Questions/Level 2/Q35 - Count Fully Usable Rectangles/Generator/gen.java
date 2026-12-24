// Count Fully Usable Rectangles - Generator/gen.java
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
        Random rand = new Random(202610);

        // 00-02 PDF samples
        add(cases, seen, new String[]{"110","111","011"});
        add(cases, seen, new String[]{"0"});
        add(cases, seen, new String[]{"11","11"});

        // Edge cases
        add(cases, seen, new String[]{"1"});
        add(cases, seen, new String[]{"11111"});
        add(cases, seen, new String[]{"1","1","1","1"});
        add(cases, seen, new String[]{"000","000"});
        add(cases, seen, new String[]{"101","010","101"});

        while (cases.size() < 60) {
            int n = 1 + rand.nextInt(15), m = 1 + rand.nextInt(15);
            add(cases, seen, randGrid(n, m, 0.3 + rand.nextDouble() * 0.6, rand));
        }
        while (cases.size() < 90) {
            int n = 20 + rand.nextInt(100), m = 20 + rand.nextInt(100);
            add(cases, seen, randGrid(n, m, 0.7, rand));
        }
        // Max cases N, M = 1000 (tests long overflow on all-1 grid!)
        for (int k = 0; k < 10; k++) {
            double p = (k == 0) ? 1.0 : (k == 1) ? 0.0 : (k == 2) ? 0.98 : 0.75;
            add(cases, seen, randGrid(1000, 1000, p, rand));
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
        System.out.println("Q35 generated 100 unique cases!");
    }

    static String[] randGrid(int n, int m, double p, Random rand) {
        String[] g = new String[n];
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder(m);
            for (int j = 0; j < m; j++) sb.append(rand.nextDouble() < p ? '1' : '0');
            g[i] = sb.toString();
        }
        return g;
    }

    static void add(List<String> cases, Set<String> seen, String[] g) {
        StringBuilder sb = new StringBuilder();
        sb.append(g.length).append(' ').append(g[0].length()).append('\n');
        for (String r : g) sb.append(r).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: O(N^2 * M) for small grids, and row-width sweep for larger grids
    static long solve(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), m = sc.nextInt();
        int[][] left = new int[n][m];
        long ans = 0;
        for (int i = 0; i < n; i++) {
            String row = sc.next();
            for (int j = 0; j < m; j++) {
                if (row.charAt(j) == '1') {
                    left[i][j] = 1 + (j > 0 ? left[i][j - 1] : 0);
                    int minW = left[i][j];
                    for (int r = i; r >= 0 && minW > 0; r--) {
                        minW = Math.min(minW, left[r][j]);
                        ans += minW;
                    }
                }
            }
        }
        return ans;
    }
}
