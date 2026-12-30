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

    static class Query {
        int[] a;
        int k,z;
        Query(int[] a,int k,int z){this.a=a;this.k=k;this.z=z;}
    }
    static Query q(int[] a,int k,int z){return new Query(a,k,z);}

    static List<String> buildCases() {
        List<String> cases=new ArrayList<>();
        add(cases,q(new int[]{1,5,4,3,2},4,0),q(new int[]{1,5,4,3,2},4,1),
            q(new int[]{10,20,30,40,50},4,4),q(new int[]{4,6,8,2,9,9,7,4,10,9},7,3));
        add(cases,q(new int[]{1,1},1,0));
        add(cases,q(new int[]{10000,1},1,1));
        add(cases,q(new int[]{10000,10000,1},2,2));
        add(cases,q(new int[]{1,10000,10000,1,1},3,1));
        add(cases,q(new int[]{1,10000,10000,1,1},4,1));
        add(cases,q(new int[]{9,8,7,6,5,4,3,2,1},8,5));
        add(cases,q(new int[]{1,2,3,4,5,6,7,8},7,5));
        add(cases,q(new int[]{9,9,9,9,9,9,9,9},7,5));
        add(cases,q(new int[]{1,1,1,10000,10000,1,1,1},7,5));

        Random r=new Random(202027L);
        while(cases.size()<40){
            Query[] a=new Query[1+r.nextInt(10)];
            for(int i=0;i<a.length;i++)a[i]=make(r,2+r.nextInt(18),i%4);
            add(cases,a);
        }
        while(cases.size()<70){
            Query[] a=new Query[1+r.nextInt(5)];
            for(int i=0;i<a.length;i++)a[i]=make(r,100+r.nextInt(901),i%4);
            add(cases,a);
        }
        while(cases.size()<90){
            Query[] a=new Query[1+r.nextInt(4)];
            for(int i=0;i<a.length;i++)a[i]=make(r,1000+r.nextInt(9001),(cases.size()+i)%4);
            add(cases,a);
        }

        // Maximum individual length and total length; maximum test count.
        add(cases,make(r,100000,0),make(r,100000,1),make(r,100000,2));
        add(cases,make(r,100000,3));
        int[] a=new int[100000];
        Arrays.fill(a,10000);add(cases,q(a,99999,5));
        for(int i=0;i<a.length;i++)a[i]=i%2==0?10000:1;
        add(cases,q(a,99999,5));
        add(cases,make(r,100000,0));
        add(cases,q(make(r,100000,1).a,99999,0));
        add(cases,q(make(r,100000,2).a,1,1));
        Query[] many=new Query[10000];
        for(int i=0;i<many.length;i++)many[i]=make(r,2,i%4);
        add(cases,many);
        add(cases,make(r,50000,0),make(r,50000,1),make(r,50000,3));
        add(cases,q(make(r,100000,3).a,99998,5));
        return cases;
    }
    static Query make(Random r,int n,int type){
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            if(type==1)a[i]=i%2==0?10000:1;
            else if(type==2)a[i]=1+i%10000;
            else if(type==3)a[i]=1+r.nextInt(10);
            else a[i]=1+r.nextInt(10000);
        }
        int k=1+r.nextInt(n-1),z=r.nextInt(Math.min(5,k)+1);
        if(n>=100000){k=n-1;z=5;}
        return q(a,k,z);
    }
    static void add(List<String> cases,Query... queries){
        StringBuilder s=new StringBuilder().append(queries.length).append('\n');
        for(Query q:queries){
            s.append(q.a.length).append(' ').append(q.k).append(' ').append(q.z).append('\n');
            for(int i=0;i<q.a.length;i++){if(i>0)s.append(' ');s.append(q.a[i]);}
            s.append('\n');
        }
        String input=s.toString();
        if(!cases.contains(input))cases.add(input);
    }
}
