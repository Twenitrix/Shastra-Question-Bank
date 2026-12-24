// Lucky Digit Sums - Generator/gen.java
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
        Random rand = new Random(202613);

        // 00-02 PDF samples
        add(cases, seen, 20L, 3);
        add(cases, seen, 100L, 10);
        add(cases, seen, 9L, 1);

        // Edge cases
        add(cases, seen, 1L, 1);
        add(cases, seen, 1L, 100);
        add(cases, seen, 999999999999999999L, 100);
        add(cases, seen, 1000000000000000000L, 1);
        add(cases, seen, 1000000000000000000L, 9);
        add(cases, seen, 1000000000000000000L, 100);
        add(cases, seen, 999L, 27);

        while (cases.size() < 55) {
            long n = 1 + rand.nextInt(500);
            int k = 1 + rand.nextInt(25);
            add(cases, seen, n, k);
        }
        while (cases.size() < 85) {
            long n = 1000 + Math.abs(rand.nextLong()) % 100000000000L;
            int k = 1 + rand.nextInt(100);
            add(cases, seen, n, k);
        }
        while (cases.size() < 100) {
            long n = 900000000000000000L + (Math.abs(rand.nextLong()) % 100000000000000000L) + 1;
            int k = 1 + rand.nextInt(100);
            add(cases, seen, n, k);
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
        System.out.println("Q38 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, long n, int k) {
        String s = n + " " + k + "\n";
        if (seen.add(s)) cases.add(s);
    }

    static long solve(String input) {
        Scanner sc = new Scanner(input);
        long n = sc.nextLong();
        int k = sc.nextInt();
        if (n <= 500) {
            long cnt = 0;
            for (long x = 1; x <= n; x++) {
                long t = x, dsum = 0;
                while (t > 0) { dsum += t % 10; t /= 10; }
                if (dsum % k == 0) cnt++;
            }
            return cnt;
        }
        String s = Long.toString(n);
        long[][] memo = new long[s.length()][k];
        for (long[] row : memo) Arrays.fill(row, -1);
        return dfs(0, 0, true, s, k, memo) - 1;
    }

    static long dfs(int pos, int rem, boolean tight, String s, int k, long[][] memo) {
        if (pos == s.length()) return rem == 0 ? 1 : 0;
        if (!tight && memo[pos][rem] != -1) return memo[pos][rem];
        int lim = tight ? (s.charAt(pos) - '0') : 9;
        long res = 0;
        for (int d = 0; d <= lim; d++) {
            res += dfs(pos + 1, (rem + d) % k, tight && (d == lim), s, k, memo);
        }
        if (!tight) memo[pos][rem] = res;
        return res;
    }
}
