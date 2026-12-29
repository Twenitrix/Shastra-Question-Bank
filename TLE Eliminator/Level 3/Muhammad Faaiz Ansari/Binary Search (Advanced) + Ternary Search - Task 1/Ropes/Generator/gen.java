import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Random;

public class gen {
    private static final long SEED = 283932L;

    private static String solve(int k, int[] a) {
        int maxA = 0;
        for (int len : a) {
            if (len > maxA) {
                maxA = len;
            }
        }
        double lo = 0.0;
        double hi = maxA;
        for (int iter = 0; iter < 100; iter++) {
            double mid = lo + (hi - lo) * 0.5;
            long cnt = 0L;
            for (int len : a) {
                cnt += (long) (len / mid);
                if (cnt >= k) {
                    break;
                }
            }
            if (cnt >= k) {
                lo = mid;
            } else {
                hi = mid;
            }
        }
        return String.format(Locale.US, "%.10f\n", lo);
    }

    private static final class CaseData {
        final int k;
        final int[] a;

        CaseData(int k, int[] a) {
            this.k = k;
            this.a = a;
        }
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inputDir = baseDir.resolve("Input");
        Path outputDir = baseDir.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        for (int tc = 0; tc < 100; tc++) {
            CaseData cd;

            if (tc == 0) {
                cd = new CaseData(11, new int[] {802, 743, 457, 539});
            } else if (tc == 1) {
                cd = new CaseData(1, new int[] {1});
            } else if (tc == 2) {
                cd = new CaseData(10_000_000, new int[] {1});
            } else if (tc == 3) {
                cd = new CaseData(1, new int[] {10_000_000});
            } else if (tc == 4) {
                cd = new CaseData(10_000_000, new int[] {10_000_000});
            } else if (tc == 5) {
                cd = new CaseData(3, new int[] {1, 1});
            } else if (tc == 6) {
                cd = new CaseData(2, new int[] {1, 10_000_000});
            } else if (tc == 7) {
                cd = new CaseData(3, new int[] {1, 10_000_000});
            } else if (tc == 8) {
                cd = new CaseData(3, new int[] {10, 10, 10});
            } else if (tc == 9) {
                cd = new CaseData(4, new int[] {10, 10, 10});
            } else if (tc == 10) {
                cd = new CaseData(11, new int[] {8, 2, 5, 3});
            } else if (tc == 11) {
                cd = new CaseData(1, new int[] {1, 2, 3, 4, 5});
            } else if (tc == 12) {
                cd = new CaseData(5, new int[] {1, 2, 3, 4, 5});
            } else if (tc == 13) {
                cd = new CaseData(10_000_000, new int[] {1, 2});
            } else if (tc == 14) {
                cd = new CaseData(10, new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
            } else if (tc == 15) {
                cd = new CaseData(7, new int[] {100, 1, 1, 1, 1});
            } else if (tc == 16) {
                cd = new CaseData(6, new int[] {10, 10, 11});
            } else if (tc == 17) {
                cd = new CaseData(100, new int[] {1, 1000});
            } else if (tc == 18) {
                cd = new CaseData(1000, new int[] {3, 7, 11, 13});
            } else if (tc == 19) {
                cd = new CaseData(9_999_999, new int[] {1, 1});
            } else if (tc < 70) {
                int mode = (tc - 20) % 5;
                int n = 10 + rng.nextInt(1991);
                int[] a = new int[n];
                int k;
                if (mode == 0) {
                    k = 1 + rng.nextInt(100_000);
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + rng.nextInt(10_000);
                    }
                } else if (mode == 1) {
                    k = 1 + rng.nextInt(10_000_000);
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + rng.nextInt(10_000_000);
                    }
                } else if (mode == 2) {
                    // Bimodal: tiny and huge ropes
                    k = 1 + rng.nextInt(500_000);
                    for (int i = 0; i < n; i++) {
                        a[i] = rng.nextBoolean() ? (1 + rng.nextInt(10)) : (9_990_000 + rng.nextInt(10_001));
                    }
                } else if (mode == 3) {
                    // Equal ropes
                    int v = 1 + rng.nextInt(10_000_000);
                    k = 1 + rng.nextInt(10_000_000);
                    for (int i = 0; i < n; i++) {
                        a[i] = v;
                    }
                } else {
                    // Skewed: one huge rope, rest tiny
                    k = 1 + rng.nextInt(10_000);
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + rng.nextInt(5);
                    }
                    a[rng.nextInt(n)] = 10_000_000;
                }
                cd = new CaseData(k, a);
            } else {
                int idx = tc - 70;
                int n = 10_000;
                int[] a = new int[n];
                int k;
                if (idx == 0) {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = 10_000_000;
                    }
                } else if (idx == 1) {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = 1;
                    }
                } else if (idx == 2) {
                    k = 1;
                    for (int i = 0; i < n; i++) {
                        a[i] = 10_000_000;
                    }
                } else if (idx == 3) {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = (i == n - 1) ? 10_000_000 : 1;
                    }
                } else if (idx == 4) {
                    k = 9_999_999;
                    for (int i = 0; i < n; i++) {
                        a[i] = 10_000_000 - i;
                    }
                } else if (idx == 5) {
                    k = 10_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = 10_000_000;
                    }
                } else if (idx == 6) {
                    k = 10_001;
                    for (int i = 0; i < n; i++) {
                        a[i] = 10_000_000;
                    }
                } else if (idx == 7) {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = (i < 5000) ? 1 : 10_000_000;
                    }
                } else if (idx == 8) {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = i + 1;
                    }
                } else if (idx == 9) {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = 9_999_991;
                    }
                } else if (idx == 10) {
                    k = 7_777_777;
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + (i * 997) % 10_000_000;
                    }
                } else if (idx == 11) {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = (i % 100 == 0) ? 10_000_000 : 1;
                    }
                } else if (idx == 12) {
                    k = 20_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = 9_999_999;
                    }
                } else if (idx == 13) {
                    k = 30_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = 10_000_000 - (i % 3);
                    }
                } else if (idx < 20) {
                    k = 1 + rng.nextInt(10_000_000);
                    for (int i = 0; i < n; i++) {
                        a[i] = 9_900_000 + rng.nextInt(100_001);
                    }
                } else if (idx < 25) {
                    k = 9_000_000 + rng.nextInt(1_000_001);
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + rng.nextInt(10_000_000);
                    }
                } else {
                    k = 10_000_000;
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + rng.nextInt(10);
                    }
                }
                cd = new CaseData(k, a);
            }

            String name = String.format(Locale.US, "%02d.txt", tc);
            String ans = solve(cd.k, cd.a);

            try (BufferedWriter iw = Files.newBufferedWriter(inputDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                iw.write(cd.a.length + " " + cd.k + "\n");
                for (int len : cd.a) {
                    iw.write(len + "\n");
                }
            }
            try (BufferedWriter ow = Files.newBufferedWriter(outputDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                ow.write(ans);
            }
        }
    }
}
