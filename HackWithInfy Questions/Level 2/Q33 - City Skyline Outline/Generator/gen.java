// City Skyline Outline - Generator/gen.java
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
        Random rand = new Random(202608);

        // 00-02 PDF samples
        add(cases, seen, new int[][]{{2,9,10},{3,7,15},{5,12,12},{15,20,10},{19,24,8}});
        add(cases, seen, new int[][]{{0,2,3}});
        add(cases, seen, new int[][]{{1,2,1},{2,3,1}});

        // Edge cases
        add(cases, seen, new int[][]{{0,10,5},{0,10,5},{0,10,10}}); // same L, R
        add(cases, seen, new int[][]{{0,10,10},{2,8,10},{4,6,5}}); // nested lower
        add(cases, seen, new int[][]{{0,1000000000,1000000000},{500000000,999999999,500000000}}); // max coords
        add(cases, seen, new int[][]{{1,5,2},{1,5,4},{1,5,3}});
        add(cases, seen, new int[][]{{1,3,5},{3,6,8},{6,9,5}});

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(25);
            add(cases, seen, randomBldgs(n, 50, 50, rand));
        }
        while (cases.size() < 90) {
            int n = 50 + rand.nextInt(1000);
            add(cases, seen, randomBldgs(n, 1000000000, 1000000000, rand));
        }
        // Max cases N = 10,000
        while (cases.size() < 100) {
            add(cases, seen, randomBldgs(10000, 1000000000, 1000000000, rand));
        }

        if (cases.size() != 100 || seen.size() != 100) throw new IllegalStateException();
        for (int i = 0; i < 100; i++) {
            String fn = String.format("%02d.txt", i);
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(inputDir, "input" + fn))))) {
                pw.print(cases.get(i));
            }
            try (PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter(new File(outputDir, "output" + fn))))) {
                pw.print(solveDivideAndConquer(cases.get(i)));
            }
        }
        System.out.println("Q33 generated 100 unique cases!");
    }

    static int[][] randomBldgs(int n, int maxX, int maxH, Random rand) {
        int[][] b = new int[n][3];
        for (int i = 0; i < n; i++) {
            int x1 = rand.nextInt(maxX);
            int x2 = x1 + 1 + rand.nextInt(Math.max(1, maxX - x1));
            int h = 1 + rand.nextInt(maxH);
            b[i][0] = x1; b[i][1] = x2; b[i][2] = h;
        }
        return b;
    }

    static void add(List<String> cases, Set<String> seen, int[][] b) {
        StringBuilder sb = new StringBuilder();
        sb.append(b.length).append('\n');
        for (int[] row : b) sb.append(row[0]).append(' ').append(row[1]).append(' ').append(row[2]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    // Independent solver: Divide and Conquer skyline merge
    static String solveDivideAndConquer(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        int[][] b = new int[n][3];
        for (int i = 0; i < n; i++) { b[i][0] = sc.nextInt(); b[i][1] = sc.nextInt(); b[i][2] = sc.nextInt(); }
        List<int[]> res = dc(b, 0, n - 1);
        StringBuilder sb = new StringBuilder();
        sb.append(res.size()).append('\n');
        for (int[] pt : res) sb.append(pt[0]).append(' ').append(pt[1]).append('\n');
        return sb.toString();
    }

    static List<int[]> dc(int[][] b, int l, int r) {
        if (l == r) {
            List<int[]> list = new ArrayList<>(2);
            list.add(new int[]{b[l][0], b[l][2]});
            list.add(new int[]{b[l][1], 0});
            return list;
        }
        int mid = (l + r) >>> 1;
        return merge(dc(b, l, mid), dc(b, mid + 1, r));
    }

    static List<int[]> merge(List<int[]> a, List<int[]> b) {
        List<int[]> res = new ArrayList<>();
        int i = 0, j = 0, h1 = 0, h2 = 0;
        while (i < a.size() && j < b.size()) {
            int x;
            if (a.get(i)[0] < b.get(j)[0]) {
                x = a.get(i)[0]; h1 = a.get(i)[1]; i++;
            } else if (b.get(j)[0] < a.get(i)[0]) {
                x = b.get(j)[0]; h2 = b.get(j)[1]; j++;
            } else {
                x = a.get(i)[0]; h1 = a.get(i)[1]; h2 = b.get(j)[1]; i++; j++;
            }
            int mh = Math.max(h1, h2);
            if (res.isEmpty() || res.get(res.size() - 1)[1] != mh) res.add(new int[]{x, mh});
        }
        while (i < a.size()) {
            int[] pt = a.get(i++);
            if (res.isEmpty() || res.get(res.size() - 1)[1] != pt[1]) res.add(pt);
        }
        while (j < b.size()) {
            int[] pt = b.get(j++);
            if (res.isEmpty() || res.get(res.size() - 1)[1] != pt[1]) res.add(pt);
        }
        return res;
    }
}
