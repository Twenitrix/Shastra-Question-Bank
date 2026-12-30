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
        LinkedHashSet<Integer> values = new LinkedHashSet<>();
        for (int n : new int[]{3,1,2,4,5,6,7,8,9,10,11,12,49,50,51}) values.add(n);
        Random r = new Random(32027L);

        // Small, medium and large target sums; keep all 100 distinct.
        while (values.size() < 40) values.add(13 + r.nextInt(488));
        while (values.size() < 70) values.add(501 + r.nextInt(99500));
        while (values.size() < 95) values.add(100001 + r.nextInt(899995));

        for (int n = 999996; n <= 1000000; n++) values.add(n);
        List<String> cases = new ArrayList<>();
        for (int n : values) cases.add(n + "\n");
        return cases;
    }
}
