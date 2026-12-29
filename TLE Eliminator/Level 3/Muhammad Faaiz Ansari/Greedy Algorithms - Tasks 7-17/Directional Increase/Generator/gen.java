import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class gen {
    private static final int MAX_VAL = 1_000_000_000;
    private static final int MAX_SUM_N = 200_000;

    private static String solve(long[][] cases) {
        StringBuilder sb = new StringBuilder(cases.length * 4);
        for (long[] a : cases) {
            long pref = 0L;
            boolean seenZero = false;
            boolean ok = true;
            for (long v : a) {
                pref += v;
                if (pref < 0L) {
                    ok = false;
                }
                if (seenZero && pref != 0L) {
                    ok = false;
                }
                if (pref == 0L) {
                    seenZero = true;
                }
            }
            sb.append((ok && pref == 0L) ? "YES\n" : "NO\n");
        }
        return sb.toString();
    }

    private static String formatInput(long[][] cases) {
        StringBuilder sb = new StringBuilder();
        sb.append(cases.length).append('\n');
        for (long[] a : cases) {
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

    private static long[] makeValidArray(int n, int activeLen, long maxStep, Random rng) {
        long[] a = new long[n];
        long prev = 0L;
        for (int i = 0; i < activeLen - 1; i++) {
            long lo = Math.max(1L, prev - maxStep);
            long hi = Math.min(MAX_VAL, prev + maxStep);
            if (lo < prev - MAX_VAL) {
                lo = prev - MAX_VAL;
            }
            if (hi > prev + MAX_VAL) {
                hi = prev + MAX_VAL;
            }
            long cur = lo + (hi > lo ? (rng.nextLong() & Long.MAX_VALUE) % (hi - lo + 1L) : 0L);
            a[i] = cur - prev;
            prev = cur;
        }
        a[activeLen - 1] = -prev;
        return a;
    }

    private static long[][] buildTest(int idx, Random rng) {
        if (idx == 0) {
            return new long[][] {
                {1, -1},
                {1, -1, 0},
                {2, -1, -1, 0},
                {1, 0, -1, 0},
                {0, 0, 0},
                {1, -2, 1},
                {1, -1, 1, -1}
            };
        }
        if (idx == 1) {
            return new long[][] {
                {0},
                {1},
                {-1},
                {MAX_VAL},
                {-MAX_VAL}
            };
        }
        if (idx == 2) {
            return new long[][] {
                {0, 0},
                {1, -1},
                {-1, 1},
                {0, 1, -1},
                {1, -1, 0, 0, 0},
                {MAX_VAL, -MAX_VAL},
                {-MAX_VAL, MAX_VAL}
            };
        }
        if (idx == 3) {
            return new long[][] {
                {1, 1, -2},
                {2, 0, -2, 0, 0},
                {1, 0, 0, 0, -1},
                {1, 0, -1, 1, -1},
                {3, -1, -1, -1, 0},
                {3, -1, -1, -2, 1},
                {1, 2, -1, -2, 0, 1, -1}
            };
        }
        if (idx == 4) {
            return new long[][] {
                {MAX_VAL, MAX_VAL, MAX_VAL, -MAX_VAL, -MAX_VAL, -MAX_VAL},
                {MAX_VAL, MAX_VAL, -MAX_VAL, -MAX_VAL},
                {MAX_VAL, -MAX_VAL, 0, 0, 0, 0},
                {MAX_VAL, -MAX_VAL, 0, 1, -1, 0}
            };
        }
        if (idx >= 5 && idx <= 19) {
            int t = 15 + rng.nextInt(20);
            long[][] cases = new long[t][];
            for (int c = 0; c < t; c++) {
                int n = 1 + rng.nextInt(12);
                if (c % 2 == 0) {
                    int active = (c % 6 == 0) ? 0 : 2 + rng.nextInt(Math.max(1, n - 1));
                    if (active > n) {
                        active = n;
                    }
                    cases[c] = (active == 0) ? new long[n] : makeValidArray(n, active, 10, rng);
                } else {
                    long[] a = new long[n];
                    for (int i = 0; i < n; i++) {
                        a[i] = rng.nextInt(11) - 5;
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
                maxN = 2000;
            } else {
                t = 3 + rng.nextInt(5);
                maxN = 10000;
            }
            long[][] cases = new long[t][];
            int rem = MAX_SUM_N;
            for (int c = 0; c < t; c++) {
                int left = t - c;
                int cap = Math.min(maxN, rem - (left - 1));
                int n = 1 + rng.nextInt(Math.max(1, cap));
                rem -= n;
                int mode = (idx + c) % 6;
                if (n == 1) {
                    cases[c] = new long[] {mode == 0 ? 0 : (mode == 1 ? 1 : -1)};
                } else if (mode <= 2) {
                    int active = mode == 0 ? n : 2 + rng.nextInt(n - 1);
                    long step = (idx < 45) ? 100 : MAX_VAL / 2L;
                    cases[c] = makeValidArray(n, active, step, rng);
                } else if (mode == 3) {
                    // Valid except last element shifted by +1 or -1
                    long[] a = makeValidArray(n, n, 1000, rng);
                    a[n - 1] += (c % 2 == 0) ? 1 : -1;
                    cases[c] = a;
                } else if (mode == 4) {
                    // Dip negative in the middle
                    long[] a = makeValidArray(n, n, 1000, rng);
                    int p = 1 + rng.nextInt(n - 1);
                    if (a[p - 1] > -MAX_VAL + 1) {
                        a[p - 1] -= 1;
                    }
                    a[p] = -1000000;
                    cases[c] = a;
                } else {
                    // Valid prefix then extra nonzero block
                    int p = Math.max(2, n / 2);
                    long[] a = makeValidArray(n, p, 1000, rng);
                    if (p + 1 < n) {
                        a[p] = 1;
                        a[p + 1] = -1;
                    }
                    cases[c] = a;
                }
            }
            return cases;
        }
        // 70..99: Worst-case & max constraints
        if (idx == 70) {
            // Huge positive prefix sum overflowing 32-bit int!
            long[] a = new long[MAX_SUM_N];
            int half = MAX_SUM_N / 2;
            for (int i = 0; i < half; i++) {
                a[i] = MAX_VAL;
            }
            for (int i = half; i < MAX_SUM_N; i++) {
                a[i] = -MAX_VAL;
            }
            return new long[][] {a};
        }
        if (idx == 71) {
            // Huge sum off by -1 at the very end
            long[] a = new long[MAX_SUM_N];
            int half = MAX_SUM_N / 2;
            for (int i = 0; i < half; i++) {
                a[i] = MAX_VAL;
            }
            for (int i = half; i < MAX_SUM_N; i++) {
                a[i] = -MAX_VAL;
            }
            a[MAX_SUM_N - 1] = -MAX_VAL + 1;
            return new long[][] {a};
        }
        if (idx == 72) {
            long[] a = new long[MAX_SUM_N];
            return new long[][] {a};
        }
        if (idx == 73) {
            long[] a = new long[MAX_SUM_N];
            a[0] = 1;
            a[1] = -1;
            return new long[][] {a};
        }
        if (idx == 74) {
            long[] a = new long[MAX_SUM_N];
            a[0] = 1;
            a[1] = -1;
            a[MAX_SUM_N - 2] = 1;
            a[MAX_SUM_N - 1] = -1;
            return new long[][] {a};
        }
        if (idx == 75) {
            // Maximum t = 10,000, n = 20 each
            int t = 10_000;
            long[][] cases = new long[t][20];
            for (int c = 0; c < t; c++) {
                if (c % 3 == 0) {
                    cases[c] = makeValidArray(20, 2 + rng.nextInt(19), MAX_VAL / 4L, rng);
                } else if (c % 3 == 1) {
                    cases[c] = makeValidArray(20, 20, MAX_VAL / 4L, rng);
                    cases[c][19] += (c % 2 == 0) ? 1 : -1;
                } else {
                    cases[c] = new long[20];
                }
            }
            return cases;
        }
        if (idx == 76) {
            // Maximum t = 10,000, n = 1 each
            int t = 10_000;
            long[][] cases = new long[t][1];
            for (int c = 0; c < t; c++) {
                cases[c][0] = (c % 3 == 0) ? 0 : (c % 3 == 1 ? MAX_VAL : -MAX_VAL);
            }
            return cases;
        }
        if (idx == 77) {
            // Early zero trap at last element
            long[] a = new long[MAX_SUM_N];
            for (int i = 0; i < MAX_SUM_N - 3; i++) {
                a[i] = 1;
            }
            a[MAX_SUM_N - 3] = -(MAX_SUM_N - 3);
            a[MAX_SUM_N - 2] = 1;
            a[MAX_SUM_N - 1] = -1;
            return new long[][] {a};
        }
        // 78..99
        if (idx % 4 == 0) {
            return new long[][] {makeValidArray(MAX_SUM_N, MAX_SUM_N, MAX_VAL / 4L, rng)};
        }
        if (idx % 4 == 1) {
            long[] a = makeValidArray(MAX_SUM_N, MAX_SUM_N, MAX_VAL / 4L, rng);
            // Guarantee valid array becomes invalid via non-zero tail after zero
            long pref = 0L;
            for (int i = 0; i < MAX_SUM_N - 1; i++) {
                pref += a[i];
            }
            a[MAX_SUM_N - 1] = -pref + 1;
            return new long[][] {a};
        }
        if (idx % 4 == 2) {
            long[] a = makeValidArray(MAX_SUM_N, MAX_SUM_N / 2, MAX_VAL / 4L, rng);
            return new long[][] {a};
        }
        long[] a = new long[MAX_SUM_N];
        long pref = 0L;
        for (int i = 0; i < MAX_SUM_N - 1; i++) {
            long v = (i % 2 == 0) ? (1 + rng.nextInt(1000)) : -(1 + rng.nextInt(1000));
            if (pref + v <= 0) {
                v = -pref + 1;
            } else if (pref + v > MAX_VAL) {
                v = MAX_VAL - pref;
            }
            a[i] = v;
            pref += v;
        }
        a[MAX_SUM_N - 1] = -pref;
        return new long[][] {a};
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

        Random rng = new Random(16930001L);
        for (int idx = 0; idx < 100; idx++) {
            long[][] cases = buildTest(idx, rng);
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
        System.out.println("Generated 100 testcases for Directional Increase in " + baseDir);
    }
}
