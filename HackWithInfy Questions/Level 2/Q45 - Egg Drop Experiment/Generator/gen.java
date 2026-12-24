// Egg Drop Experiment - Generator/gen.java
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
        Random rand = new Random(202620);

        // 00-02 PDF samples
        add(cases, seen, 1, 2L);
        add(cases, seen, 2, 6L);
        add(cases, seen, 3, 14L);

        // Edge cases
        add(cases, seen, 1, 1L);
        add(cases, seen, 1, 1000000000L);
        add(cases, seen, 2, 1000000000L);
        add(cases, seen, 3, 1000000000L);
        add(cases, seen, 30, 1000000000L);
        add(cases, seen, 100, 1000000000L);
        add(cases, seen, 100, 1L);
        add(cases, seen, 2, 1L);
        add(cases, seen, 4, 15L);

        while (cases.size() < 55) {
            int k = 1 + rand.nextInt(15);
            long n = 1 + rand.nextInt(300);
            add(cases, seen, k, n);
        }
        while (cases.size() < 85) {
            int k = 2 + rand.nextInt(50);
            long n = 1 + Math.abs(rand.nextLong()) % 100000000L;
            add(cases, seen, k, n);
        }
        while (cases.size() < 100) {
            int k = 1 + rand.nextInt(100);
            long n = 500000000L + (Math.abs(rand.nextLong()) % 500000000L) + 1;
            add(cases, seen, k, n);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveBinomialSearch(cases.get(i)));
            }
        }
        System.out.println("Q45 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, int k, long n) {
        String s = k + " " + n + "\n";
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Binary search on number of moves m with sum_{i=1..K} C(m, i) >= N
    static long solveBinomialSearch(String input) {
        Scanner sc = new Scanner(input);
        int k = sc.nextInt();
        long n = sc.nextLong();
        long lo = 1, hi = n;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (maxFloors(mid, k, n) >= n) hi = mid;
            else lo = mid + 1;
        }
        return lo;
    }

    static long maxFloors(long m, int k, long cap) {
        long sum = 0, term = 1;
        for (int i = 1; i <= k && i <= m; i++) {
            // term = term * (m - i + 1) / i, careful with overflow using double or exact division
            long num = m - i + 1;
            long g = gcd(term, i);
            long a = term / g, b = i / g;
            long factor = num / b;
            if (a > cap / Math.max(1L, factor)) return cap;
            term = a * factor;
            sum += term;
            if (sum >= cap) return cap;
        }
        return sum;
    }

    static long gcd(long a, long b) {
        while (b != 0) { long t = a % b; a = b; b = t; }
        return a;
    }
}
