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
        LinkedHashSet<Integer> values=new LinkedHashSet<>();
        for(int n:new int[]{2,4,1,3,5,6,7,8,9,10,11,12,15,16,17,31,32,33,63,64,65,99,100,101,999,1000,1001})values.add(n);

        Random r=new Random(162027L);
        while(values.size()<45)values.add(100+r.nextInt(9901));
        while(values.size()<70)values.add(10001+r.nextInt(989999));
        while(values.size()<90)values.add(1000001+r.nextInt(8999994));

        // Powers of two and maximum valid lengths.
        for(int n:new int[]{1048575,1048576,1048577,4194303,4194304,4194305,9999997,9999998,9999999,10000000})values.add(n);
        while(values.size()<100)values.add(9000000+r.nextInt(1000000));

        List<String> cases=new ArrayList<>();
        for(int n:values)cases.add(n+"\n");
        return cases;
    }
}
