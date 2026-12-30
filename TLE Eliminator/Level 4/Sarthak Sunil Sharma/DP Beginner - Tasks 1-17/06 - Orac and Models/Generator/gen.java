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

    static final int MAX_SIZE = 1000000000;

    static List<String> buildCases() {
        List<String> cases = new ArrayList<>();
        add(cases, new int[][]{{5,3,4,6},{1,4,2,3,6,4,9},{5,4,3,2,1},{9}});
        add(cases, new int[][]{{1}});
        add(cases, new int[][]{{MAX_SIZE}});
        add(cases, new int[][]{{1,2},{2,1},{1,1}});
        add(cases, new int[][]{{3,6,7,7,7,7}});
        add(cases, new int[][]{{1,2,3,4,5,6,7,8}});
        add(cases, new int[][]{{8,7,6,5,4,3,2,1}});
        add(cases, new int[][]{{5,5,5,5,5,5,5,5}});
        add(cases, new int[][]{{10,1,2,10,3,2,4,5}});
        add(cases, new int[][]{{1,MAX_SIZE,1,MAX_SIZE,1,MAX_SIZE,1,MAX_SIZE}});

        Random r = new Random(62027L);
        // Small arrays with many ties and multiple queries.
        while (cases.size() < 40) {
            int t = 1 + r.nextInt(10);
            int[][] a = new int[t][];
            for (int i = 0; i < t; i++) a[i] = make(r, 1+r.nextInt(30), i % 3 == 0 ? 4 : 0);
            add(cases, a);
        }

        // Medium cases with unusual sizes and arrangements.
        while (cases.size() < 70) {
            int t = 1 + r.nextInt(5);
            int[][] a = new int[t][];
            for (int i = 0; i < t; i++) a[i] = make(r, 100+r.nextInt(901), (cases.size()+i)%6);
            add(cases, a);
        }

        // Larger mixed arrangements, including deep divisibility paths.
        while (cases.size() < 90) {
            int t = 1 + r.nextInt(4);
            int[][] a = new int[t][];
            for (int i = 0; i < t; i++) a[i] = make(r, 1000+r.nextInt(9001), (cases.size()+i)%6);
            add(cases, a);
        }

        // Maximum total n, maximum query count and size extremes.
        for (int type = 0; type < 6; type++) add(cases, new int[][]{make(r,100000,type)});
        int[][] many = new int[100][];
        for (int i = 0; i < many.length; i++) many[i] = make(r,1000,i%6);
        add(cases, many);
        int[][] singletons = new int[100][];
        for (int i = 0; i < singletons.length; i++) singletons[i] = new int[]{1+r.nextInt(MAX_SIZE)};
        add(cases, singletons);
        add(cases, new int[][]{make(r,50000,1),make(r,50000,2)});
        add(cases, new int[][]{make(r,99999,5),new int[]{MAX_SIZE}});
        return cases;
    }

    static int[] make(Random r, int n, int type) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            switch (type) {
                case 1: a[i] = i+1; break;
                case 2: a[i] = n-i; break;
                case 3: a[i] = MAX_SIZE; break;
                case 4: a[i] = 1+r.nextInt(5); break;
                case 5:
                    // Powers of two can form a strict increasing chain.
                    int k = i+1;
                    a[i] = (k & (k-1)) == 0 ? k : (i%2==0 ? MAX_SIZE : 1);
                    break;
                default: a[i] = 1+r.nextInt(MAX_SIZE); break;
            }
        }
        return a;
    }

    static void add(List<String> cases, int[][] queries) {
        StringBuilder s = new StringBuilder().append(queries.length).append('\n');
        for (int[] a : queries) {
            s.append(a.length).append('\n');
            for (int i = 0; i < a.length; i++) {
                if (i > 0) s.append(' ');
                s.append(a[i]);
            }
            s.append('\n');
        }
        cases.add(s.toString());
    }
}
