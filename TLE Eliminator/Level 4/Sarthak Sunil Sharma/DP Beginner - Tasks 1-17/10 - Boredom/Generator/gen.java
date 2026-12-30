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

    static final int MAX = 100000;

    static List<String> buildCases() {
        List<String> cases = new ArrayList<>();
        add(cases,new int[]{1,2,1,3,2,2,2,2,3});
        add(cases,new int[]{1,2});
        add(cases,new int[]{1,2,3});
        add(cases,new int[]{1});
        add(cases,new int[]{MAX});
        add(cases,new int[]{5,5,5,5});
        add(cases,new int[]{1,3,5,7,9});
        add(cases,new int[]{1,2,3,4,5,6,7,8});
        add(cases,new int[]{MAX,MAX-1,MAX-2,MAX});
        add(cases,new int[]{2,2,3,3,4,4,4});
        add(cases,new int[]{9,1,7,3,5,3,7,1});
        add(cases,new int[]{100,101,101,102,102,102});

        Random r = new Random(102027L);
        while(cases.size()<40) {
            add(cases,make(r,2+r.nextInt(39),0,20));
        }
        while(cases.size()<70) {
            add(cases,make(r,50+r.nextInt(951),cases.size()%5,MAX));
        }
        while(cases.size()<90) {
            add(cases,make(r,1000+r.nextInt(19001),cases.size()%5,MAX));
        }

        // Maximum-length arrays with overflow, adjacent values, gaps and random values.
        int[] allMax=new int[MAX], allOne=new int[MAX], alternating=new int[MAX], increasing=new int[MAX], descending=new int[MAX];
        Arrays.fill(allMax,MAX);
        Arrays.fill(allOne,1);
        for(int i=0;i<MAX;i++){
            alternating[i] = i%2==0 ? MAX : MAX-1;
            increasing[i]=i+1;
            descending[i]=MAX-i;
        }
        add(cases,allMax);
        add(cases,allOne);
        add(cases,alternating);
        add(cases,increasing);
        add(cases,descending);
        add(cases,make(r,MAX,0,MAX));
        add(cases,make(r,MAX,1,MAX));
        add(cases,make(r,MAX,2,MAX));
        add(cases,make(r,MAX,3,MAX));
        add(cases,make(r,MAX,4,MAX));
        return cases;
    }

    static int[] make(Random r, int n, int type, int max) {
        int[] a=new int[n];
        for(int i=0;i<n;i++) {
            switch(type) {
                case 1: a[i]=1+2*r.nextInt(50000); break;
                case 2: a[i]=MAX-r.nextInt(8); break;
                case 3: a[i]=40000+r.nextInt(100); break;
                case 4: a[i]=1+r.nextInt(100); break;
                default: a[i]=1+r.nextInt(max); break;
            }
        }
        return a;
    }
    static void add(List<String> cases,int[] a) {
        StringBuilder s=new StringBuilder().append(a.length).append('\n');
        for(int i=0;i<a.length;i++) {
            if(i>0)s.append(' ');
            s.append(a[i]);
        }
        cases.add(s.append('\n').toString());
    }
}
