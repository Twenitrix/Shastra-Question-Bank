// Most Points on a Line - Generator/gen.java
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
        Random rand = new Random(202623);

        // 00-02 PDF samples
        add(cases, seen, new int[][]{{1,1},{2,2},{3,3}});
        add(cases, seen, new int[][]{{1,1},{3,2},{5,3},{4,1},{2,3},{1,4}});
        add(cases, seen, new int[][]{{0,0},{5,7}});

        // Edge cases
        add(cases, seen, new int[][]{{0,0}});
        add(cases, seen, new int[][]{{-10000,-10000},{10000,10000},{0,0}});
        add(cases, seen, new int[][]{{0,-10000},{0,0},{0,10000},{1,1}}); // vertical line
        add(cases, seen, new int[][]{{-5,5},{0,5},{5,5},{10,5},{1,2}});   // horizontal line

        while (cases.size() < 60) {
            int n = 2 + rand.nextInt(25);
            add(cases, seen, randPoints(n, 15, 0, rand));
        }
        while (cases.size() < 90) {
            int n = 50 + rand.nextInt(400);
            add(cases, seen, randPoints(n, 10000, 1 + rand.nextInt(30), rand));
        }
        // Max cases N = 3000
        for (int t = 0; t < 10; t++) {
            int linePts = (t == 0) ? 3000 : (t == 1) ? 0 : 100 + rand.nextInt(500);
            add(cases, seen, randPoints(3000, 10000, linePts, rand));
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
        System.out.println("Q48 generated 100 unique cases!");
    }

    static int[][] randPoints(int n, int bound, int collinearTarget, Random rand) {
        Set<Long> used = new HashSet<>();
        int[][] pts = new int[n][2];
        int idx = 0;
        if (collinearTarget > 0) {
            int x0 = rand.nextInt(21) - 10, y0 = rand.nextInt(21) - 10;
            int dx = rand.nextInt(7) - 3, dy = rand.nextInt(7) - 3;
            if (dx == 0 && dy == 0) dx = 1;
            for (int k = 0; k < collinearTarget && idx < n; k++) {
                int x = x0 + k * dx, y = y0 + k * dy;
                if (Math.abs(x) <= bound && Math.abs(y) <= bound) {
                    long key = (((long) x) << 32) | (y & 0xFFFFFFFFL);
                    if (used.add(key)) { pts[idx][0] = x; pts[idx][1] = y; idx++; }
                }
            }
        }
        while (idx < n) {
            int x = rand.nextInt(2 * bound + 1) - bound;
            int y = rand.nextInt(2 * bound + 1) - bound;
            long key = (((long) x) << 32) | (y & 0xFFFFFFFFL);
            if (used.add(key)) { pts[idx][0] = x; pts[idx][1] = y; idx++; }
        }
        for (int i = n - 1; i > 0; i--) { int j = rand.nextInt(i + 1); int[] t = pts[i]; pts[i] = pts[j]; pts[j] = t; }
        return pts;
    }

    static void add(List<String> cases, Set<String> seen, int[][] pts) {
        StringBuilder sb = new StringBuilder();
        sb.append(pts.length).append('\n');
        for (int[] p : pts) sb.append(p[0]).append(' ').append(p[1]).append('\n');
        String s = sb.toString();
        if (seen.add(s)) cases.add(s);
    }

    static int solveHashMap(String input) {
        Scanner sc = new Scanner(input);
        int n = sc.nextInt();
        int[] x = new int[n], y = new int[n];
        for (int i = 0; i < n; i++) { x[i] = sc.nextInt(); y[i] = sc.nextInt(); }
        if (n <= 2) return n;
        int best = 2;
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.clear();
            for (int j = i + 1; j < n; j++) {
                int dx = x[j] - x[i], dy = y[j] - y[i];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g; dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) { dx = -dx; dy = -dy; }
                String key = dy + "," + dx;
                int c = map.getOrDefault(key, 1) + 1;
                map.put(key, c);
                if (c > best) best = c;
            }
        }
        return best;
    }

    static int gcd(int a, int b) {
        while (b != 0) { int t = a % b; a = b; b = t; }
        return a;
    }
}
