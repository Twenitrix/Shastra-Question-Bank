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
        add(cases,new int[]{4,2,5,2});
        add(cases,new int[]{1});
        add(cases,new int[]{1000});
        add(cases,new int[]{1,1,1,1});
        add(cases,new int[]{2,2,2,2});
        add(cases,new int[]{1,2,4,8,16,32,64,128,256,512});
        add(cases,new int[]{1000,999});
        add(cases,new int[]{3,6,9,12});
        add(cases,new int[]{1000,1,1000,1});
        add(cases,new int[]{5,1,8,2,7,3});
        add(cases,new int[]{1000,1000,1000});
        add(cases,new int[]{7,7,14,21});

        Random r=new Random(142027L);
        while(cases.size()<40)add(cases,make(r,2+r.nextInt(15),0,30));
        while(cases.size()<70)add(cases,make(r,20+r.nextInt(31),cases.size()%3,1000));
        while(cases.size()<90)add(cases,make(r,50+r.nextInt(50),cases.size()%3,1000));

        int[] a=new int[100];
        Arrays.fill(a,1);add(cases,a);
        Arrays.fill(a,1000);add(cases,a);
        for(int i=0;i<100;i++)a[i]=i+1;add(cases,a);
        for(int i=0;i<100;i++)a[i]=1000-i;add(cases,a);
        for(int i=0;i<100;i++)a[i]=(i%2==0)?1:1000;add(cases,a);
        add(cases,make(r,100,0,1000));
        add(cases,make(r,100,1,1000));
        add(cases,make(r,100,2,1000));
        add(cases,make(r,100,0,1000));
        add(cases,make(r,100,0,1000));
        return cases;
    }
    static int[] make(Random r,int n,int type,int max){
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=type==1?10*(1+r.nextInt(100)):type==2?900+r.nextInt(101):1+r.nextInt(max);
        }
        return a;
    }
    static void add(List<String> cases,int[] a){
        StringBuilder b=new StringBuilder().append(a.length).append('\n');
        for(int i=0;i<a.length;i++){if(i>0)b.append(' ');b.append(a[i]);}
        cases.add(b.append('\n').toString());
    }
}
