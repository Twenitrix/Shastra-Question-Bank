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
        add(cases,new int[]{30,60,80});
        add(cases,new int[]{50});
        add(cases,new int[]{42,1,42,99,42});
        add(cases,new int[]{1});
        add(cases,new int[]{99});
        add(cases,new int[]{1,1,1});
        add(cases,new int[]{99,99,99});
        add(cases,new int[]{50,50,50});
        add(cases,new int[]{1,99,50});
        add(cases,new int[]{25,25,25,25,25});
        add(cases,new int[]{75,75,75,75,75});
        add(cases,new int[]{1,99,1,99,50,1,99});

        Random r=new Random(192027L);
        while(cases.size()<40)add(cases,make(r,1+2*r.nextInt(20),cases.size()%3));
        while(cases.size()<70)add(cases,make(r,41+2*r.nextInt(230),cases.size()%4));
        while(cases.size()<90)add(cases,make(r,501+2*r.nextInt(750),cases.size()%4));

        int[] a=new int[2999];
        Arrays.fill(a,1);add(cases,a);
        Arrays.fill(a,99);add(cases,a);
        Arrays.fill(a,50);add(cases,a);
        for(int i=0;i<a.length;i++)a[i]=i%2==0?1:99;add(cases,a);
        for(int i=0;i<a.length;i++)a[i]=i%2==0?49:51;add(cases,a);
        add(cases,make(r,2999,0));
        add(cases,make(r,2999,1));
        add(cases,make(r,2999,2));
        add(cases,make(r,2997,3));
        add(cases,make(r,1999,0));
        return cases;
    }
    static int[] make(Random r,int n,int type){
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            if(type==1)a[i]=1+r.nextInt(10);
            else if(type==2)a[i]=90+r.nextInt(10);
            else if(type==3)a[i]=45+r.nextInt(11);
            else a[i]=1+r.nextInt(99);
        }
        return a;
    }
    static void add(List<String> cases,int[] a){
        StringBuilder b=new StringBuilder().append(a.length).append('\n');
        for(int i=0;i<a.length;i++){
            if(i>0)b.append(' ');
            b.append("0.").append(a[i]/10).append(a[i]%10);
        }
        String input=b.append('\n').toString();
        if(!cases.contains(input))cases.add(input);
    }
}
