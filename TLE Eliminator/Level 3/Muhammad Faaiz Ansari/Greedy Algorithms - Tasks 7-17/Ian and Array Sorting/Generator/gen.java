import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class gen {
    private static final int MAX_VAL = 1_000_000_000;
    private static final int MAX_SUM_N = 300_000;

    private static String solve(int[][] cases) {
        StringBuilder sb = new StringBuilder(cases.length * 4);
        for (int[] a : cases) {
            int n = a.length;
            if ((n & 1) == 1) {
                sb.append("YES\n");
            } else {
                long altSum = 0L;
                for (int i = 0; i < n; i += 2) {
                    altSum += (long) a[i + 1] - a[i];
                }
                sb.append(altSum >= 0L ? "YES\n" : "NO\n");
            }
        }
        return sb.toString();
    }

    private static String formatInput(int[][] cases) {
        StringBuilder sb = new StringBuilder();
        sb.append(cases.length).append('\n');
        for (int[] a : cases) {
            sb.append(a.length).append('\n');
            for (int i = 0; i < a.length; i++) {
                if (i > 0) {
                    sb.append(' ');
                }
                sb.append(a[i]);
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private static int[] makeEvenWithTargetAltSum(int n, long targetAltSum, Random rng, int maxSpread) {
        int pairs = n / 2;
        int[] a = new int[n];
        long rem = targetAltSum;
        for (int p = 0; p < pairs; p++) {
            int remPairs = pairs - 1 - p;
            long maxRem = (long) remPairs * (MAX_VAL - 1L);
            long minDiff = Math.max(-(MAX_VAL - 1L), rem - maxRem);
            long maxDiff = Math.min(MAX_VAL - 1L, rem + maxRem);
            long diff;
            if (p == pairs - 1) {
                diff = rem;
            } else {
                long avg = rem / (remPairs + 1);
                long lo = Math.max(minDiff, avg - maxSpread);
                long hi = Math.min(maxDiff, avg + maxSpread);
                if (lo > hi) {
                    lo = minDiff;
                    hi = maxDiff;
                }
                diff = lo + (hi > lo ? nextLongBound(rng, hi - lo + 1L) : 0L);
            }
            rem -= diff;
            int lowX;
            int highX;
            if (diff >= 0) {
                lowX = 1;
                highX = (int) (MAX_VAL - diff);
            } else {
                lowX = (int) (1 - diff);
                highX = MAX_VAL;
            }
            int x = lowX + (highX > lowX ? rng.nextInt(highX - lowX + 1) : 0);
            int y = (int) (x + diff);
            a[2 * p] = x;
            a[2 * p + 1] = y;
        }
        return a;
    }

    private static long nextLongBound(Random rng, long bound) {
        long r = rng.nextLong() & Long.MAX_VALUE;
        return r % bound;
    }

    private static int[][] buildTest(int idx, Random rng) {
        if (idx == 0) {
            return new int[][] {
                {1, 3, 2},
                {2, 1},
                {1, 3, 5, 7},
                {2, 1, 4, 3},
                {5, 4, 3, 2, 1}
            };
        }
        if (idx == 1) {
            return new int[][] {
                {1, 1},
                {1, 2},
                {2, 1},
                {1, MAX_VAL},
                {MAX_VAL, 1},
                {MAX_VAL, MAX_VAL}
            };
        }
        if (idx == 2) {
            return new int[][] {
                {1, 1, 1},
                {MAX_VAL, 1, 1},
                {1, MAX_VAL, 1},
                {MAX_VAL, MAX_VAL, 1},
                {MAX_VAL, MAX_VAL, MAX_VAL}
            };
        }
        if (idx == 3) {
            return new int[][] {
                {2, 2, 2, 2},
                {2, 1, 1, 2},
                {2, 1, 1, 1},
                {2, 1, 2, 2},
                {MAX_VAL, 1, 1, MAX_VAL},
                {MAX_VAL, 1, 1, MAX_VAL - 1},
                {MAX_VAL - 1, 1, 1, MAX_VAL}
            };
        }
        if (idx == 4) {
            return new int[][] {
                {1, MAX_VAL, 1, MAX_VAL},
                {MAX_VAL, 1, MAX_VAL, 1},
                {MAX_VAL, MAX_VAL - 1, MAX_VAL, MAX_VAL - 1},
                {1, 2, 1, 1},
                {2, 1, 1, 2},
                {5, 1, 1, 5}
            };
        }
        if (idx == 5) {
            return new int[][] {
                {10, 9, 8, 7, 6, 5},
                {6, 5, 4, 3, 2, 1},
                {1, 2, 3, 4, 5, 6},
                {1, 5, 2, 4, 3, 1}
            };
        }
        if (idx == 6) {
            return new int[][] {
                {1, 2, 3, 4, 5, 6, 7},
                {7, 6, 5, 4, 3, 2, 1},
                {MAX_VAL, 1, MAX_VAL, 1, MAX_VAL, 1, MAX_VAL}
            };
        }
        if (idx == 7) {
            return new int[][] {
                makeEvenWithTargetAltSum(8, 0L, rng, 100),
                makeEvenWithTargetAltSum(8, -1L, rng, 100),
                makeEvenWithTargetAltSum(8, 1L, rng, 100)
            };
        }
        if (idx == 8) {
            return new int[][] {
                {1, 100, 100, 1},
                {1, 100, 101, 1},
                {1, 100, 99, 1},
                {MAX_VAL, 1, MAX_VAL, 1, 1, MAX_VAL}
            };
        }
        if (idx == 9) {
            return new int[][] {
                {1, 1, 2, 2, 3, 3},
                {3, 3, 2, 2, 1, 1},
                {3, 2, 2, 3, 3, 2},
                {2, 3, 3, 2, 2, 3}
            };
        }
        if (idx >= 10 && idx <= 19) {
            int t = 10 + rng.nextInt(15);
            int[][] cases = new int[t][];
            for (int c = 0; c < t; c++) {
                int n = 2 + rng.nextInt(15);
                if (idx % 2 == 0 && (n & 1) == 1) {
                    n++;
                }
                if ((n & 1) == 0 && c % 3 == 0) {
                    long target = (c % 2 == 0 ? 0L : -1L);
                    cases[c] = makeEvenWithTargetAltSum(n, target, rng, 1000);
                } else {
                    int[] a = new int[n];
                    int hi = (idx < 15) ? 20 : MAX_VAL;
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + rng.nextInt(hi);
                    }
                    cases[c] = a;
                }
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
                t = 10 + rng.nextInt(20);
                maxN = 1000;
            } else {
                t = 5 + rng.nextInt(10);
                maxN = 5000;
            }
            int[][] cases = new int[t][];
            int remaining = MAX_SUM_N;
            for (int c = 0; c < t; c++) {
                int leftCases = t - c;
                int cap = Math.min(maxN, remaining - 2 * (leftCases - 1));
                int n = 2 + rng.nextInt(Math.max(1, cap - 1));
                if (idx % 4 == 0 && (n & 1) == 1 && n < cap) {
                    n++;
                }
                remaining -= n;
                int mode = (idx + c) % 5;
                if ((n & 1) == 0 && mode == 0) {
                    cases[c] = makeEvenWithTargetAltSum(n, 0L, rng, 100_000);
                } else if ((n & 1) == 0 && mode == 1) {
                    cases[c] = makeEvenWithTargetAltSum(n, -1L, rng, 100_000);
                } else if ((n & 1) == 0 && mode == 2) {
                    cases[c] = makeEvenWithTargetAltSum(n, 1L, rng, 100_000);
                } else {
                    int[] a = new int[n];
                    int range = (mode == 3) ? 1000 : MAX_VAL;
                    for (int i = 0; i < n; i++) {
                        a[i] = 1 + rng.nextInt(range);
                    }
                    cases[c] = a;
                }
            }
            return cases;
        }
        // 70..99: Worst-case & max constraints
        if (idx == 70) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < a.length; i++) {
                a[i] = (i & 1) == 0 ? 1 : MAX_VAL;
            }
            return new int[][] {a};
        }
        if (idx == 71) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < a.length; i++) {
                a[i] = (i & 1) == 0 ? MAX_VAL : 1;
            }
            return new int[][] {a};
        }
        if (idx == 72) {
            return new int[][] {makeEvenWithTargetAltSum(MAX_SUM_N, 0L, rng, 50_000_000)};
        }
        if (idx == 73) {
            return new int[][] {makeEvenWithTargetAltSum(MAX_SUM_N, -1L, rng, 50_000_000)};
        }
        if (idx == 74) {
            return new int[][] {makeEvenWithTargetAltSum(MAX_SUM_N, 1L, rng, 50_000_000)};
        }
        if (idx == 75) {
            int[] a = new int[MAX_SUM_N - 1];
            for (int i = 0; i < a.length; i++) {
                a[i] = MAX_VAL - (i % MAX_VAL);
            }
            return new int[][] {a};
        }
        if (idx == 76) {
            int t = 10_000;
            int[][] cases = new int[t][30];
            for (int c = 0; c < t; c++) {
                if (c % 3 == 0) {
                    cases[c] = makeEvenWithTargetAltSum(30, 0L, rng, 500_000_000);
                } else if (c % 3 == 1) {
                    cases[c] = makeEvenWithTargetAltSum(30, -1L, rng, 500_000_000);
                } else {
                    for (int i = 0; i < 30; i++) {
                        cases[c][i] = 1 + rng.nextInt(MAX_VAL);
                    }
                }
            }
            return cases;
        }
        if (idx == 77) {
            int t = 10_000;
            int[][] cases = new int[t][2];
            for (int c = 0; c < t; c++) {
                if (c % 4 == 0) {
                    cases[c][0] = MAX_VAL;
                    cases[c][1] = 1;
                } else if (c % 4 == 1) {
                    cases[c][0] = 1;
                    cases[c][1] = MAX_VAL;
                } else if (c % 4 == 2) {
                    int v = 1 + rng.nextInt(MAX_VAL);
                    cases[c][0] = v;
                    cases[c][1] = v;
                } else {
                    cases[c][0] = 1 + rng.nextInt(MAX_VAL);
                    cases[c][1] = 1 + rng.nextInt(MAX_VAL);
                }
            }
            return cases;
        }
        if (idx == 78) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < a.length; i++) {
                a[i] = 1;
            }
            a[MAX_SUM_N - 2] = 2;
            return new int[][] {a};
        }
        if (idx == 79) {
            int[] a = new int[MAX_SUM_N];
            for (int i = 0; i < a.length; i++) {
                a[i] = MAX_VAL;
            }
            return new int[][] {a};
        }
        if (idx % 3 == 0) {
            long target = (idx % 2 == 0) ? 0L : -1L;
            return new int[][] {makeEvenWithTargetAltSum(MAX_SUM_N, target, rng, 100_000_000)};
        }
        if (idx % 3 == 1) {
            int n = MAX_SUM_N - 1;
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = 1 + rng.nextInt(MAX_VAL);
            }
            return new int[][] {a};
        }
        int t = 3;
        int[][] cases = new int[t][];
        int[] sizes = {100_000, 100_000, 100_000};
        for (int c = 0; c < t; c++) {
            long target = c == 0 ? 0L : (c == 1 ? -1L : 1L);
            cases[c] = makeEvenWithTargetAltSum(sizes[c], target, rng, 200_000_000);
        }
        return cases;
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

        Random rng = new Random(18150001L);
        for (int idx = 0; idx < 100; idx++) {
            int[][] cases = buildTest(idx, rng);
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
        System.out.println("Generated 100 testcases for Ian and Array Sorting in " + baseDir);
    }
}
