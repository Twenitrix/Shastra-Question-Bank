// Best XOR Pair - Generator/gen.java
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
        Random rand = new Random(202624);

        // 00-02 PDF samples
        add(cases, seen, new int[]{3,10,5,25,2,8});
        add(cases, seen, new int[]{7,7});
        add(cases, seen, new int[]{1,2,4});

        // Edge cases
        add(cases, seen, new int[]{0,0});
        add(cases, seen, new int[]{0,(1<<30)-1});
        add(cases, seen, new int[]{(1<<30)-1,(1<<30)-1});
        add(cases, seen, new int[]{1<<29, (1<<29)-1});

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(30);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rand.nextInt(1 << 20);
            add(cases, seen, a);
        }
        while (cases.size() < 90) {
            int n = 200 + rand.nextInt(3000);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rand.nextInt(1 << 30);
            add(cases, seen, a);
        }
        // Max cases N = 200,000
        for (int t = 0; t < 10; t++) {
            int n = 200000;
            int[] a = new int[n];
            if (t == 0) Arrays.fill(a, 123456);
            else for (int i = 0; i < n; i++) a[i] = rand.nextInt(1 << 30);
            add(cases, seen, a);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solvePrefixSet(cases.get(i)));
            }
        }
        System.out.println("Q49 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, int[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append(a.length).append('\n');
        for (int i = 0; i < a.length; i++) { if (i > 0) sb.append(' '); sb.append(a[i]); }
        sb.append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Brute force for small N <= 100, bit-by-bit HashSet prefix check for large N (completely independent from Trie!)
    static int solvePrefixSet(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n <= 100) {
            int best = 0;
            for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) best = Math.max(best, a[i] ^ a[j]);
            return best;
        }
        int maxXor = 0, mask = 0;
        Set<Integer> prefixes = new HashSet<>();
        for (int b = 29; b >= 0; b--) {
            mask |= (1 << b);
            prefixes.clear();
            for (int x : a) prefixes.add(x & mask);
            int cand = maxXor | (1 << b);
            for (int p : prefixes) {
                if (prefixes.contains(p ^ cand)) {
                    maxXor = cand;
                    break;
                }
            }
        }
        return maxXor;
    }
}
