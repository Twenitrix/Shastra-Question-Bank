// Safe Binary Codes - Generator/gen.java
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
        Random rand = new Random(202612);

        // 00-02 PDF samples
        add(cases, seen, 3L, 2);
        add(cases, seen, 4L, 3);
        add(cases, seen, 1L, 1);

        // Edge cases
        add(cases, seen, 1L, 2);
        add(cases, seen, 1L, 50);
        add(cases, seen, 1000000000000000000L, 1);
        add(cases, seen, 1000000000000000000L, 2);
        add(cases, seen, 1000000000000000000L, 50);
        add(cases, seen, 1000000000000000000L, 49);
        add(cases, seen, 2L, 2);
        add(cases, seen, 5L, 5);
        add(cases, seen, 5L, 6);

        while (cases.size() < 55) {
            long n = 1 + rand.nextInt(30);
            int k = 1 + rand.nextInt(15);
            add(cases, seen, n, k);
        }
        while (cases.size() < 85) {
            long n = 100 + Math.abs(rand.nextLong()) % 1000000000L;
            int k = 1 + rand.nextInt(50);
            add(cases, seen, n, k);
        }
        while (cases.size() < 100) {
            long n = 900000000000000000L + (Math.abs(rand.nextLong()) % 100000000000000000L) + 1;
            int k = 1 + rand.nextInt(50);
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
        System.out.println("Q37 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, long n, int k) {
        String s = n + " " + k + "\n";
        if (seen.add(s)) cases.add(s);
    }

    // Independent linear recurrence DP for small N and companion matrix for large N
    static long solve(String input) {
        Scanner sc = new Scanner(input);
        long n = sc.nextLong();
        int k = sc.nextInt();
        if (k == 1) return 1;
        if (n <= 1000) {
            long[] dp = new long[(int) n + 1];
            dp[0] = 1;
            for (int i = 1; i <= n; i++) {
                if (i < k) dp[i] = (dp[i - 1] * 2) % MOD;
                else if (i == k) dp[i] = (dp[i - 1] * 2 - 1 + MOD) % MOD;
                else dp[i] = (2 * dp[i - 1] - dp[i - k - 1] + MOD) % MOD;
            }
            return dp[(int) n];
        }
        long[][] m = new long[k][k];
        for (int s = 0; s < k; s++) {
            m[0][s] = 1;
            if (s + 1 < k) m[s + 1][s] = 1;
        }
        long[][] res = new long[k][k];
        for (int i = 0; i < k; i++) res[i][i] = 1;
        long exp = n;
        while (exp > 0) {
            if ((exp & 1L) != 0) res = mul(res, m, k);
            m = mul(m, m, k);
            exp >>= 1;
        }
        long ans = 0;
        for (int s = 0; s < k; s++) ans = (ans + res[s][0]) % MOD;
        return ans;
    }

    static long[][] mul(long[][] a, long[][] b, int k) {
        long[][] c = new long[k][k];
        for (int i = 0; i < k; i++) for (int mid = 0; mid < k; mid++) if (a[i][mid] != 0)
            for (int j = 0; j < k; j++) c[i][j] = (c[i][j] + a[i][mid] * b[mid][j]) % MOD;
        return c;
    }
}
