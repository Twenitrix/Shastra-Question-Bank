import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class gen {
    private static final int MAX_N = 1_000_000;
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

        Random rng = new Random(20260411L);

        for (int tc = 0; tc < 100; tc++) {
            int[] a = buildTestCase(tc, rng);
            String idx = String.format("%02d", tc);
            File inFile = new File(inputDir, "input" + idx + ".txt");
            File outFile = new File(outputDir, "output" + idx + ".txt");

            writeInput(inFile, a);
            int ans = solve(a);
            writeOutput(outFile, ans);
        }
        System.out.println("Generated 100 test cases for First Missing Positive.");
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

    private static void writeInput(File file, int[] a) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(file), 1 << 16))) {
            pw.println(a.length);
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

    private static void writeOutput(File file, int ans) throws IOException {
        try (PrintWriter pw = new PrintWriter(new BufferedOutputStream(new FileOutputStream(file)))) {
            pw.println(ans);
        }
    }

    private static int solve(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            while (a[i] >= 1 && a[i] <= n && a[a[i] - 1] != a[i]) {
                int target = a[i] - 1;
                int tmp = a[target];
                a[target] = a[i];
                a[i] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (a[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }

    private static int[] buildTestCase(int tc, Random rng) {
        // 00..02: Exact PDF samples
        if (tc == 0) return new int[]{3, 4, -1, 1, 7};
        if (tc == 1) return new int[]{1, 2, 3};
        if (tc == 2) return new int[]{7, 8, 9, 11};

        // 03..19: Edge and base cases
        if (tc == 3) return new int[]{1};
        if (tc == 4) return new int[]{2};
        if (tc == 5) return new int[]{0};
        if (tc == 6) return new int[]{-MAX_VAL};
        if (tc == 7) return new int[]{MAX_VAL};
        if (tc == 8) return new int[]{1, 1};
        if (tc == 9) return new int[]{2, 1};
        if (tc == 10) return new int[]{-1, 2};
        if (tc == 11) {
            int[] a = new int[50];
            for (int i = 0; i < 50; i++) a[i] = -i;
            return a;
        }
        if (tc == 12) {
            int[] a = new int[100];
            for (int i = 0; i < 100; i++) a[i] = 1;
            return a;
        }
        if (tc == 13) {
            int[] a = new int[100];
            for (int i = 0; i < 100; i++) a[i] = 2;
            return a;
        }
        if (tc == 14) {
            int[] a = new int[60];
            for (int i = 0; i < 60; i++) a[i] = i + 1;
            return a;
        }
        if (tc == 15) {
            int[] a = new int[60];
            for (int i = 0; i < 60; i++) a[i] = 60 - i;
            return a;
        }
        if (tc == 16) {
            int[] a = new int[80];
            for (int i = 0; i < 80; i++) a[i] = i + 2;
            return a;
        }
        if (tc == 17) {
            int[] a = new int[80];
            for (int i = 0; i < 80; i++) a[i] = (i == 79) ? 500 : i + 1;
            return a;
        }
        if (tc == 18) {
            return new int[]{-MAX_VAL, 0, 1, 2, MAX_VAL, 1, 3, -5, 4, 6};
        }
        if (tc == 19) {
            return new int[]{1, 1, 2, 2, 4, 4, 5, 5, 3, 3, 7, 7};
        }

        // 20..69: Mid-range random stress cases
        if (tc < 70) {
            int n = 20 + rng.nextInt(50_000);
            int mode = tc % 5;
            int[] a = new int[n];
            if (mode == 0) {
                for (int i = 0; i < n; i++) {
                    a[i] = rng.nextInt(n + 50) - 20;
                }
            } else if (mode == 1) {
                for (int i = 0; i < n; i++) a[i] = i + 1;
                int holes = 1 + rng.nextInt(Math.max(1, n / 10));
                for (int h = 0; h < holes; h++) {
                    a[rng.nextInt(n)] = rng.nextBoolean() ? -rng.nextInt(MAX_VAL) : rng.nextInt(MAX_VAL);
                }
                shuffle(a, rng);
            } else if (mode == 2) {
                int k = Math.max(1, n / 4);
                for (int i = 0; i < n; i++) {
                    a[i] = rng.nextInt(k) + 1;
                }
            } else if (mode == 3) {
                for (int i = 0; i < n; i++) {
                    int r = rng.nextInt(10);
                    if (r < 2) a[i] = -rng.nextInt(MAX_VAL) - 1;
                    else if (r < 4) a[i] = n + 1 + rng.nextInt(MAX_VAL - n);
                    else a[i] = 1 + rng.nextInt(n);
                }
            } else {
                for (int i = 0; i < n; i++) {
                    a[i] = rng.nextInt(2 * n + 1) - n / 2;
                }
            }
            return a;
        }

        // 70..99: Pathological and max-constraint stress cases
        int n = (tc >= 80) ? MAX_N : (500_000 + rng.nextInt(500_001));
        int[] a = new int[n];
        int type = tc % 6;
        if (type == 0) {
            // Reverse sorted 1..N (worst-case swap chain)
            for (int i = 0; i < n; i++) a[i] = n - i;
        } else if (type == 1) {
            // Single cyclic shift of 1..N with one late hole
            for (int i = 0; i < n; i++) a[i] = ((i + 1) % n) + 1;
            if (tc % 2 == 1) {
                int missingPos = n - 1 - rng.nextInt(Math.min(1000, n));
                a[missingPos] = MAX_VAL;
            }
        } else if (type == 2) {
            // Random permutation of 1..N with sparse holes
            for (int i = 0; i < n; i++) a[i] = i + 1;
            shuffle(a, rng);
            int holes = 1 + rng.nextInt(50);
            for (int h = 0; h < holes; h++) {
                int idx = rng.nextInt(n);
                a[idx] = (h % 2 == 0) ? -MAX_VAL : MAX_VAL;
            }
        } else if (type == 3) {
            // Extreme values only (no valid positive in 1..N) or single 1
            for (int i = 0; i < n; i++) {
                a[i] = (i % 3 == 0) ? -MAX_VAL : (i % 3 == 1 ? 0 : MAX_VAL);
            }
            if (tc % 2 == 1) a[n - 1] = 1;
        } else if (type == 4) {
            // Heavy duplicates around 1..N/2
            for (int i = 0; i < n; i++) {
                a[i] = 1 + rng.nextInt(n / 2 + 1);
            }
        } else {
            // Dense mix in [-10^9, 10^9] concentrated near 1..N
            for (int i = 0; i < n; i++) {
                if (rng.nextInt(5) == 0) {
                    a[i] = rng.nextBoolean() ? MAX_VAL : -MAX_VAL;
                } else {
                    a[i] = 1 + rng.nextInt(n);
                }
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
