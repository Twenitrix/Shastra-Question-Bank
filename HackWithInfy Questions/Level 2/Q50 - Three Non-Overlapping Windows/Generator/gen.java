// Three Non-Overlapping Windows - Generator/gen.java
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
        Random rand = new Random(202625);

        // 00-02 PDF samples
        add(cases, seen, 2, new int[]{1,2,1,2,6,7,5,1});
        add(cases, seen, 2, new int[]{4,5,10,1,2,3});
        add(cases, seen, 1, new int[]{1,1,1});

        // Edge cases
        add(cases, seen, 1, new int[]{10000,10000,10000});
        add(cases, seen, 1, new int[]{1,10000,1,10000,1,10000});
        add(cases, seen, 2, new int[]{10,1,10,1,10,1});
        add(cases, seen, 3, new int[]{1,2,3,4,5,6,7,8,9});

        while (cases.size() < 60) {
            int k = 1 + rand.nextInt(10);
            int n = 3 * k + rand.nextInt(25);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rand.nextInt(100);
            add(cases, seen, k, a);
        }
        while (cases.size() < 90) {
            int k = 10 + rand.nextInt(300);
            int n = 3 * k + rand.nextInt(2000);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rand.nextInt(10000);
            add(cases, seen, k, a);
        }
        // Max cases N = 200,000
        for (int t = 0; t < 10; t++) {
            int n = 200000;
            int k = (t == 0) ? 1 : (t == 1) ? n / 3 : 100 + rand.nextInt(50000);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = (t == 2) ? 10000 : (1 + rand.nextInt(10000));
            add(cases, seen, k, a);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveGeneralDP(cases.get(i)));
            }
        }
        System.out.println("Q50 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, int k, int[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append(a.length).append(' ').append(k).append('\n');
        for (int i = 0; i < a.length; i++) { if (i > 0) sb.append(' '); sb.append(a[i]); }
        sb.append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: General 3-item DP (dp1, dp2, dp3) over positions
    static long solveGeneralDP(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), k = sc.nextInt();
        long[] pref = new long[n + 1];
        for (int i = 0; i < n; i++) pref[i + 1] = pref[i] + sc.nextLong();
        long[] dp = new long[n + 1];
        for (int g = 1; g <= 3; g++) {
            long[] ndp = new long[n + 1];
            for (int i = g * k; i <= n; i++) {
                long win = pref[i] - pref[i - k];
                ndp[i] = Math.max(ndp[i - 1], dp[i - k] + win);
            }
            dp = ndp;
        }
        return dp[n];
    }
}
