// Same Search Tree, Different Order - Generator/gen.java
import java.io.*;
import java.util.*;

public class gen {
    static final long MOD = 1_000_000_007L;
    public static void main(String[] args) throws IOException {
        String baseDir = new File("../Testcases").exists() || new File("../Problem.md").exists() ? "../Testcases" : "Testcases";
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        inputDir.mkdirs();
        outputDir.mkdirs();

        List<String> cases = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        Random rand = new Random(202621);

        // 00-02 PDF samples
        add(cases, seen, new int[]{2,1,3});
        add(cases, seen, new int[]{3,4,5,1,2});
        add(cases, seen, new int[]{7});

        // Edge cases
        add(cases, seen, new int[]{1,2,3,4,5});
        add(cases, seen, new int[]{5,4,3,2,1});
        add(cases, seen, new int[]{4,2,6,1,3,5,7});
        add(cases, seen, new int[]{-10, 0, 10, -5, 5});

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(20);
            add(cases, seen, randPerm(n, rand));
        }
        while (cases.size() < 90) {
            int n = 50 + rand.nextInt(300);
            add(cases, seen, randPerm(n, rand));
        }
        // Max cases N = 1000
        int[] inc = new int[1000], dec = new int[1000];
        for (int i = 0; i < 1000; i++) { inc[i] = i + 1; dec[i] = 1000 - i; }
        add(cases, seen, inc);
        add(cases, seen, dec);
        while (cases.size() < 100) {
            add(cases, seen, randPerm(1000, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveRec(cases.get(i)));
            }
        }
        System.out.println("Q46 generated 100 unique cases!");
    }

    static int[] randPerm(int n, Random rand) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i + 1;
        for (int i = n - 1; i > 0; i--) { int j = rand.nextInt(i + 1); int t = a[i]; a[i] = a[j]; a[j] = t; }
        return a;
    }

    static void add(List<String> cases, Set<String> seen, int[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append(a.length).append('\n');
        for (int i = 0; i < a.length; i++) { if (i > 0) sb.append(' '); sb.append(a[i]); }
        sb.append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Recursive partition into < root and > root
    static long solveRec(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        List<Integer> list = new ArrayList<>(n);
        for (int i = 0; i < n; i++) list.add(sc.nextInt());
        long[][] comb = new long[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            comb[i][0] = comb[i][i] = 1;
            for (int j = 1; j < i; j++) comb[i][j] = (comb[i - 1][j - 1] + comb[i - 1][j]) % MOD;
        }
        return countWays(list, comb);
    }

    static long countWays(List<Integer> a, long[][] comb) {
        int m = a.size();
        if (m <= 2) return 1;
        int root = a.get(0);
        List<Integer> left = new ArrayList<>(), right = new ArrayList<>();
        for (int i = 1; i < m; i++) {
            if (a.get(i) < root) left.add(a.get(i));
            else right.add(a.get(i));
        }
        return comb[m - 1][left.size()] * countWays(left, comb) % MOD * countWays(right, comb) % MOD;
    }
}
