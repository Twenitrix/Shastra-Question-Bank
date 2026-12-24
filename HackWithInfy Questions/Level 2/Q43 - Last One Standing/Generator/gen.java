// Last One Standing - Generator/gen.java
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
        Random rand = new Random(202618);

        // 00-02 PDF samples
        add(cases, seen, 7L, 3L);
        add(cases, seen, 1L, 5L);
        add(cases, seen, 5L, 2L);

        // Edge cases
        add(cases, seen, 1L, 1L);
        add(cases, seen, 1000000000000000000L, 1L);
        add(cases, seen, 1000000000000000000L, 2L);
        add(cases, seen, 1000000000000000000L, 100000L);
        add(cases, seen, 1000000000000000000L, 99999L);
        add(cases, seen, 2L, 100000L);
        add(cases, seen, 16L, 2L);

        while (cases.size() < 55) {
            long n = 1 + rand.nextInt(500);
            long k = 1 + rand.nextInt(200);
            add(cases, seen, n, k);
        }
        while (cases.size() < 85) {
            long n = 1000 + Math.abs(rand.nextLong()) % 100000000000L;
            long k = 1 + rand.nextInt(100000);
            add(cases, seen, n, k);
        }
        while (cases.size() < 100) {
            long n = 900000000000000000L + (Math.abs(rand.nextLong()) % 100000000000000000L) + 1;
            long k = 1 + rand.nextInt(100000);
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
        System.out.println("Q43 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, long n, long k) {
        String s = n + " " + k + "\n";
        if (seen.add(s)) cases.add(s);
    }

    // Brute force for small N <= 1000, iterative top-down jump J(n, k) for large N
    static long solve(String input) {
        Scanner sc = new Scanner(input);
        long n = sc.nextLong(), k = sc.nextLong();
        if (n <= 1000) {
            long ans = 0;
            for (long i = 2; i <= n; i++) ans = (ans + k) % i;
            return ans + 1;
        }
        if (k == 1) return n;
        long[] stack = new long[1024];
        int sp = 0;
        long cur = n;
        while (cur >= k) {
            if (sp == stack.length) stack = Arrays.copyOf(stack, stack.length * 2);
            stack[sp++] = cur;
            cur -= cur / k;
        }
        long res = 0;
        for (long i = 2; i <= cur; i++) res = (res + k) % i;
        while (sp > 0) {
            long sz = stack[--sp];
            res -= sz % k;
            if (res < 0) res += sz;
            else res += res / (k - 1);
        }
        return res + 1;
    }
}
