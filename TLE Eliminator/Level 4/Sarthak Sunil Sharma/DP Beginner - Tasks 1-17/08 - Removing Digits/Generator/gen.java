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
        for (int n : new int[]{27,1,2,3,4,5,6,7,8,9,10,11,19,20,99,100,101,109,110,111,909,999,1000,1001,10000,10001,99999}) {
            values.add(n);
        }
        Random r = new Random(82027L);
        while (values.size() < 45) values.add(12 + r.nextInt(989));
        while (values.size() < 65) values.add(1001 + r.nextInt(98998));
        while (values.size() < 85) values.add(100001 + r.nextInt(799998));

        // Decimal boundaries, repeated digits, and near-maximum values.
        for (int n : new int[]{100000,100001,101010,111111,222222,555555,777777,888888,909090,990000,999991,999997,999998,999999,1000000}) {
            values.add(n);
        }
        while (values.size() < 100) values.add(900000 + r.nextInt(100000));

        List<String> cases = new ArrayList<>();
        for (int n : values) cases.add(n + "\n");
        return cases;
    }
}
