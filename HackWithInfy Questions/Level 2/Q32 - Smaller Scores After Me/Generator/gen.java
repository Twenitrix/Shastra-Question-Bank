// Smaller Scores After Me - Generator/gen.java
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
        Random rand = new Random(202607);

        // 00-02 PDF samples
        add(cases, seen, new int[]{5, 2, 6, 1});
        add(cases, seen, new int[]{7});
        add(cases, seen, new int[]{3, 3, 3, 3, 3});

        // Edge cases
        add(cases, seen, new int[]{-1000000000, 1000000000});
        add(cases, seen, new int[]{1000000000, -1000000000});
        add(cases, seen, new int[]{1, 2, 3, 4, 5});
        add(cases, seen, new int[]{5, 4, 3, 2, 1});
        add(cases, seen, new int[]{0, -1, 0, -1, 0});

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(35);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rand.nextInt(41) - 20;
            add(cases, seen, a);
        }
        while (cases.size() < 90) {
            int n = 100 + rand.nextInt(3000);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rand.nextInt(2000000001) - 1000000000;
            add(cases, seen, a);
        }
        // Max size N = 200,000
        for (int k = 0; k < 10; k++) {
            int n = 200000;
            int[] a = new int[n];
            if (k == 0) for (int i = 0; i < n; i++) a[i] = n - i;
            else if (k == 1) for (int i = 0; i < n; i++) a[i] = i;
            else if (k == 2) Arrays.fill(a, 1000000000);
            else for (int i = 0; i < n; i++) a[i] = rand.nextInt(2000000001) - 1000000000;
            add(cases, seen, a);
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.println(solveMergeSort(cases.get(i)));
            }
        }
        System.out.println("Q32 generated 100 unique cases!");
    }

    static void add(List<String> cases, Set<String> seen, int[] a) {
        StringBuilder sb = new StringBuilder();
        sb.append(a.length).append('\n');
        for (int i = 0; i < a.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(a[i]);
        }
        sb.append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Merge sort on index pairs
    static String solveMergeSort(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        int[] a = new int[n], idx = new int[n], tmp = new int[n], ans = new int[n];
        for (int i = 0; i < n; i++) { a[i] = sc.nextInt(); idx[i] = i; }
        mergeSort(0, n - 1, a, idx, tmp, ans);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) { if (i > 0) sb.append(' '); sb.append(ans[i]); }
        return sb.toString();
    }

    static void mergeSort(int l, int r, int[] a, int[] idx, int[] tmp, int[] ans) {
        if (l >= r) return;
        int m = (l + r) >>> 1;
        mergeSort(l, m, a, idx, tmp, ans);
        mergeSort(m + 1, r, a, idx, tmp, ans);
        int i = l, j = m + 1, k = l, rightSmaller = 0;
        while (i <= m && j <= r) {
            if (a[idx[j]] < a[idx[i]]) {
                rightSmaller++;
                tmp[k++] = idx[j++];
            } else {
                ans[idx[i]] += rightSmaller;
                tmp[k++] = idx[i++];
            }
        }
        while (i <= m) { ans[idx[i]] += rightSmaller; tmp[k++] = idx[i++]; }
        while (j <= r) tmp[k++] = idx[j++];
        System.arraycopy(tmp, l, idx, l, r - l + 1);
    }
}
