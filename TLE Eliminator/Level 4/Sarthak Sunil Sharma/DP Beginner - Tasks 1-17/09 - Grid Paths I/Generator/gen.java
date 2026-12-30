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
        add(cases, new String[]{"....",".*..","...*","*..."});
        add(cases, new String[]{"."});
        add(cases, new String[]{"*"});
        add(cases, new String[]{"..",".."});
        add(cases, new String[]{"*.",".."});
        add(cases, new String[]{"..",".*"});
        add(cases, new String[]{".*","*."});
        add(cases, new String[]{"..","*."});
        add(cases, new String[]{".*",".."});
        add(cases, new String[]{"...", "***", "..."});
        add(cases, new String[]{"...", "**.", "**."});
        add(cases, new String[]{"...", "...", "..."});

        Random r = new Random(92027L);
        while (cases.size() < 40) {
            int n = 3+r.nextInt(18);
            make(cases,r,n,10+r.nextInt(70),0);
        }
        while (cases.size() < 70) {
            int n = 20+r.nextInt(101);
            make(cases,r,n,r.nextInt(75),cases.size()%3);
        }
        while (cases.size() < 90) {
            int n = 200+r.nextInt(401);
            make(cases,r,n,5+r.nextInt(70),cases.size()%4);
        }

        // Maximum-size paths, isolated endpoints, barriers and random traps.
        make(cases,r,1000,0,0);
        make(cases,r,1000,100,0);
        make(cases,r,1000,0,1);
        make(cases,r,1000,0,2);
        make(cases,r,1000,0,3);
        make(cases,r,1000,0,4);
        make(cases,r,1000,10,0);
        make(cases,r,1000,30,0);
        make(cases,r,1000,75,0);
        make(cases,r,1000,50,5);
        return cases;
    }

    static void make(List<String> cases, Random r, int n, int blockedPercent, int type) {
        char[][] g = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                g[i][j] = r.nextInt(100)<blockedPercent ? '*' : '.';
            }
        }
        if (type == 1) g[0][0] = '*';
        else if (type == 2) g[n-1][n-1] = '*';
        else if (type == 3) {
            Arrays.fill(g[n/2], '*');
        } else if (type == 4) {
            for (int i = 0; i < n; i++) Arrays.fill(g[i], '*');
            Arrays.fill(g[0], '.');
            for (int i = 0; i < n; i++) g[i][n-1] = '.';
        } else if (type == 5) {
            // A guaranteed monotone corridor through an otherwise random grid.
            int i = 0, j = 0;
            g[i][j] = '.';
            while (i < n-1 || j < n-1) {
                if (i == n-1 || (j < n-1 && r.nextBoolean())) j++;
                else i++;
                g[i][j] = '.';
            }
        }
        String[] rows = new String[n];
        for (int i = 0; i < n; i++) rows[i] = new String(g[i]);
        add(cases, rows);
    }

    static void add(List<String> cases, String[] rows) {
        StringBuilder s = new StringBuilder().append(rows.length).append('\n');
        for (String row : rows) s.append(row).append('\n');
        cases.add(s.toString());
    }
}
