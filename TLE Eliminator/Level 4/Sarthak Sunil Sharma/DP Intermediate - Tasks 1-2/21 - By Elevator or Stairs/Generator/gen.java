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
        add(cases,2,new int[]{7,6,18,6,16,18,1,17,17},new int[]{6,9,3,10,9,1,10,1,5});
        add(cases,1,new int[]{3,2,3,1,3,3,1,4,1},new int[]{1,2,3,4,4,1,2,1,3});
        add(cases,1,new int[]{1},new int[]{1});
        add(cases,1,new int[]{1000},new int[]{1});
        add(cases,1000,new int[]{1000},new int[]{1});
        add(cases,1000,new int[]{1},new int[]{1000});
        add(cases,2,new int[]{3,3,3,3},new int[]{1,1,1,1});
        add(cases,1,new int[]{100,1,100,1,100},new int[]{1,100,1,100,1});
        add(cases,1000,new int[]{1000,1,1000,1,1000},new int[]{1,1000,1,1000,1});
        add(cases,5,new int[]{3,3,3,3,3,3},new int[]{2,2,2,2,2,2});
        add(cases,4,new int[]{6,1,6,1,6,1},new int[]{1,6,1,6,1,6});
        add(cases,10,new int[]{5,5,5,5},new int[]{5,5,5,5});

        Random r=new Random(212027L);
        while(cases.size()<40)make(cases,r,2+r.nextInt(30),1+r.nextInt(1000),0);
        while(cases.size()<70)make(cases,r,30+r.nextInt(971),1+r.nextInt(1000),cases.size()%4);
        while(cases.size()<90)make(cases,r,1000+r.nextInt(9001),1+r.nextInt(1000),cases.size()%4);

        make(cases,r,200000,1,1);
        make(cases,r,200000,1000,2);
        make(cases,r,200000,1000,1);
        make(cases,r,200000,1,3);
        make(cases,r,200000,1000,3);
        make(cases,r,200000,1000,0);
        make(cases,r,200000,1,0);
        make(cases,r,100000,500,0);
        make(cases,r,100000,1000,1);
        make(cases,r,200000,500,0);
        return cases;
    }
    static void make(List<String> cases,Random r,int n,int c,int type){
        int[] a=new int[n-1],b=new int[n-1];
        for(int i=0;i<n-1;i++){
            if(type==1){a[i]=1000;b[i]=1;}
            else if(type==2){a[i]=1;b[i]=1000;}
            else if(type==3){a[i]=i%2==0?1000:1;b[i]=i%2==0?1:1000;}
            else{a[i]=1+r.nextInt(1000);b[i]=1+r.nextInt(1000);}
        }
        add(cases,c,a,b);
    }
    static void add(List<String> cases,int c,int[] a,int[] b){
        StringBuilder s=new StringBuilder().append(a.length+1).append(' ').append(c).append('\n');
        append(s,a);append(s,b);
        String input=s.toString();
        if(!cases.contains(input))cases.add(input);
    }
    static void append(StringBuilder s,int[] a){
        for(int i=0;i<a.length;i++){if(i>0)s.append(' ');s.append(a[i]);}
        s.append('\n');
    }
}
