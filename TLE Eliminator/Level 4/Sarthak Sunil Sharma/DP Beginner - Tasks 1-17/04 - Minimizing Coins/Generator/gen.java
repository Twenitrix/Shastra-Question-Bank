import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class gen {
    static final String BASE = "Testcases";

    public static void main(String[] args) throws Exception {
        File base = new File(BASE);
        if (new File("gen.java").isFile() && new File("../" + BASE).isDirectory()) {
            base = new File("../" + BASE);
        }
        Path inputDir = new File(base, "Input").toPath();
        Path outputDir = new File(base, "Output").toPath();
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        List<String> cases = buildCases();
        if (cases.size() != 100) throw new IllegalStateException("Expected 100 test cases");

        for (int i = 0; i < cases.size(); i++) {
            String id = String.format(Locale.ROOT, "%02d", i);
            byte[] input = cases.get(i).getBytes(StandardCharsets.UTF_8);
            String output = Solution.solve(new Solution.FastScanner(new ByteArrayInputStream(input)));
            Files.write(inputDir.resolve("input" + id + ".txt"), input);
            Files.write(outputDir.resolve("output" + id + ".txt"), output.getBytes(StandardCharsets.UTF_8));
        }
        System.out.println("Generated 100 test cases successfully.");
    }

    // Run from the problem folder:
    // javac -d Generator Generator/Solution.java Generator/gen.java
    // java -cp Generator gen

    static List<String> buildCases() {
        List<String> cases = new ArrayList<>();
        add(cases, 11, new int[]{1,5,7});
        add(cases, 1, new int[]{1});
        add(cases, 1, new int[]{2});
        add(cases, 12, new int[]{3});
        add(cases, 13, new int[]{3});
        add(cases, 6, new int[]{1,3,4});
        add(cases, 5, new int[]{6,7,8});
        add(cases, 7, new int[]{2,4,6});
        add(cases, 14, new int[]{4,6,9});
        add(cases, 7, new int[]{4,7,10});
        add(cases, 1000000, new int[]{1000000});
        add(cases, 999999, new int[]{1000000});
        add(cases, 20, new int[]{10,2,1,5});
        add(cases, 50, new int[]{1,2});
        add(cases, 97, new int[]{99,98,97,96});

        Random r = new Random(42027L);
        // Small targets and a variety of denomination sets.
        while (cases.size() < 40) {
            int x = 1 + r.nextInt(150);
            add(cases, x, unique(r, 1 + r.nextInt(12), 1, 50));
        }
        // Medium targets with reachable and unreachable amounts.
        while (cases.size() < 70) {
            int x = 500 + r.nextInt(4501);
            add(cases, x, unique(r, 1 + r.nextInt(40), 1, 1000));
        }
        // Larger cases: small/large coins, with random order.
        while (cases.size() < 90) {
            int x = 10000 + r.nextInt(140001);
            int type = cases.size() % 3;
            int[] a = type == 0 ? unique(r, 60, 1, 500) :
                      type == 1 ? unique(r, 30, x / 2, 1000000) :
                                  unique(r, 40, 1, 1000000);
            add(cases, x, a);
        }

        // Maximum target and denomination count, and arithmetic boundaries.
        add(cases, 1000000, consecutive(100, 1, 1));
        add(cases, 999999, consecutive(100, 2, 2));
        add(cases, 1000000, consecutive(100, 2, 2));
        add(cases, 1000000, consecutive(100, 999901, 1));
        add(cases, 1000000, new int[]{1});
        add(cases, 1000000, new int[]{999983, 17, 1});
        add(cases, 999999, unique(r, 100, 1, 1000000));
        int[] reversed = consecutive(100, 1, 1);
        for (int i = 0; i < reversed.length / 2; i++) {
            int temp = reversed[i]; reversed[i] = reversed[99-i]; reversed[99-i] = temp;
        }
        add(cases, 999983, reversed);
        add(cases, 1000000, new int[]{4,6,10,14});
        add(cases, 1000000, unique(r, 100, 1, 10000));
        return cases;
    }

    static int[] unique(Random r, int n, int lo, int hi) {
        LinkedHashSet<Integer> values = new LinkedHashSet<>();
        while (values.size() < n) values.add(lo + r.nextInt(hi - lo + 1));
        int[] a = new int[n];
        int i = 0;
        for (int v : values) a[i++] = v;
        return a;
    }
    static int[] consecutive(int n, int start, int step) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = start + i * step;
        return a;
    }
    static void add(List<String> cases, int x, int[] a) {
        StringBuilder s = new StringBuilder().append(a.length).append(' ').append(x).append('\n');
        for (int i = 0; i < a.length; i++) {
            if (i > 0) s.append(' ');
            s.append(a[i]);
        }
        cases.add(s.append('\n').toString());
    }
}
