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

    static final int MAX = 1000000000;

    static List<String> buildCases() {
        List<String> cases = new ArrayList<>();
        add(cases,new int[][]{{2,4,4},{3,6,6},{6,8,2},{5,7,3}});
        add(cases,new int[][]{{1,1,1}});
        add(cases,new int[][]{{MAX,MAX,MAX}});
        add(cases,new int[][]{{1,3,10},{3,5,20}});
        add(cases,new int[][]{{1,3,10},{4,5,20}});
        add(cases,new int[][]{{1,1,4},{1,1,9},{1,1,3}});
        add(cases,new int[][]{{1,10,100},{2,3,200},{4,5,300}});
        add(cases,new int[][]{{5,7,1},{1,2,5},{3,4,8}});
        add(cases,new int[][]{{1,MAX,MAX},{2,MAX-1,MAX}});
        add(cases,new int[][]{{1,1,MAX},{2,2,MAX},{3,3,MAX}});
        add(cases,new int[][]{{1,2,7},{1,2,7},{3,4,3}});
        add(cases,new int[][]{{1,2,10},{2,2,10},{3,3,10}});

        Random r=new Random(172027L);
        while(cases.size()<40)add(cases,make(r,2+r.nextInt(18),0,30));
        while(cases.size()<70)add(cases,make(r,50+r.nextInt(951),cases.size()%4,100000));
        while(cases.size()<90)add(cases,make(r,1000+r.nextInt(19001),cases.size()%4,MAX));

        // High rewards, maximum N, touching intervals and widely varied dates.
        add(cases,make(r,200000,1,MAX));
        add(cases,make(r,200000,2,MAX));
        add(cases,make(r,200000,3,MAX));
        int[][] single=new int[200000][3];
        for(int i=0;i<single.length;i++){single[i][0]=single[i][1]=i+1;single[i][2]=MAX;}
        add(cases,single);
        add(cases,make(r,200000,0,MAX));
        add(cases,make(r,100000,1,MAX));
        add(cases,make(r,100000,2,MAX));
        add(cases,make(r,20000,0,MAX));
        add(cases,make(r,20000,1,MAX));
        add(cases,make(r,200000,3,MAX));
        return cases;
    }

    static int[][] make(Random r,int n,int type,int maxDay){
        int[][] p=new int[n][3];
        for(int i=0;i<n;i++){
            int a,b;
            if(type==1){
                // Consecutive disjoint single-day projects, with random order.
                a=b=i+1;
            }else if(type==2){
                // All overlap a shared day.
                int mid=maxDay/2;
                a=1+r.nextInt(Math.max(1,mid));
                b=mid+r.nextInt(maxDay-mid+1);
                b=Math.max(a,b);
            }else if(type==3){
                // Adjacent intervals share endpoints.
                a=1+i/2;
                b=a+1;
            }else{
                a=1+r.nextInt(maxDay);
                b=a+r.nextInt(maxDay-a+1);
            }
            p[i][0]=a;p[i][1]=b;p[i][2]=1+r.nextInt(MAX);
        }
        for(int i=n-1;i>0;i--){int j=r.nextInt(i+1);int[] t=p[i];p[i]=p[j];p[j]=t;}
        return p;
    }
    static void add(List<String> cases,int[][] projects){
        StringBuilder s=new StringBuilder().append(projects.length).append('\n');
        for(int[] p:projects)s.append(p[0]).append(' ').append(p[1]).append(' ').append(p[2]).append('\n');
        cases.add(s.toString());
    }
}
