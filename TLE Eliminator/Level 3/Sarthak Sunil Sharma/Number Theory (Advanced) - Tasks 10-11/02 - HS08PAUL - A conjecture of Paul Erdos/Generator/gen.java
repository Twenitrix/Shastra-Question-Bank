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

    static final int LIMIT = 9999999;

    static List<String> buildCases() {
        List<String> cases = new ArrayList<>();
        add(cases, new int[]{1, 2, 10, LIMIT});
        add(cases, new int[]{1});
        add(cases, new int[]{LIMIT});
        add(cases, new int[]{1,2,3,4,5,6,7,8,9,10});
        add(cases, new int[]{16,17,18,19,20,25,26,27,36,37});
        add(cases, new int[]{80,81,82,83,84,85,96,97,98});
        add(cases, new int[]{999,1000,1001,9999,10000,10001});
        add(cases, new int[]{999999,1000000,1000001,9999998,LIMIT});
        add(cases, new int[]{2,2,5,5,1,LIMIT,1,LIMIT});
        add(cases, new int[]{10,9,8,7,6,5,4,3,2,1});

        Random r = new Random(22027L);
        while (cases.size() < 30) {
            int[] a = new int[90];
            for (int i = 0; i < a.length; i += 3) {
                int p = Solution.SPECIAL[r.nextInt(Solution.SPECIAL.length)];
                a[i] = p - 1;
                a[i + 1] = p;
                a[i + 2] = Math.min(LIMIT, p + 1);
            }
            add(cases, a);
        }
        while (cases.size() < 50) add(cases, random(r, 1 + r.nextInt(60), 10000));
        while (cases.size() < 75) add(cases, random(r, 100 + r.nextInt(901), LIMIT));
        while (cases.size() < 96) {
            int[] a = random(r, 1000 + r.nextInt(2001), LIMIT);
            if (cases.size() % 3 == 0) Arrays.sort(a);
            else if (cases.size() % 3 == 1) {
                for (int i = 0; i < a.length; i++) a[i] = (i % 2 == 0) ? 1 : LIMIT;
            }
            add(cases, a);
        }
        add(cases, random(r, 10000, LIMIT));
        int[] asc = new int[10000], desc = new int[10000], edges = new int[10000];
        for (int i = 0; i < 10000; i++) {
            asc[i] = 1 + (int)((long)i * (LIMIT-1) / 9999);
            desc[i] = LIMIT - (int)((long)i * (LIMIT-1) / 9999);
            int p = Solution.SPECIAL[r.nextInt(Solution.SPECIAL.length)];
            edges[i] = Math.min(LIMIT, p + i % 3 - 1);
        }
        add(cases, asc); add(cases, desc); add(cases, edges);
        return cases;
    }

    static int[] random(Random r, int t, int max) {
        int[] a = new int[t];
        for (int i = 0; i < t; i++) a[i] = 1 + r.nextInt(max);
        return a;
    }
    static void add(List<String> cases, int[] a) {
        StringBuilder s = new StringBuilder().append(a.length).append('\n');
        for (int n : a) s.append(n).append('\n');
        cases.add(s.toString());
    }
}
