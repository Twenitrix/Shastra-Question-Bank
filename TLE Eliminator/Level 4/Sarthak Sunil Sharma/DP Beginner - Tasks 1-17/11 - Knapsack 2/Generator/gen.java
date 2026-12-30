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

    static final int MAX_W = 1000000000;

    static List<String> buildCases() {
        List<String> cases = new ArrayList<>();
        add(cases,8,new int[][]{{3,30},{4,50},{5,60}});
        add(cases,MAX_W,new int[][]{{MAX_W,10}});
        add(cases,15,new int[][]{{6,5},{5,6},{6,4},{6,6},{3,5},{7,2}});
        add(cases,1,new int[][]{{1,1}});
        add(cases,1,new int[][]{{1,1000},{1,999},{1,1}});
        add(cases,10,new int[][]{{5,6},{5,6},{5,6}});
        add(cases,10,new int[][]{{2,10},{3,20},{4,30}});
        add(cases,10,new int[][]{{10,999},{1,120},{9,900}});
        add(cases,MAX_W,new int[][]{{MAX_W,1000},{MAX_W,999},{MAX_W,998}});
        add(cases,MAX_W,new int[][]{{1,1000},{MAX_W-1,1000},{MAX_W,999}});
        add(cases,10,new int[][]{{6,9},{5,8},{5,8}});
        add(cases,15,new int[][]{{1,1},{2,2},{3,3},{4,4},{5,5}});

        Random r = new Random(112027L);
        while (cases.size()<40) {
            int capacity=1+r.nextInt(80);
            add(cases,capacity,make(r,1+r.nextInt(15),capacity,30,0));
        }
        while (cases.size()<70) {
            int capacity=100+r.nextInt(9901);
            add(cases,capacity,make(r,10+r.nextInt(51),capacity,1000,cases.size()%3));
        }
        while (cases.size()<90) {
            int capacity=1000000+r.nextInt(999000001);
            add(cases,capacity,make(r,50+r.nextInt(51),capacity,1000,cases.size()%3));
        }

        // Maximum N, W and values, with light and extremely heavy items.
        int[][] identical=new int[100][2], heavy=new int[100][2], light=new int[100][2], varied=new int[100][2];
        for(int i=0;i<100;i++){
            identical[i][0]=10000000; identical[i][1]=1000;
            heavy[i][0]=MAX_W; heavy[i][1]=1000;
            light[i][0]=1; light[i][1]=1000;
            varied[i][0]=10000000+i*1000000; varied[i][1]=1000-i;
        }
        add(cases,MAX_W,identical);
        add(cases,MAX_W,heavy);
        add(cases,MAX_W,light);
        add(cases,MAX_W,varied);
        add(cases,1,make(r,100,1,1000,0));
        add(cases,100,make(r,100,100,1000,1));
        add(cases,MAX_W,make(r,100,MAX_W,1000,0));
        add(cases,MAX_W,make(r,100,MAX_W,1000,1));
        add(cases,MAX_W,make(r,100,MAX_W,1000,2));
        add(cases,999999999,make(r,100,999999999,1000,0));
        return cases;
    }
    static int[][] make(Random r,int n,int cap,int vmax,int type) {
        int[][] a=new int[n][2];
        for(int i=0;i<n;i++) {
            int w;
            if(type==1) w=1+r.nextInt(Math.max(1,cap/Math.max(1,n)));
            else if(type==2) w=cap-r.nextInt(Math.max(1,cap/10));
            else w=1+r.nextInt(cap);
            a[i][0]=w;
            a[i][1]=1+r.nextInt(vmax);
        }
        return a;
    }
    static void add(List<String> cases,int capacity,int[][] items) {
        StringBuilder s=new StringBuilder().append(items.length).append(' ').append(capacity).append('\n');
        for(int[] item:items) s.append(item[0]).append(' ').append(item[1]).append('\n');
        cases.add(s.toString());
    }
}
