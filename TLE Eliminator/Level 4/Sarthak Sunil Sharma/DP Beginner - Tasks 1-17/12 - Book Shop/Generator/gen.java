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
        add(cases,10,new int[]{4,8,5,3},new int[]{5,12,8,1});
        add(cases,1,new int[]{1},new int[]{1});
        add(cases,1,new int[]{2},new int[]{1000});
        add(cases,1000,new int[]{1000},new int[]{1000});
        add(cases,10,new int[]{5,5,5},new int[]{6,6,6});
        add(cases,7,new int[]{4,3,3},new int[]{8,5,5});
        add(cases,6,new int[]{4,3,3},new int[]{7,5,5});
        add(cases,100,new int[]{1,2,3},new int[]{1000,1000,1000});
        add(cases,1,new int[]{1,1,1},new int[]{1,10,1000});
        add(cases,100,new int[]{101,102,1000},new int[]{1000,1,1000});
        add(cases,10,new int[]{10,1,9},new int[]{999,120,900});
        add(cases,5,new int[]{1,2,3,4,5},new int[]{5,4,3,2,1});

        Random r = new Random(122027L);
        while(cases.size()<40) addRandom(cases,r,1+r.nextInt(20),1+r.nextInt(100),0);
        while(cases.size()<70) addRandom(cases,r,20+r.nextInt(181),100+r.nextInt(9901),cases.size()%3);
        while(cases.size()<90) addRandom(cases,r,100+r.nextInt(401),10000+r.nextInt(40001),cases.size()%3);

        int[] p=new int[1000],s=new int[1000];
        Arrays.fill(p,1);Arrays.fill(s,1000);add(cases,100000,p,s);
        Arrays.fill(p,1000);Arrays.fill(s,1000);add(cases,100000,p,s);
        add(cases,1,p,s);
        for(int i=0;i<1000;i++){p[i]=i+1;s[i]=1000-i;}
        add(cases,100000,p,s);
        for(int i=0;i<1000;i++){p[i]=1000-i;s[i]=1000-i;}
        add(cases,100000,p,s);
        addRandom(cases,r,1000,100000,0);
        addRandom(cases,r,1000,100000,1);
        addRandom(cases,r,1000,99999,2);
        addRandom(cases,r,1000,100,0);
        addRandom(cases,r,1000,100000,2);
        return cases;
    }

    static void addRandom(List<String> cases,Random r,int n,int x,int type){
        int[] p=new int[n],s=new int[n];
        for(int i=0;i<n;i++){
            p[i]=type==1?1+r.nextInt(20):type==2?900+r.nextInt(101):1+r.nextInt(1000);
            s[i]=1+r.nextInt(1000);
        }
        add(cases,x,p,s);
    }
    static void add(List<String> cases,int x,int[] prices,int[] pages){
        StringBuilder b=new StringBuilder().append(prices.length).append(' ').append(x).append('\n');
        append(b,prices);append(b,pages);
        cases.add(b.toString());
    }
    static void append(StringBuilder b,int[] a){
        for(int i=0;i<a.length;i++){if(i>0)b.append(' ');b.append(a[i]);}
        b.append('\n');
    }
}
