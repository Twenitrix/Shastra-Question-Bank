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
        List<String> cases=new ArrayList<>();
        add(cases,"LOVE","MOVIE");
        add(cases,"A","A");
        add(cases,"A","Z");
        add(cases,"A","AAAAA");
        add(cases,"AAAAA","A");
        add(cases,"ABC","ABD");
        add(cases,"ABCD","XYZ");
        add(cases,"ABABAB","BABABA");
        add(cases,"ABCDEF","FEDCBA");
        add(cases,"KITTEN","SITTING");
        add(cases,"AAAA","BBBB");
        add(cases,"ABCD","ABCD");

        Random r=new Random(182027L);
        while(cases.size()<40){
            int n=1+r.nextInt(30),m=1+r.nextInt(30);
            add(cases,make(r,n,5),make(r,m,5));
        }
        while(cases.size()<70){
            int n=30+r.nextInt(271),m=30+r.nextInt(271);
            String a=make(r,n,26);
            add(cases,a,cases.size()%3==0?mutate(r,a):make(r,m,26));
        }
        while(cases.size()<90){
            int n=500+r.nextInt(1001),m=500+r.nextInt(1001);
            String a=make(r,n,4+r.nextInt(23));
            add(cases,a,cases.size()%4==0?mutate(r,a):make(r,m,26));
        }

        String a=repeat('A',5000),b=repeat('B',5000),c=make(r,5000,26);
        add(cases,a,a);
        add(cases,a,b);
        add(cases,c,c);
        add(cases,c,mutate(r,c));
        add(cases,make(r,5000,26),make(r,5000,26));
        add(cases,make(r,5000,2),make(r,5000,2));
        add(cases,"A",a);
        add(cases,b,"A");
        add(cases,make(r,5000,26),make(r,4999,26));
        add(cases,make(r,5000,26),make(r,200,26));
        return cases;
    }
    static String make(Random r,int n,int alphabet){
        StringBuilder s=new StringBuilder(n);
        for(int i=0;i<n;i++)s.append((char)('A'+r.nextInt(alphabet)));
        return s.toString();
    }
    static String repeat(char c,int n){
        char[] a=new char[n];Arrays.fill(a,c);return new String(a);
    }
    static String mutate(Random r,String s){
        char[] a=s.toCharArray();
        for(int i=0;i<a.length;i++)if(r.nextInt(10)==0)a[i]=(char)('A'+r.nextInt(26));
        return new String(a);
    }
    static void add(List<String> cases,String a,String b){
        String input=a+"\n"+b+"\n";
        if(!cases.contains(input))cases.add(input);
    }
}
