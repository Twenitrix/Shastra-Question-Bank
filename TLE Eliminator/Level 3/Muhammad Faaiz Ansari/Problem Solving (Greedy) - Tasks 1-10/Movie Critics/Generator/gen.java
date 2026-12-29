import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 25003L;
    private static final int NUM_CASES = 100;

    static int solve(int k, int[] a) {
        int[] b = new int[a.length];
        int m = 0;
        for (int x : a) {
            if (m == 0 || b[m - 1] != x) {
                b[m++] = x;
            }
        }
        int[] gain = new int[k + 1];
        if (m > 1) {
            gain[b[0]]++;
            gain[b[m - 1]]++;
            for (int i = 1; i < m - 1; i++) {
                gain[b[i]] += (b[i - 1] == b[i + 1]) ? 2 : 1;
            }
        }
        int best = 1;
        for (int g = 2; g <= k; g++) {
            if (gain[g] > gain[best]) {
                best = g;
            }
        }
        return best;
    }

    static void shuffle(Random rng, int[] a) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
    }

    static int[] randomAllPresent(Random rng, int n, int k) {
        int[] a = new int[n];
        for (int i = 0; i < k; i++) {
            a[i] = i + 1;
        }
        for (int i = k; i < n; i++) {
            a[i] = 1 + rng.nextInt(k);
        }
        shuffle(rng, a);
        return a;
    }

    static int[] randomWithRuns(Random rng, int n, int k, int maxRun) {
        int[] a = new int[n];
        boolean[] seen = new boolean[k + 1];
        int missing = k;
        int idx = 0;
        while (idx < n) {
            int val;
            if (n - idx <= missing) {
                val = 1;
                while (seen[val]) {
                    val++;
                }
            } else if (missing > 0 && rng.nextInt(3) == 0) {
                val = 1 + rng.nextInt(k);
                while (seen[val]) {
                    val = (val % k) + 1;
                }
            } else {
                val = 1 + rng.nextInt(k);
            }
            int run = Math.min(n - idx - (missing - (seen[val] ? 0 : 1)), 1 + rng.nextInt(maxRun));
            if (run < 1) {
                run = 1;
            }
            if (!seen[val]) {
                seen[val] = true;
                missing--;
            }
            for (int j = 0; j < run; j++) {
                a[idx++] = val;
            }
        }
        return a;
    }

    static int[] alternating(int n, int k) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = (i % k) + 1;
        }
        return a;
    }

    static int[] heavySandwich(int n, int k, int outer, int winner) {
        int[] a = new int[n];
        int idx = 0;
        for (int g = 1; g <= k; g++) {
            if (g != outer && g != winner) {
                a[idx++] = g;
            }
        }
        boolean toggle = false;
        while (idx < n) {
            a[idx++] = toggle ? winner : outer;
            toggle = !toggle;
        }
        return a;
    }

    static void checkAllPresent(int tc, int k, int[] a) {
        boolean[] seen = new boolean[k + 1];
        int cnt = 0;
        for (int x : a) {
            if (x < 1 || x > k) {
                throw new IllegalStateException("Out of range at tc " + tc + ": " + x);
            }
            if (!seen[x]) {
                seen[x] = true;
                cnt++;
            }
        }
        if (cnt != k) {
            throw new IllegalStateException("Missing genre at tc " + tc + ": got " + cnt + " of " + k);
        }
    }

    public static void main(String[] args) throws IOException {
        Path outRoot = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inDir = outRoot.resolve("Input");
        Path outDir = outRoot.resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(SEED);

        int[] edgeK = {3, 1, 1, 3, 3, 3, 2, 3, 3, 3, 3, 3, 4, 4, 4, 2, 3, 3, 4, 5};
        int[][] edgeA = {
            {1, 1, 2, 3, 2, 3, 3, 1, 1, 3},
            {1},
            {1, 1, 1, 1, 1},
            {1, 2, 3},
            {3, 2, 1},
            {1, 2, 1, 2, 3},
            {1, 2, 1, 2, 1, 2},
            {1, 1, 1, 2, 2, 1, 1, 3, 3},
            {3, 1, 2, 1, 3},
            {2, 1, 3, 1, 2},
            {1, 2, 3, 2, 1},
            {1, 2, 1, 3, 1, 2, 1},
            {1, 2, 4, 2, 3, 2, 1},
            {4, 1, 2, 1, 3, 4},
            {1, 2, 4, 2, 3},
            {2, 2, 1, 2},
            {1, 3, 1, 2},
            {2, 3, 2, 3, 1},
            {1, 1, 1, 4, 4, 2, 2, 3},
            {5, 4, 3, 2, 1, 2, 3, 4, 5}
        };

        for (int tc = 0; tc < NUM_CASES; tc++) {
            int k;
            int[] a;

            if (tc < 20) {
                k = edgeK[tc];
                a = edgeA[tc];
            } else if (tc < 70) {
                int n = 10 + rng.nextInt(39991);
                int mode = tc % 5;
                if (mode == 0) {
                    k = 1 + rng.nextInt(Math.min(n, 20));
                    a = randomWithRuns(rng, n, k, 1 + rng.nextInt(25));
                } else if (mode == 1) {
                    k = 2 + rng.nextInt(n - 1);
                    a = randomAllPresent(rng, n, k);
                } else if (mode == 2) {
                    k = Math.max(2, n / 2);
                    a = randomWithRuns(rng, n, k, 3);
                } else if (mode == 3) {
                    k = 3 + rng.nextInt(Math.min(n - 2, 100));
                    a = heavySandwich(n, k, 1, 2 + rng.nextInt(k - 1));
                } else {
                    k = 2 + rng.nextInt(Math.min(n - 1, 500));
                    a = alternating(n, k);
                }
            } else {
                int maxN = 100000;
                switch (tc) {
                    case 70: k = 1; a = alternating(maxN, 1); break;
                    case 71: k = 2; a = alternating(maxN, 2); break;
                    case 72: k = 2; a = randomWithRuns(rng, maxN, 2, 10); break;
                    case 73: k = 2; a = randomWithRuns(rng, maxN, 2, 200); break;
                    case 74: k = 3; a = alternating(maxN, 3); break;
                    case 75: k = 3; a = heavySandwich(maxN, 3, 1, 3); break;
                    case 76: k = 3; a = heavySandwich(maxN, 3, 2, 3); break;
                    case 77: k = 3; a = randomAllPresent(rng, maxN, 3); break;
                    case 78: k = maxN; a = alternating(maxN, maxN); break;
                    case 79: {
                        k = maxN;
                        a = alternating(maxN, maxN);
                        for (int l = 0, r = maxN - 1; l < r; l++, r--) {
                            int tmp = a[l];
                            a[l] = a[r];
                            a[r] = tmp;
                        }
                        break;
                    }
                    case 80: k = maxN; a = randomAllPresent(rng, maxN, maxN); break;
                    case 81: k = maxN / 2; a = alternating(maxN, k); break;
                    case 82: {
                        k = maxN / 2;
                        a = new int[maxN];
                        for (int i = 0; i < k; i++) {
                            a[2 * i] = i + 1;
                            a[2 * i + 1] = i + 1;
                        }
                        break;
                    }
                    case 83: k = maxN / 2; a = randomAllPresent(rng, maxN, k); break;
                    case 84: k = maxN / 2; a = heavySandwich(maxN, k, 1, k); break;
                    case 85: k = 500; a = alternating(maxN, k); break;
                    case 86: k = 500; a = randomAllPresent(rng, maxN, k); break;
                    case 87: k = 500; a = heavySandwich(maxN, k, 1, 321); break;
                    case 88: k = 5000; a = randomWithRuns(rng, maxN, k, 5); break;
                    case 89: k = 5000; a = heavySandwich(maxN, k, 100, 4999); break;
                    case 90: k = 5000; a = randomAllPresent(rng, maxN, k); break;
                    case 91: k = 10; a = heavySandwich(maxN, k, 1, 10); break;
                    case 92: k = 10; a = randomWithRuns(rng, maxN, k, 50); break;
                    case 93: k = 100; a = alternating(maxN, k); break;
                    case 94: k = 100; a = randomAllPresent(rng, maxN, k); break;
                    case 95: k = 10000; a = randomAllPresent(rng, maxN, k); break;
                    case 96: k = 25000; a = randomAllPresent(rng, maxN, k); break;
                    case 97: k = 99999; a = randomAllPresent(rng, maxN, k); break;
                    case 98: {
                        k = 500;
                        a = new int[maxN];
                        for (int i = 0; i < maxN / 2; i++) {
                            a[i] = (i % k) + 1;
                            a[maxN - 1 - i] = (i % k) + 1;
                        }
                        break;
                    }
                    default: k = 2; a = heavySandwich(maxN, 2, 1, 2); break;
                }
            }

            checkAllPresent(tc, k, a);
            int n = a.length;
            int ans = solve(k, a);
            String name = String.format("%02d.txt", tc);

            try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                bw.write(n + " " + k + "\n");
                for (int i = 0; i < n; i++) {
                    if (i > 0) {
                        bw.write(' ');
                    }
                    bw.write(Integer.toString(a[i]));
                }
                bw.write('\n');
            }
            try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                bw.write(Integer.toString(ans));
                bw.write('\n');
            }
        }
        System.out.println("Generated " + NUM_CASES + " testcases in " + outRoot.toAbsolutePath());
    }
}
