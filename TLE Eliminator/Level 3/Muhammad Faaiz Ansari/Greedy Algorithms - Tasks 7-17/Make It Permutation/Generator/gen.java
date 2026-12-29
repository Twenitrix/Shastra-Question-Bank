import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Random;

public class gen {
    private static final int MAX_VAL = 1_000_000_000;
    private static final int MAX_SUM_N = 100_000;

    private static final class TestCase {
        final long c;
        final long d;
        final int[] a;

        TestCase(long c, long d, int[] a) {
            this.c = c;
            this.d = d;
            this.a = a;
        }
    }

    private static long solveCase(TestCase tc) {
        int n = tc.a.length;
        int[] copy = Arrays.copyOf(tc.a, n);
        Arrays.sort(copy);

        int[] b = new int[n];
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || copy[i] != copy[i - 1]) {
                b[m++] = copy[i];
            }
        }

        long dupCost = (long) (n - m) * tc.c;
        long ans = (long) n * tc.c + tc.d;

        for (int i = 0; i < m; i++) {
            long cost = dupCost + (long) (m - 1 - i) * tc.c + (long) (b[i] - (i + 1)) * tc.d;
            if (cost < ans) {
                ans = cost;
            }
        }
        return ans;
    }

    private static String solve(TestCase[] cases) {
        StringBuilder sb = new StringBuilder(cases.length * 16);
        for (TestCase tc : cases) {
            sb.append(solveCase(tc)).append('\n');
        }
        return sb.toString();
    }

    private static String formatInput(TestCase[] cases) {
        StringBuilder sb = new StringBuilder();
        sb.append(cases.length).append('\n');
        for (TestCase tc : cases) {
            sb.append(tc.a.length).append(' ').append(tc.c).append(' ').append(tc.d).append('\n');
            for (int i = 0; i < tc.a.length; i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(tc.a[i]);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private static void shuffleArray(int[] arr, Random rng) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

    private static TestCase[] buildTest(int idx, Random rng) {
        if (idx == 0) {
            return new TestCase[] {
                new TestCase(3, 3, new int[] {1, 2, 3}),
                new TestCase(1, 5, new int[] {1, 2, 3, 5, 6}),
                new TestCase(2, 10, new int[] {1, 2, 3, 5, 6}),
                new TestCase(10, 2, new int[] {1, 2, 3, 5, 6}),
                new TestCase(1, 1, new int[] {2, 2}),
                new TestCase(5, 2, new int[] {5, 3, 2, 1}),
                new TestCase(1, 10, new int[] {3, 3, 3}),
                new TestCase(10, 1, new int[] {MAX_VAL})
            };
        }
        if (idx == 1) {
            return new TestCase[] {
                new TestCase(1, 1, new int[] {1}),
                new TestCase(1, 1, new int[] {2}),
                new TestCase(1, 1, new int[] {MAX_VAL}),
                new TestCase(MAX_VAL, MAX_VAL, new int[] {1}),
                new TestCase(MAX_VAL, MAX_VAL, new int[] {2}),
                new TestCase(MAX_VAL, MAX_VAL, new int[] {MAX_VAL}),
                new TestCase(1, MAX_VAL, new int[] {MAX_VAL}),
                new TestCase(MAX_VAL, 1, new int[] {MAX_VAL})
            };
        }
        if (idx == 2) {
            return new TestCase[] {
                new TestCase(1, MAX_VAL, new int[] {1, 1, 1, 1, 1}),
                new TestCase(MAX_VAL, 1, new int[] {1, 1, 1, 1, 1}),
                new TestCase(MAX_VAL, MAX_VAL, new int[] {5, 5, 5, 5, 5}),
                new TestCase(1, MAX_VAL, new int[] {5, 5, 5, 5, 5}),
                new TestCase(MAX_VAL, 1, new int[] {5, 5, 5, 5, 5}),
                new TestCase(MAX_VAL, MAX_VAL, new int[] {MAX_VAL, MAX_VAL})
            };
        }
        if (idx == 3) {
            return new TestCase[] {
                new TestCase(MAX_VAL, MAX_VAL, new int[] {1, 2, 3, 4, 5}),
                new TestCase(MAX_VAL, MAX_VAL, new int[] {5, 4, 3, 2, 1}),
                new TestCase(1, 1, new int[] {2, 3, 4, 5, 6}),
                new TestCase(100, 1, new int[] {2, 3, 4, 5, 6}),
                new TestCase(1, 100, new int[] {2, 3, 4, 5, 6}),
                new TestCase(100, 100, new int[] {1, 1, 2, 2, 3, 3})
            };
        }
        if (idx == 4) {
            return new TestCase[] {
                new TestCase(1, MAX_VAL, new int[] {1, 3, 5, 7, 9}),
                new TestCase(MAX_VAL, 1, new int[] {1, 3, 5, 7, 9}),
                new TestCase(500_000_000, 500_000_000, new int[] {1, MAX_VAL}),
                new TestCase(500_000_000, 1, new int[] {1, MAX_VAL}),
                new TestCase(1, 500_000_000, new int[] {1, MAX_VAL})
            };
        }
        if (idx >= 5 && idx <= 19) {
            int t = 15 + rng.nextInt(15);
            TestCase[] cases = new TestCase[t];
            for (int i = 0; i < t; i++) {
                int n = 1 + rng.nextInt(12);
                long c = (i % 4 == 0) ? MAX_VAL : (i % 4 == 1 ? 1L : 1L + rng.nextInt(MAX_VAL));
                long d = (i % 4 == 2) ? MAX_VAL : (i % 4 == 3 ? 1L : 1L + rng.nextInt(MAX_VAL));
                int[] a = new int[n];
                int valMax = (idx % 3 == 0) ? 10 : (idx % 3 == 1 ? 50 : MAX_VAL);
                for (int j = 0; j < n; j++) {
                    a[j] = 1 + rng.nextInt(valMax);
                }
                cases[i] = new TestCase(c, d, a);
            }
            return cases;
        }
        if (idx >= 20 && idx <= 69) {
            int t;
            int maxN;
            if (idx < 35) {
                t = 50 + rng.nextInt(50);
                maxN = 100;
            } else if (idx < 55) {
                t = 10 + rng.nextInt(15);
                maxN = 2000;
            } else {
                t = 3 + rng.nextInt(5);
                maxN = 10000;
            }
            TestCase[] cases = new TestCase[t];
            int remaining = MAX_SUM_N;
            for (int i = 0; i < t; i++) {
                int left = t - i;
                int cap = Math.min(maxN, remaining - (left - 1));
                int n = 1 + rng.nextInt(Math.max(1, cap));
                remaining -= n;
                long c = 1L + rng.nextInt(MAX_VAL);
                long d = 1L + rng.nextInt(MAX_VAL);
                int[] a = new int[n];
                int mode = (idx + i) % 5;
                if (mode == 0) {
                    for (int j = 0; j < n; j++) {
                        a[j] = j + 1;
                    }
                    shuffleArray(a, rng);
                } else if (mode == 1) {
                    int maxV = Math.max(1, n / 2);
                    for (int j = 0; j < n; j++) {
                        a[j] = 1 + rng.nextInt(maxV);
                    }
                } else if (mode == 2) {
                    for (int j = 0; j < n; j++) {
                        a[j] = 1 + rng.nextInt(Math.min(MAX_VAL, n * 3));
                    }
                } else if (mode == 3) {
                    int val = 1 + rng.nextInt(MAX_VAL);
                    Arrays.fill(a, val);
                } else {
                    for (int j = 0; j < n; j++) {
                        a[j] = 1 + rng.nextInt(MAX_VAL);
                    }
                }
                cases[i] = new TestCase(c, d, a);
            }
            return cases;
        }
        // 70..99: Worst-case & max constraints
        if (idx == 70) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = i + 1;
            }
            return new TestCase[] {new TestCase(MAX_VAL, MAX_VAL, a)};
        }
        if (idx == 71) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = MAX_VAL - i;
            }
            return new TestCase[] {new TestCase(MAX_VAL, MAX_VAL, a)};
        }
        if (idx == 72) {
            int[] a = new int[MAX_SUM_N];
            Arrays.fill(a, MAX_VAL);
            return new TestCase[] {new TestCase(MAX_VAL, MAX_VAL, a)};
        }
        if (idx == 73) {
            int[] a = new int[MAX_SUM_N];
            Arrays.fill(a, 1);
            return new TestCase[] {new TestCase(MAX_VAL, 1, a)};
        }
        if (idx == 74) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = 1 + (i * 9973) % MAX_VAL;
            }
            return new TestCase[] {new TestCase(1, MAX_VAL, a)};
        }
        if (idx == 75) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = 1 + (i * 9973) % MAX_VAL;
            }
            return new TestCase[] {new TestCase(MAX_VAL, 1, a)};
        }
        if (idx == 76) {
            int t = 10_000;
            TestCase[] cases = new TestCase[t];
            for (int i = 0; i < t; i++) {
                int[] a = new int[10];
                for (int j = 0; j < 10; j++) {
                    a[j] = 1 + rng.nextInt(i % 2 == 0 ? 15 : MAX_VAL);
                }
                long c = (i % 3 == 0) ? MAX_VAL : 1L + rng.nextInt(MAX_VAL);
                long d = (i % 3 == 1) ? MAX_VAL : 1L + rng.nextInt(MAX_VAL);
                cases[i] = new TestCase(c, d, a);
            }
            return cases;
        }
        if (idx == 77) {
            int t = 10_000;
            TestCase[] cases = new TestCase[t];
            for (int i = 0; i < t; i++) {
                int[] a = {i % 5 == 0 ? MAX_VAL : 1 + rng.nextInt(MAX_VAL)};
                long c = (i & 1) == 0 ? MAX_VAL : 1L;
                long d = (i & 1) == 1 ? MAX_VAL : 1L;
                cases[i] = new TestCase(c, d, a);
            }
            return cases;
        }
        if (idx == 78) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = i < MAX_SUM_N - 1 ? i + 1 : MAX_VAL;
            }
            shuffleArray(a, rng);
            return new TestCase[] {new TestCase(MAX_VAL, 1, a)};
        }
        if (idx == 79) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = i < MAX_SUM_N - 1 ? i + 2 : MAX_VAL;
            }
            return new TestCase[] {new TestCase(1, MAX_VAL, a)};
        }
        // Anti-quicksort / large random / sparse gaps
        int[] a = new int[MAX_SUM_N];
        long c;
        long d;
        if (idx % 4 == 0) {
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = i % 2 == 0 ? i + 1 : MAX_VAL - i;
            }
            c = MAX_VAL;
            d = MAX_VAL;
        } else if (idx % 4 == 1) {
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = 1 + rng.nextInt(MAX_VAL);
            }
            c = 1L + rng.nextInt(1000);
            d = 1L + rng.nextInt(MAX_VAL);
        } else if (idx % 4 == 2) {
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = 1 + rng.nextInt(2 * MAX_SUM_N);
            }
            c = 1L + rng.nextInt(MAX_VAL);
            d = 1L + rng.nextInt(1000);
        } else {
            int step = 1 + rng.nextInt(100);
            for (int i = 0; i < MAX_SUM_N; i++) {
                a[i] = 1 + (i / 2) * step;
            }
            shuffleArray(a, rng);
            c = 1L + rng.nextInt(MAX_VAL);
            d = 1L + rng.nextInt(MAX_VAL);
        }
        return new TestCase[] {new TestCase(c, d, a)};
    }

    public static void main(String[] args) throws IOException {
        String baseDir = args.length > 0 ? args[0] : "../Testcases";
        File inDir = new File(baseDir, "Input");
        File outDir = new File(baseDir, "Output");
        if (!inDir.exists() && !inDir.mkdirs()) {
            throw new IOException("Cannot create " + inDir.getAbsolutePath());
        }
        if (!outDir.exists() && !outDir.mkdirs()) {
            throw new IOException("Cannot create " + outDir.getAbsolutePath());
        }

        Random rng = new Random(18100003L);
        for (int idx = 0; idx < 100; idx++) {
            TestCase[] cases = buildTest(idx, rng);
            String input = formatInput(cases);
            String output = solve(cases);
            String name = String.format("%02d.txt", idx);

            try (BufferedWriter iw = new BufferedWriter(new FileWriter(new File(inDir, "input" + name)))) {
                iw.write(input);
            }
            try (BufferedWriter ow = new BufferedWriter(new FileWriter(new File(outDir, "output" + name)))) {
                ow.write(output);
            }
        }
        System.out.println("Generated 100 testcases for Make It Permutation in " + baseDir);
    }
}
