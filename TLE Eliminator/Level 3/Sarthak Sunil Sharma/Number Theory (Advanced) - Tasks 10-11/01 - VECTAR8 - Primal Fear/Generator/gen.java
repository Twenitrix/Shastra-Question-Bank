import java.io.*;
import java.util.*;

public class gen {
    static final String BASE = "Testcases";
    static final int LIMIT = 999999;

    public static void main(String[] args) throws Exception {
        // Run from the problem folder, or directly from its Generator folder.
        File base = new File(BASE);
        if (new File("gen.java").isFile() && new File("../" + BASE).isDirectory()) {
            base = new File("../" + BASE);
        }

        File inputDir = new File(base, "Input");
        File outputDir = new File(base, "Output");
        inputDir.mkdirs();
        outputDir.mkdirs();

        List<int[]> cases = new ArrayList<>();

        // 00-09: examples, smallest/largest values and hand-picked boundaries.
        cases.add(new int[]{2, 3, 4});
        cases.add(new int[]{1});
        cases.add(new int[]{999999});
        cases.add(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        cases.add(new int[]{11, 12, 13, 14, 16, 17, 18, 19, 20, 23, 24});
        cases.add(new int[]{101, 103, 107, 109, 1009, 1013, 1033, 10007, 100003});
        cases.add(new int[]{29, 31, 37, 41, 43, 59, 61, 67, 71, 73, 79, 83, 89, 97});
        cases.add(new int[]{999, 1000, 1001, 9999, 10000, 10001, 99999, 100000, 100001});
        cases.add(new int[]{998442, 998443, 998444, 999997, 999998, 999999});
        cases.add(new int[]{7, 7, 1, 999999, 3, 1, 13, 13, 999999});

        Random random = new Random(12027L);

        // 10-19: queries just before, at and just after valid primes.
        int[] special = Solution.SPECIAL_PRIMES;
        while (cases.size() < 20) {
            int[] a = new int[90];
            for (int i = 0; i < a.length; i += 3) {
                int p = special[random.nextInt(special.length)];
                a[i] = Math.max(1, p - 1);
                a[i + 1] = p;
                a[i + 2] = Math.min(LIMIT, p + 1);
            }
            cases.add(a);
        }

        // 20-39: small queries for easy manual or brute-force checking.
        while (cases.size() < 40) {
            int t = 1 + random.nextInt(40);
            cases.add(randomQueries(random, t, 500));
        }

        // 40-59: medium cases across the full range.
        while (cases.size() < 60) {
            int t = 50 + random.nextInt(451);
            cases.add(randomQueries(random, t, LIMIT));
        }

        // 60-79: clusters around powers of ten, and zero-containing values.
        int[] centers = {10, 100, 1000, 10000, 100000, 999999};
        while (cases.size() < 80) {
            int[] a = new int[100 + random.nextInt(401)];
            for (int i = 0; i < a.length; i++) {
                int center = centers[random.nextInt(centers.length)];
                a[i] = Math.max(1, Math.min(LIMIT, center + random.nextInt(101) - 50));
            }
            cases.add(a);
        }

        // 80-95: larger cases, sorted/reversed, repetitive and mixed queries.
        while (cases.size() < 96) {
            int t = 1000 + random.nextInt(4001);
            int[] a = randomQueries(random, t, LIMIT);
            switch (cases.size() % 4) {
                case 0:
                    Arrays.sort(a);
                    break;
                case 1:
                    Arrays.sort(a);
                    for (int l = 0, r = t - 1; l < r; l++, r--) {
                        int temp = a[l]; a[l] = a[r]; a[r] = temp;
                    }
                    break;
                case 2:
                    for (int i = 0; i < t; i++) {
                        a[i] = (i % 2 == 0) ? 1 : LIMIT;
                    }
                    break;
                default:
                    break;
            }
            cases.add(a);
        }

        // 96-99: maximum legal query counts, with distinct stress patterns.
        cases.add(randomQueries(random, 100000, LIMIT));

        int[] ascending = new int[100000];
        int[] descending = new int[100000];
        int[] alternating = new int[100000];
        for (int i = 0; i < 100000; i++) {
            ascending[i] = 1 + (int)((long)i * (LIMIT - 1) / 99999);
            descending[i] = LIMIT - (int)((long)i * (LIMIT - 1) / 99999);
            alternating[i] = (i % 4 == 0) ? 1 :
                             (i % 4 == 1) ? LIMIT :
                             (i % 4 == 2) ? special[i % special.length] :
                             100000 + random.nextInt(90000);
        }
        cases.add(ascending);
        cases.add(descending);
        cases.add(alternating);

        for (int i = 0; i < 100; i++) {
            String id = String.format(Locale.ROOT, "%02d", i);
            File inFile = new File(inputDir, "input" + id + ".txt");
            File outFile = new File(outputDir, "output" + id + ".txt");
            int[] a = cases.get(i);

            try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(inFile)))) {
                out.println(a.length);
                for (int n : a) out.println(n);
                if (out.checkError()) throw new IOException("Failed writing " + inFile);
            }

            try (PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter(outFile)))) {
                for (int n : a) out.println(Solution.countUpTo(n));
                if (out.checkError()) throw new IOException("Failed writing " + outFile);
            }
        }

        System.out.println("Generated 100 test cases successfully.");
    }

    static int[] randomQueries(Random random, int t, int max) {
        int[] a = new int[t];
        for (int i = 0; i < t; i++) {
            a[i] = 1 + random.nextInt(max);
        }
        return a;
    }
}
