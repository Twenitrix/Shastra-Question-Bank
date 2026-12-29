import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Random;

public class gen {
    private static final long SEED = 436001L;

    private static int simulate(int n, int startH, int startType, int[] t, int[] h, int[] m) {
        boolean[] used = new boolean[n];
        int curH = startH;
        int curType = startType;
        int eaten = 0;

        while (true) {
            int bestIdx = -1;
            int bestMass = -1;
            for (int i = 0; i < n; i++) {
                if (!used[i] && t[i] == curType && h[i] <= curH) {
                    if (m[i] > bestMass) {
                        bestMass = m[i];
                        bestIdx = i;
                    }
                }
            }
            if (bestIdx == -1) {
                break;
            }
            used[bestIdx] = true;
            curH += bestMass;
            curType ^= 1;
            eaten++;
        }
        return eaten;
    }

    private static int solve(int x, int[] t, int[] h, int[] m) {
        int n = t.length;
        return Math.max(simulate(n, x, 0, t, h, m), simulate(n, x, 1, t, h, m));
    }

    private static final class CaseData {
        final int x;
        final int[] t;
        final int[] h;
        final int[] m;

        CaseData(int x, int[] t, int[] h, int[] m) {
            this.x = x;
            this.t = t;
            this.h = h;
            this.m = m;
        }
    }

    private static CaseData makeChain(int n, int x, int startType, int stepMass) {
        int[] t = new int[n];
        int[] h = new int[n];
        int[] m = new int[n];
        int curH = x;
        for (int i = 0; i < n; i++) {
            t[i] = (startType + i) & 1;
            h[i] = Math.min(2000, curH);
            m[i] = stepMass;
            curH += stepMass;
        }
        return new CaseData(x, t, h, m);
    }

    private static CaseData makeTrap(int n, int x, Random rng) {
        int[] t = new int[n];
        int[] h = new int[n];
        int[] m = new int[n];
        for (int i = 0; i < n; i++) {
            t[i] = i & 1;
            if (i % 4 < 2) {
                h[i] = Math.min(2000, 1 + (i / 2));
                m[i] = 1;
            } else {
                h[i] = Math.min(2000, x + i);
                m[i] = 1990 + rng.nextInt(11);
            }
        }
        return new CaseData(x, t, h, m);
    }

    private static void shuffleCase(CaseData c, Random rng) {
        for (int i = c.t.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp;
            tmp = c.t[i]; c.t[i] = c.t[j]; c.t[j] = tmp;
            tmp = c.h[i]; c.h[i] = c.h[j]; c.h[j] = tmp;
            tmp = c.m[i]; c.m[i] = c.m[j]; c.m[j] = tmp;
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
                cd = new CaseData(1, new int[] {0}, new int[] {1}, new int[] {1});
            } else if (tc == 1) {
                cd = new CaseData(1, new int[] {1}, new int[] {1}, new int[] {5});
            } else if (tc == 2) {
                cd = new CaseData(1, new int[] {0}, new int[] {2}, new int[] {2000});
            } else if (tc == 3) {
                // CF 436A Sample 1
                cd = new CaseData(3,
                    new int[] {0, 1, 0, 1, 1},
                    new int[] {4, 1, 4, 9, 10},
                    new int[] {3, 4, 2, 1, 2});
            } else if (tc == 4) {
                // Sample 2
                cd = new CaseData(2,
                    new int[] {0, 1, 0, 0, 1},
                    new int[] {2, 3, 8, 20, 5},
                    new int[] {4, 1, 3, 10, 5});
            } else if (tc == 5) {
                // All type 0
                cd = new CaseData(10,
                    new int[] {0, 0, 0, 0, 0},
                    new int[] {1, 5, 10, 11, 12},
                    new int[] {5, 10, 20, 30, 40});
            } else if (tc == 6) {
                // All type 1
                cd = new CaseData(10,
                    new int[] {1, 1, 1, 1, 1},
                    new int[] {1, 5, 10, 11, 12},
                    new int[] {5, 10, 20, 30, 40});
            } else if (tc == 7) {
                // Unreachable all
                cd = new CaseData(1,
                    new int[] {0, 1, 0, 1},
                    new int[] {2, 3, 4, 5},
                    new int[] {100, 100, 100, 100});
            } else if (tc == 8) {
                // Exact h_i == curH boundary chain
                cd = new CaseData(5,
                    new int[] {0, 1, 0, 1, 0},
                    new int[] {5, 8, 12, 19, 25},
                    new int[] {3, 4, 7, 6, 1});
            } else if (tc == 9) {
                // Small chain reaction
                cd = makeChain(10, 1, 0, 1);
            } else if (tc == 10) {
                // Start type 1 strictly better than type 0
                cd = new CaseData(5,
                    new int[] {0, 1, 0, 1, 1},
                    new int[] {5, 5, 6, 10, 15},
                    new int[] {1, 5, 5, 1, 1});
            } else if (tc == 11) {
                // Start type 0 strictly better than type 1
                cd = new CaseData(5,
                    new int[] {0, 1, 0, 1, 0},
                    new int[] {5, 5, 6, 10, 15},
                    new int[] {5, 1, 1, 5, 1});
            } else if (tc == 12) {
                // Greedy mass choice trap
                cd = new CaseData(3,
                    new int[] {0, 0, 1, 0},
                    new int[] {1, 3, 10, 12},
                    new int[] {1, 7, 2, 5});
            } else if (tc == 13) {
                // Ties in mass
                cd = new CaseData(4,
                    new int[] {0, 0, 1, 1, 0, 1},
                    new int[] {1, 4, 2, 8, 10, 14},
                    new int[] {3, 3, 5, 5, 2, 2});
            } else if (tc == 14) {
                // Max x, max h, max m small
                cd = new CaseData(2000,
                    new int[] {0, 1, 0, 1},
                    new int[] {2000, 2000, 2000, 2000},
                    new int[] {2000, 2000, 2000, 2000});
            } else if (tc == 15) {
                // x=1, h=1 all
                cd = new CaseData(1,
                    new int[] {0, 1, 0, 1, 0, 1},
                    new int[] {1, 1, 1, 1, 1, 1},
                    new int[] {1, 1, 1, 1, 1, 1});
            } else if (tc == 16) {
                // Extra type 0 candies
                cd = new CaseData(10,
                    new int[] {0, 0, 0, 0, 1, 1},
                    new int[] {2, 4, 6, 8, 5, 12},
                    new int[] {2, 3, 4, 5, 3, 4});
            } else if (tc == 17) {
                // Classic 4 10 case
                cd = new CaseData(10,
                    new int[] {0, 1, 0, 1},
                    new int[] {5, 10, 12, 15},
                    new int[] {3, 9, 2, 5});
            } else if (tc == 18) {
                // Only one step reachable from each start
                cd = new CaseData(5,
                    new int[] {0, 1, 0, 1},
                    new int[] {5, 5, 100, 100},
                    new int[] {10, 10, 1, 1});
            } else if (tc == 19) {
                cd = makeChain(20, 1, 1, 2);
                shuffleCase(cd, rng);
            } else if (tc < 70) {
                int mode = (tc - 20) % 5;
                int n = 10 + rng.nextInt(491);
                int x;
                int[] t = new int[n];
                int[] h = new int[n];
                int[] m = new int[n];
                if (mode == 0) {
                    x = 1 + rng.nextInt(100);
                    for (int i = 0; i < n; i++) {
                        t[i] = rng.nextInt(2);
                        h[i] = 1 + rng.nextInt(2000);
                        m[i] = 1 + rng.nextInt(200);
                    }
                    cd = new CaseData(x, t, h, m);
                } else if (mode == 1) {
                    x = 1 + rng.nextInt(10);
                    cd = makeChain(n, x, rng.nextInt(2), 1 + rng.nextInt(5));
                    shuffleCase(cd, rng);
                } else if (mode == 2) {
                    x = 1 + rng.nextInt(500);
                    for (int i = 0; i < n; i++) {
                        t[i] = rng.nextInt(2);
                        h[i] = 1 + rng.nextInt(2000);
                        m[i] = 1 + rng.nextInt(2000);
                    }
                    cd = new CaseData(x, t, h, m);
                } else if (mode == 3) {
                    x = 1 + rng.nextInt(50);
                    int dominant = rng.nextInt(2);
                    for (int i = 0; i < n; i++) {
                        t[i] = (rng.nextInt(10) < 8) ? dominant : (dominant ^ 1);
                        h[i] = 1 + rng.nextInt(1500);
                        m[i] = 1 + rng.nextInt(50);
                    }
                    cd = new CaseData(x, t, h, m);
                } else {
                    x = 1 + rng.nextInt(20);
                    cd = makeTrap(n, x, rng);
                    shuffleCase(cd, rng);
                }
            } else {
                int idx = tc - 70;
                int n = 2000;
                if (idx < 5) {
                    cd = makeChain(n, 1, idx & 1, 1);
                    shuffleCase(cd, rng);
                } else if (idx < 10) {
                    int[] t = new int[n];
                    int[] h = new int[n];
                    int[] m = new int[n];
                    for (int i = 0; i < n; i++) {
                        t[i] = i & 1;
                        h[i] = 1;
                        m[i] = 2000;
                    }
                    cd = new CaseData(1, t, h, m);
                } else if (idx < 15) {
                    cd = makeTrap(n, 1 + idx, rng);
                    shuffleCase(cd, rng);
                } else if (idx == 15) {
                    int[] t = new int[n];
                    int[] h = new int[n];
                    int[] m = new int[n];
                    for (int i = 0; i < n; i++) {
                        t[i] = 0;
                        h[i] = 1 + (i % 1000);
                        m[i] = 2000;
                    }
                    cd = new CaseData(2000, t, h, m);
                } else if (idx == 16) {
                    int[] t = new int[n];
                    int[] h = new int[n];
                    int[] m = new int[n];
                    for (int i = 0; i < n; i++) {
                        t[i] = i & 1;
                        h[i] = 2;
                        m[i] = 2000;
                    }
                    cd = new CaseData(1, t, h, m);
                } else if (idx < 22) {
                    // Exact staircase forcing full n=2000 scan every iteration
                    int[] t = new int[n];
                    int[] h = new int[n];
                    int[] m = new int[n];
                    for (int i = 0; i < n; i++) {
                        t[i] = i & 1;
                        h[i] = 1 + i;
                        m[i] = 1 + rng.nextInt(50);
                    }
                    cd = new CaseData(2000, t, h, m);
                    shuffleCase(cd, rng);
                } else if (idx < 26) {
                    // Reverse-sorted heights, huge masses
                    int[] t = new int[n];
                    int[] h = new int[n];
                    int[] m = new int[n];
                    for (int i = 0; i < n; i++) {
                        t[i] = i & 1;
                        h[i] = 2000 - i;
                        m[i] = 1 + (i % 7);
                    }
                    cd = new CaseData(1, t, h, m);
                } else {
                    int[] t = new int[n];
                    int[] h = new int[n];
                    int[] m = new int[n];
                    for (int i = 0; i < n; i++) {
                        t[i] = rng.nextInt(2);
                        h[i] = 1 + rng.nextInt(2000);
                        m[i] = 1 + rng.nextInt(2000);
                    }
                    cd = new CaseData(1 + rng.nextInt(2000), t, h, m);
                }
            }

            String name = String.format(Locale.US, "%02d.txt", tc);
            int ans = solve(cd.x, cd.t, cd.h, cd.m);

            try (BufferedWriter iw = Files.newBufferedWriter(inputDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                iw.write(cd.t.length + " " + cd.x + "\n");
                for (int i = 0; i < cd.t.length; i++) {
                    iw.write(cd.t[i] + " " + cd.h[i] + " " + cd.m[i] + "\n");
                }
            }
            try (BufferedWriter ow = Files.newBufferedWriter(outputDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                ow.write(ans + "\n");
            }
        }
    }
}
