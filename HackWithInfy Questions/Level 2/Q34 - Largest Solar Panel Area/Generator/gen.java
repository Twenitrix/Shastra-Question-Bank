// Largest Solar Panel Area - Generator/gen.java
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
        Random rand = new Random(202609);

        // 00-02 PDF samples
        add(cases, seen, new String[]{"10100","10111","11111","10010"});
        add(cases, seen, new String[]{"0"});
        add(cases, seen, new String[]{"11","11"});

        // Edge cases
        add(cases, seen, new String[]{"1"});
        add(cases, seen, new String[]{"000","000","000"});
        add(cases, seen, new String[]{"11111"});
        add(cases, seen, new String[]{"1","1","1","1","1"});
        add(cases, seen, new String[]{"1010","0101","1010"});

        while (cases.size() < 60) {
            int n = 1 + rand.nextInt(15), m = 1 + rand.nextInt(15);
            add(cases, seen, randGrid(n, m, 0.3 + rand.nextDouble() * 0.5, rand));
        }
        while (cases.size() < 90) {
            int n = 20 + rand.nextInt(150), m = 20 + rand.nextInt(150);
            add(cases, seen, randGrid(n, m, 0.65, rand));
        }
        // Max cases N, M = 1000
        for (int k = 0; k < 10; k++) {
            double p = (k == 0) ? 1.0 : (k == 1) ? 0.0 : (k == 2) ? 0.99 : 0.7;
            String[] g = randGrid(1000, 1000, p, rand);
            if (k == 1) g[500] = g[500].substring(0, 999) + "1"; // unique zero-ish grid? wait k==1 all 0s is unique
            add(cases, seen, g);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveDP(cases.get(i)));
            }
        }
        System.out.println("Q34 generated 100 unique cases!");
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

    // Independent DP left/right/height method
    static int solveDP(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), m = sc.nextInt();
        int[] h = new int[m], left = new int[m], right = new int[m];
        Arrays.fill(right, m);
        int best = 0;
        for (int i = 0; i < n; i++) {
            String row = sc.next();
            int curL = 0, curR = m;
            for (int j = 0; j < m; j++) {
                if (row.charAt(j) == '1') { h[j]++; left[j] = Math.max(left[j], curL); }
                else { h[j] = 0; left[j] = 0; curL = j + 1; }
            }
            for (int j = m - 1; j >= 0; j--) {
                if (row.charAt(j) == '1') right[j] = Math.min(right[j], curR);
                else { right[j] = m; curR = j; }
            }
            for (int j = 0; j < m; j++) best = Math.max(best, (right[j] - left[j]) * h[j]);
        }
        return best;
    }
}
