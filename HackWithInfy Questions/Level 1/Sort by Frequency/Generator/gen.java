import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final int MAX_N = 100_000;
    private static final int MAX_VAL = 1_000_000_000;

    public static void main(String[] args) throws IOException {
        File baseDir = resolveTestcasesDir();
        File inputDir = new File(baseDir, "Input");
        File outputDir = new File(baseDir, "Output");
        if (!inputDir.exists() && !inputDir.mkdirs()) {
            throw new IOException("Failed to create input directory: " + inputDir);
        }
        if (!outputDir.exists() && !outputDir.mkdirs()) {
            throw new IOException("Failed to create output directory: " + outputDir);
        }

        Random rng = new Random(20260412L);

        for (int tc = 0; tc < 100; tc++) {
            int[] a = buildTestCase(tc, rng);
            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            writeArray(inFile, a, true);
            int[] ans = solve(a);
            writeArray(outFile, ans, false);
        }
        System.out.println("Generated 100 test cases for Sort by Frequency.");
    }

    private static File resolveTestcasesDir() {
        if (new File("Generator").isDirectory()) {
            return new File("Testcases");
        }
        if (new File("gen.java").isFile() || new File("../Testcases").exists()) {
            return new File("../Testcases");
        }
        return new File("Testcases");
    }

    private static void writeArray(File file, int[] a, boolean includeLength) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(file), 1 << 16))) {
            if (includeLength) {
                pw.println(a.length);
            }
            StringBuilder sb = new StringBuilder(1 << 14);
            for (int i = 0; i < a.length; i++) {
                if (i > 0) sb.append(' ');
                sb.append(a[i]);
                if (sb.length() >= (1 << 13)) {
                    pw.print(sb.toString());
                    sb.setLength(0);
                }
            }
            if (sb.length() > 0) {
                pw.print(sb.toString());
            }
            pw.println();
        }
    }

    private static int[] solve(int[] a) {
        int n = a.length;
        Arrays.sort(a);

        long[] keys = new long[n];
        int unique = 0;
        int i = 0;
        while (i < n) {
            int val = a[i];
            int j = i + 1;
            while (j < n && a[j] == val) {
                j++;
            }
            int freq = j - i;
            keys[unique++] = ((long) (n - freq) << 32) | (val & 0xFFFFFFFFL);
            i = j;
        }
        Arrays.sort(keys, 0, unique);

        int[] res = new int[n];
        int pos = 0;
        for (int k = 0; k < unique; k++) {
            long key = keys[k];
            int freq = n - (int) (key >>> 32);
            int val = (int) key;
            for (int c = 0; c < freq; c++) {
                res[pos++] = val;
            }
        }
        return res;
    }

    private static int[] buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return new int[]{4, 4, 1, 2, 2, 3, 3, 3};
        if (tc == 1) return new int[]{5};
        if (tc == 2) return new int[]{2, 1, 2, 1, 3, 3};

        // 03..19: Edge and base cases
        if (tc == 3) return new int[]{1};
        if (tc == 4) return new int[]{MAX_VAL};
        if (tc == 5) return new int[]{MAX_VAL, 1};
        if (tc == 6) return new int[]{5, 5};
        if (tc == 7) {
            int[] a = new int[50];
            Arrays.fill(a, MAX_VAL);
            return a;
        }
        if (tc == 8) {
            int[] a = new int[50];
            for (int i = 0; i < 50; i++) a[i] = i + 1;
            return a;
        }
        if (tc == 9) {
            int[] a = new int[50];
            for (int i = 0; i < 50; i++) a[i] = 50 - i;
            return a;
        }
        if (tc == 10) {
            // Multiple groups with identical frequency in reverse value order
            int[] a = new int[30];
            int idx = 0;
            for (int v = 10; v >= 1; v--) {
                for (int c = 0; c < 3; c++) a[idx++] = v * 1000;
            }
            return a;
        }
        if (tc == 11) {
            return new int[]{10, 10, 20, 20, 20, 5, 5, 5, 1, 1, 1, 1, 99, 99};
        }
        if (tc == 12) {
            return new int[]{MAX_VAL, MAX_VAL - 1, MAX_VAL, 1, 2, 1, MAX_VAL - 1};
        }
        if (tc >= 13 && tc <= 19) {
            int n = 5 + (tc - 12) * 7;
            int[] a = new int[n];
            int mod = (tc % 3 == 0) ? 3 : ((tc % 3 == 1) ? 7 : n);
            for (int i = 0; i < n; i++) {
                a[i] = 1 + rng.nextInt(mod);
            }
            return a;
        }

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int n = 20 + rng.nextInt(30_000);
            int[] a = new int[n];
            int mode = tc % 5;
            if (mode == 0) {
                int alphabet = 2 + rng.nextInt(15);
                for (int i = 0; i < n; i++) a[i] = 1 + rng.nextInt(alphabet);
            } else if (mode == 1) {
                for (int i = 0; i < n; i++) a[i] = 1 + rng.nextInt(MAX_VAL);
            } else if (mode == 2) {
                int k = Math.max(2, (int) Math.sqrt(n));
                for (int i = 0; i < n; i++) {
                    int bucket = 1 + rng.nextInt(k);
                    a[i] = bucket * 131 + (rng.nextInt(Math.max(1, bucket)));
                }
            } else if (mode == 3) {
                // Heavy skew: one dominant value + many distinct
                for (int i = 0; i < n; i++) {
                    a[i] = (i % 3 == 0) ? 777_777_777 : (1 + rng.nextInt(MAX_VAL));
                }
            } else {
                int distinct = Math.max(1, n / 5);
                int[] pool = new int[distinct];
                for (int i = 0; i < distinct; i++) pool[i] = 1 + rng.nextInt(MAX_VAL);
                for (int i = 0; i < n; i++) a[i] = pool[rng.nextInt(distinct)];
            }
            return a;
        }

        // 70..99: Pathological and max-constraint stress cases
        int n = (tc >= 80) ? MAX_N : (50_000 + rng.nextInt(50_001));
        int[] a = new int[n];
        int type = tc % 6;
        if (type == 0) {
            // All distinct descending near 10^9
            for (int i = 0; i < n; i++) a[i] = MAX_VAL - i;
        } else if (type == 1) {
            // All identical at MAX_VAL
            Arrays.fill(a, MAX_VAL);
        } else if (type == 2) {
            // Triangular frequencies: value v appears v times
            int pos = 0;
            int v = 1;
            while (pos < n) {
                int cnt = Math.min(v, n - pos);
                int code = MAX_VAL - v * 17;
                for (int c = 0; c < cnt; c++) a[pos++] = code;
                v++;
            }
            shuffle(a, rng);
        } else if (type == 3) {
            // Exact equal-size frequency buckets across many distinct values
            int groupSize = 100;
            int numGroups = n / groupSize;
            int pos = 0;
            for (int g = 0; g < numGroups; g++) {
                int code = 1 + rng.nextInt(MAX_VAL);
                for (int c = 0; c < groupSize; c++) a[pos++] = code;
            }
            while (pos < n) a[pos++] = 1;
            shuffle(a, rng);
        } else if (type == 4) {
            // Organ-pipe / adversarial pattern with duplicates
            for (int i = 0; i < n; i++) {
                int dist = (i < n / 2) ? i : (n - 1 - i);
                a[i] = 1 + (dist % 1000);
            }
        } else {
            // Zipf-like distribution across large pool
            int poolSize = 2000;
            int[] pool = new int[poolSize];
            for (int i = 0; i < poolSize; i++) pool[i] = 1 + rng.nextInt(MAX_VAL);
            for (int i = 0; i < n; i++) {
                int idx = (int) (Math.pow(rng.nextDouble(), 2.5) * poolSize);
                if (idx >= poolSize) idx = poolSize - 1;
                a[i] = pool[idx];
            }
        }
        return a;
    }

    private static void shuffle(int[] a, Random rng) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
    }
}
