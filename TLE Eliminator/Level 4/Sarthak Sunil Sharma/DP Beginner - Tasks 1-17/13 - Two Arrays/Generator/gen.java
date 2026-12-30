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
        LinkedHashSet<String> cases = new LinkedHashSet<>();
        add(cases,2,2);add(cases,10,1);add(cases,723,9);
        for(int m=1;m<=10;m++){add(cases,1,m);add(cases,1000,m);}
        add(cases,2,1);add(cases,2,10);add(cases,3,2);add(cases,3,10);
        add(cases,999,10);add(cases,998,10);add(cases,500,10);

        Random r=new Random(132027L);
        while(cases.size()<50)add(cases,1+r.nextInt(20),1+r.nextInt(10));
        while(cases.size()<75)add(cases,21+r.nextInt(479),1+r.nextInt(10));
        while(cases.size()<100)add(cases,501+r.nextInt(500),1+r.nextInt(10));
        return new ArrayList<>(cases);
    }
    static void add(Set<String> cases,int n,int m){
        cases.add(n+" "+m+"\n");
    }
}
