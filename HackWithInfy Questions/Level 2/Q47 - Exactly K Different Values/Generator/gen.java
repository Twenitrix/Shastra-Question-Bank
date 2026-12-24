// Exactly K Different Values - Generator/gen.java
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
        Random rand = new Random(202622);

        // 00-02 PDF samples
        add(cases, seen, 2, new int[]{1,2,1,2,3});
        add(cases, seen, 1, new int[]{7,7,7,7});
        add(cases, seen, 3, new int[]{1,2,3});

        // Edge cases
        add(cases, seen, 1, new int[]{1});
        add(cases, seen, 1, new int[]{1,2,1,2});
        add(cases, seen, 2, new int[]{1,1,1,1}); // 0
        add(cases, seen, 5, new int[]{1,2,3,4,5});

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(30);
            int k = 1 + rand.nextInt(n);
            int[] a = new int[n];
            int bound = 1 + rand.nextInt(n);
            for (int i = 0; i < n; i++) a[i] = 1 + rand.nextInt(bound);
            add(cases, seen, k, a);
        }
        while (cases.size() < 90) {
            int n = 200 + rand.nextInt(3000);
            int k = 1 + rand.nextInt(n);
            int[] a = new int[n];
            int bound = Math.max(1, k + rand.nextInt(50));
            for (int i = 0; i < n; i++) a[i] = 1 + rand.nextInt(Math.min(n, bound));
            add(cases, seen, k, a);
        }
        // Max cases N = 200,000
        for (int t = 0; t < 10; t++) {
            int n = 200000;
            int k = (t == 0) ? 1 : (t == 1) ? n : (1 + rand.nextInt(500));
            int[] a = new int[n];
            if (t == 0) Arrays.fill(a, 1);
            else if (t == 1) for (int i = 0; i < n; i++) a[i] = i + 1;
            else for (int i = 0; i < n; i++) a[i] = 1 + rand.nextInt(Math.min(n, k * 2));
            add(cases, seen, k, a);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveHashMap(cases.get(i)));
            }
        }
        System.out.println("Q47 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, int k, int[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append(a.length).append(' ').append(k).append('\n');
        for (int i = 0; i < a.length; i++) { if (i > 0) sb.append(' '); sb.append(a[i]); }
        sb.append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent HashMap solver + brute force check for N <= 35
    static long solveHashMap(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        if (n <= 35) {
            long ans = 0;
            for (int l = 0; l < n; l++) {
                Set<Integer> s = new HashSet<>();
                for (int r = l; r < n; r++) {
                    s.add(a[r]);
                    if (s.size() == k) ans++;
                    else if (s.size() > k) break;
                }
            }
            return ans;
        }
        return atMostMap(a, k) - atMostMap(a, k - 1);
    }

    static long atMostMap(int[] a, int k) {
        if (k <= 0) return 0;
        Map<Integer, Integer> map = new HashMap<>();
        int l = 0; long ans = 0;
        for (int r = 0; r < a.length; r++) {
            map.put(a[r], map.getOrDefault(a[r], 0) + 1);
            while (map.size() > k) {
                int c = map.get(a[l]) - 1;
                if (c == 0) map.remove(a[l]);
                else map.put(a[l], c);
                l++;
            }
            ans += r - l + 1;
        }
        return ans;
    }
}
