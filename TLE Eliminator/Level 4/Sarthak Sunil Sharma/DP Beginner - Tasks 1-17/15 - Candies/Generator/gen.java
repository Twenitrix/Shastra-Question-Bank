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
        add(cases,4,new int[]{1,2,3});
        add(cases,10,new int[]{9});
        add(cases,0,new int[]{0,0});
        add(cases,100000,new int[]{100000,100000,100000,100000});
        add(cases,0,new int[]{0});
        add(cases,1,new int[]{0});
        add(cases,1,new int[]{1});
        add(cases,5,new int[]{5});
        add(cases,5,new int[]{0,0,0});
        add(cases,5,new int[]{1,1,1});
        add(cases,6,new int[]{1,2,3});
        add(cases,5,new int[]{0,5,0,5});
        add(cases,3,new int[]{3,3,3,3});
        add(cases,5,new int[]{2,2,2});

        Random r=new Random(152027L);
        while(cases.size()<40){
            int k=1+r.nextInt(40);
            add(cases,k,make(r,2+r.nextInt(15),k,cases.size()%3));
        }
        while(cases.size()<70){
            int k=100+r.nextInt(4901);
            add(cases,k,make(r,10+r.nextInt(61),k,cases.size()%4));
        }
        while(cases.size()<90){
            int k=5000+r.nextInt(45001);
            add(cases,k,make(r,30+r.nextInt(70),k,cases.size()%4));
        }

        // Maximum N and K, modular arithmetic, zero/all caps, exact and impossible totals.
        int[] a=new int[100];
        Arrays.fill(a,100000);add(cases,100000,a);
        Arrays.fill(a,0);add(cases,100000,a);
        add(cases,0,a);
        Arrays.fill(a,1000);add(cases,100000,a);
        Arrays.fill(a,999);add(cases,100000,a);
        Arrays.fill(a,1);add(cases,50,a);
        for(int i=0;i<100;i++)a[i]=i%2==0?0:100000;add(cases,100000,a);
        add(cases,100000,make(r,100,100000,0));
        add(cases,100000,make(r,100,100000,1));
        add(cases,100000,make(r,100,100000,3));
        return cases;
    }

    static int[] make(Random r,int n,int k,int type){
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            if(type==1) a[i]=r.nextInt(Math.max(1,k/n)+1);
            else if(type==2) a[i]=i%2==0?0:k;
            else if(type==3) a[i]=r.nextBoolean()?0:r.nextInt(k+1);
            else a[i]=r.nextInt(k+1);
            a[i]=Math.min(k,a[i]);
        }
        return a;
    }
    static void add(List<String> cases,int k,int[] a){
        StringBuilder s=new StringBuilder().append(a.length).append(' ').append(k).append('\n');
        for(int i=0;i<a.length;i++){if(i>0)s.append(' ');s.append(a[i]);}
        String input=s.append('\n').toString();
        if(!cases.contains(input)) cases.add(input);
    }
}
