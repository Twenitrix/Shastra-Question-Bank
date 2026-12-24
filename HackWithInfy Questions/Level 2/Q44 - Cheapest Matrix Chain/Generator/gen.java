// Cheapest Matrix Chain - Generator/gen.java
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
        Random rand = new Random(202619);

        // 00-02 PDF samples
        add(cases, seen, new int[]{10,30,5,60,10});
        add(cases, seen, new int[]{3,4});
        add(cases, seen, new int[]{40,20,30,10});

        // Edge cases
        add(cases, seen, new int[]{1,1});
        add(cases, seen, new int[]{100,100});
        add(cases, seen, new int[]{100,1,100});
        add(cases, seen, new int[]{1,100,1});
        add(cases, seen, new int[]{10,20,30});

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(15);
            add(cases, seen, randDims(n + 1, 100, rand));
        }
        while (cases.size() < 90) {
            int n = 50 + rand.nextInt(200);
            add(cases, seen, randDims(n + 1, 100, rand));
        }
        // Max cases N = 400
        while (cases.size() < 100) {
            add(cases, seen, randDims(401, 100, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveMemo(cases.get(i)));
            }
        }
        System.out.println("Q44 generated 100 unique cases!");
    }

    static int[] randDims(int len, int maxD, Random rand) {
        int[] d = new int[len];
        for (int i = 0; i < len; i++) d[i] = 1 + rand.nextInt(maxD);
        return d;
    }

    static void add(List<String> cases, Set<String> seen, int[] d) {
        StringBuilder sb = new StringBuilder();
        sb.append(d.length - 1).append('\n');
        for (int i = 0; i < d.length; i++) { if (i > 0) sb.append(' '); sb.append(d[i]); }
        sb.append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    static long solveMemo(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        long[] d = new long[n + 1];
        for (int i = 0; i <= n; i++) d[i] = sc.nextLong();
        long[][] memo = new long[n][n];
        for (long[] r : memo) Arrays.fill(r, -1);
        return rec(0, n - 1, d, memo);
    }

    static long rec(int i, int j, long[] d, long[][] memo) {
        if (i == j) return 0;
        if (memo[i][j] != -1) return memo[i][j];
        long best = Long.MAX_VALUE;
        for (int k = i; k < j; k++) {
            long c = rec(i, k, d, memo) + rec(k + 1, j, d, memo) + d[i] * d[k + 1] * d[j + 1];
            if (c < best) best = c;
        }
        return memo[i][j] = best;
    }
}
