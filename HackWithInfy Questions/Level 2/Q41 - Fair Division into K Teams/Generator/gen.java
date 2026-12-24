// Fair Division into K Teams - Generator/gen.java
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
        Random rand = new Random(202616);

        // 00-02 PDF samples
        add(cases, seen, 4, new int[]{4,3,2,3,5,2,1});
        add(cases, seen, 3, new int[]{1,2,3,4});
        add(cases, seen, 3, new int[]{2,2,2,2,2,2});

        // Edge cases
        add(cases, seen, 1, new int[]{10000});
        add(cases, seen, 1, new int[]{1, 2, 3, 4});
        add(cases, seen, 2, new int[]{1, 10000});
        add(cases, seen, 4, new int[]{10000,10000,10000,10000});
        add(cases, seen, 3, new int[]{3,3,3,2,2,2}); // sum divisible, impossible!

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(10);
            int k = 1 + rand.nextInt(n);
            int[] a = (rand.nextBoolean()) ? constructYes(n, k, 100, rand) : randArr(n, 100, rand);
            add(cases, seen, k, a);
        }
        while (cases.size() < 90) {
            int n = 10 + rand.nextInt(7);
            int k = 2 + rand.nextInt(Math.min(6, n - 1));
            int[] a = (rand.nextInt(3) != 0) ? constructYes(n, k, 5000, rand) : randArr(n, 5000, rand);
            add(cases, seen, k, a);
        }
        // Max cases N = 16
        while (cases.size() < 100) {
            int k = 2 + rand.nextInt(7);
            int[] a = (cases.size() % 3 != 0) ? constructYes(16, k, 10000, rand) : randArr(16, 10000, rand);
            add(cases, seen, k, a);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveBacktrack(cases.get(i)));
            }
        }
        System.out.println("Q41 generated 100 unique cases!");
    }

    static int[] constructYes(int n, int k, int maxTarget, Random rand) {
        int target = Math.max(n, 10 + rand.nextInt(maxTarget));
        int[] a = new int[n];
        int[] rem = new int[k];
        Arrays.fill(rem, target);
        int idx = 0;
        // First assign 1 element to each bucket
        for (int b = 0; b < k; b++) {
            if (b == k - 1 || idx + (k - b) == n) {
                // leave space
            }
        }
        // Partition n items across k buckets cleanly
        int[] counts = new int[k];
        Arrays.fill(counts, 1);
        for (int extra = n - k; extra > 0; extra--) counts[rand.nextInt(k)]++;
        for (int b = 0; b < k; b++) {
            int s = target;
            for (int c = 0; c < counts[b] - 1; c++) {
                int maxPick = s - (counts[b] - 1 - c);
                int v = 1 + rand.nextInt(Math.max(1, maxPick));
                a[idx++] = v;
                s -= v;
            }
            a[idx++] = s;
        }
        for (int i = n - 1; i > 0; i--) { int j = rand.nextInt(i + 1); int t = a[i]; a[i] = a[j]; a[j] = t; }
        return a;
    }

    static int[] randArr(int n, int maxV, Random rand) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = 1 + rand.nextInt(maxV);
        return a;
    }

    static void add(List<String> cases, Set<String> seen, int k, int[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append(a.length).append(' ').append(k).append('\n');
        for (int i = 0; i < a.length; i++) { if (i > 0) sb.append(' '); sb.append(a[i]); }
        sb.append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Pruned backtracking on sorted descending array
    static String solveBacktrack(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt(), k = sc.nextInt();
        int[] a = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); sum += a[i]; }
        if (sum % k != 0) return "NO";
        int target = sum / k;
        Arrays.sort(a);
        for (int l = 0, r = n - 1; l < r; l++, r--) { int t = a[l]; a[l] = a[r]; a[r] = t; }
        if (a[0] > target) return "NO";
        int[] buckets = new int[k];
        return canPartition(0, a, buckets, target) ? "YES" : "NO";
    }

    static boolean canPartition(int idx, int[] a, int[] buckets, int target) {
        if (idx == a.length) return true;
        for (int b = 0; b < buckets.length; b++) {
            if (buckets[b] + a[idx] > target) continue;
            if (b > 0 && buckets[b] == buckets[b - 1]) continue;
            buckets[b] += a[idx];
            if (canPartition(idx + 1, a, buckets, target)) return true;
            buckets[b] -= a[idx];
            if (buckets[b] == 0) break;
        }
        return false;
    }
}
