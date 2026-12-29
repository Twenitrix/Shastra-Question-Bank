import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static final long SEED = 89804L;
    private static final int NUM_CASES = 100;
    private static final int MAX_A = 1_000_000;

    static int solve(int m, int k, int[] a) {
        int maxA = 0;
        for (int v : a) {
            if (v > maxA) {
                maxA = v;
            }
        }
        int[] cnt = new int[maxA + 1];
        for (int v : a) {
            cnt[v]++;
        }
        int[] active = new int[maxA + 1];
        int sum = 0;
        int removed = 0;
        for (int t = 1; t <= maxA; t++) {
            if (t - m >= 1) {
                sum -= active[t - m];
            }
            active[t] = cnt[t];
            sum += active[t];
            if (sum >= k) {
                int drop = sum - (k - 1);
                active[t] -= drop;
                sum -= drop;
                removed += drop;
            }
        }
        return removed;
    }

    static void shuffle(Random rng, int[] a) {
        for (int i = a.length - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
    }

    static int[] distinctRandom(Random rng, int n, int lo, int hi) {
        int span = hi - lo + 1;
        if (n <= span / 3) {
            boolean[] used = new boolean[span];
            int[] a = new int[n];
            int filled = 0;
            while (filled < n) {
                int x = rng.nextInt(span);
                if (!used[x]) {
                    used[x] = true;
                    a[filled++] = lo + x;
                }
            }
            return a;
        }
        int[] pool = new int[span];
        for (int i = 0; i < span; i++) {
            pool[i] = lo + i;
        }
        for (int i = 0; i < n; i++) {
            int j = i + rng.nextInt(span - i);
            int tmp = pool[i];
            pool[i] = pool[j];
            pool[j] = tmp;
        }
        int[] a = new int[n];
        System.arraycopy(pool, 0, a, 0, n);
        return a;
    }

    static int[] consecutive(int start, int n, int step) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = start + i * step;
        }
        return a;
    }

    static int[] clustered(Random rng, int n, int clusters, int clusterGap) {
        int[] a = new int[n];
        int base = 1;
        int per = n / clusters;
        int idx = 0;
        for (int c = 0; c < clusters; c++) {
            int sz = (c == clusters - 1) ? (n - idx) : per;
            for (int j = 0; j < sz; j++) {
                a[idx++] = base + j;
            }
            base += sz + clusterGap;
        }
        shuffle(rng, a);
        return a;
    }

    static void reverse(int[] a) {
        for (int l = 0, r = a.length - 1; l < r; l++, r--) {
            int tmp = a[l];
            a[l] = a[r];
            a[r] = tmp;
        }
    }

    public static void main(String[] args) throws IOException {
        Path outRoot = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inDir = outRoot.resolve("Input");
        Path outDir = outRoot.resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(SEED);

        int[] edgeM = {
            3, 10, 3, 1, 1000000, 1, 1, 1, 1000000, 1000000,
            5, 5, 5, 10, 1000000, 999999, 4, 4, 4, 4
        };
        int[] edgeK = {
            2, 3, 2, 1, 1, 1, 2, 5, 3, 5,
            5, 5, 5, 1, 10, 10, 3, 2, 2, 2
        };
        int[][] edgeA = {
            {3, 5, 1},
            {12, 8, 18, 25, 1},
            {1, 2, 3, 4, 5, 6},
            {1},
            {1000000},
            {1, 2, 3, 4, 5},
            {1, 2, 3, 4, 5},
            {10, 100, 1000, 10000, 100000},
            {1, 250000, 500000, 750000, 1000000},
            {1, 2, 3, 4, 5},
            {5, 4, 3, 2, 1},
            {1, 2, 3, 4, 5, 6},
            {1, 2, 3, 4, 6, 7},
            {10, 20, 30, 40, 50, 60, 70, 80, 90, 100},
            {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
            {1, 2, 3, 4, 5, 6, 7, 8, 9, 1000000},
            {1, 2, 3, 4, 5, 6, 7, 8},
            {1, 3, 5, 7, 9, 11, 13, 15},
            {1, 4, 7, 10, 13, 16, 19, 22},
            {1, 5, 9, 13, 17, 21, 25, 29}
        };

        for (int tc = 0; tc < NUM_CASES; tc++) {
            int m;
            int k;
            int[] a;

            if (tc < 20) {
                m = edgeM[tc];
                k = edgeK[tc];
                a = edgeA[tc];
            } else if (tc < 70) {
                int n = 20 + rng.nextInt(49981);
                int mode = tc % 5;
                if (mode == 0) {
                    a = distinctRandom(rng, n, 1, MAX_A);
                    m = 1 + rng.nextInt(MAX_A);
                    k = 1 + rng.nextInt(n);
                } else if (mode == 1) {
                    int lo = 1 + rng.nextInt(MAX_A - n - 10);
                    a = distinctRandom(rng, n, lo, lo + n + rng.nextInt(10));
                    m = 1 + rng.nextInt(Math.min(n * 2, MAX_A));
                    k = 1 + rng.nextInt(Math.min(m + 2, n));
                } else if (mode == 2) {
                    a = distinctRandom(rng, n, 1, Math.min(MAX_A, n * 3));
                    m = 1 + rng.nextInt(200);
                    k = 1 + rng.nextInt(Math.min(m, n));
                } else if (mode == 3) {
                    a = clustered(rng, n, 2 + rng.nextInt(10), 5 + rng.nextInt(500));
                    m = 2 + rng.nextInt(5000);
                    k = 1 + rng.nextInt(Math.min(m + 5, n));
                } else {
                    a = distinctRandom(rng, n, 1, MAX_A);
                    m = 10000 + rng.nextInt(990001);
                    k = 1 + rng.nextInt(n);
                }
            } else {
                int maxN = 200000;
                switch (tc) {
                    case 70: a = consecutive(1, maxN, 1); m = 1; k = 1; break;
                    case 71: a = consecutive(1, maxN, 1); m = 1; k = 2; break;
                    case 72: a = consecutive(1, maxN, 1); m = 2; k = 2; break;
                    case 73: a = consecutive(1, maxN, 1); m = 3; k = 2; break;
                    case 74: a = consecutive(1, maxN, 1); m = 10; k = 3; break;
                    case 75: a = consecutive(1, maxN, 1); m = 1000; k = 1; break;
                    case 76: a = consecutive(1, maxN, 1); m = 1000; k = 500; break;
                    case 77: a = consecutive(1, maxN, 1); m = 100000; k = 50000; break;
                    case 78: a = consecutive(1, maxN, 1); m = MAX_A; k = maxN; break;
                    case 79: a = consecutive(1, maxN, 1); m = MAX_A; k = 1; break;
                    case 80: a = consecutive(1, maxN, 1); m = MAX_A; k = maxN / 2; break;
                    case 81: a = consecutive(1, maxN, 1); reverse(a); m = 5000; k = 2500; break;
                    case 82: a = consecutive(800001, maxN, 1); m = 200; k = 50; break;
                    case 83: a = consecutive(800001, maxN, 1); reverse(a); m = MAX_A; k = 123456; break;
                    case 84: a = consecutive(1, maxN, 5); m = 5; k = 2; break;
                    case 85: a = consecutive(1, maxN, 5); m = 6; k = 2; break;
                    case 86: a = consecutive(1, maxN, 5); m = 500; k = 50; break;
                    case 87: a = consecutive(1, maxN, 5); shuffle(rng, a); m = 500000; k = 50000; break;
                    case 88: a = consecutive(1, maxN, 5); m = 999999; k = 199999; break;
                    case 89: a = consecutive(1, maxN, 5); m = 999995; k = 200000; break;
                    case 90: a = clustered(rng, maxN, 10, 5000); m = 4999; k = 1000; break;
                    case 91: a = clustered(rng, maxN, 10, 5000); m = 25000; k = 15000; break;
                    case 92: a = clustered(rng, maxN, 200, 1000); m = 1500; k = 500; break;
                    case 93: a = distinctRandom(rng, maxN, 1, MAX_A); m = 10000; k = 1000; break;
                    case 94: a = distinctRandom(rng, maxN, 1, MAX_A); m = 100000; k = 10000; break;
                    case 95: a = distinctRandom(rng, maxN, 1, MAX_A); m = 500000; k = 50000; break;
                    case 96: a = distinctRandom(rng, maxN, 1, MAX_A); m = MAX_A; k = 100000; break;
                    case 97: a = distinctRandom(rng, maxN, 1, MAX_A); m = 12345; k = 1; break;
                    case 98: a = distinctRandom(rng, maxN, 1, MAX_A); m = 5000; k = 1000; break;
                    default: a = distinctRandom(rng, maxN, 1, 250000); m = 10000; k = 2000; break;
                }
            }

            int n = a.length;
            int ans = solve(m, k, a);
            String name = String.format("%02d.txt", tc);

            try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                bw.write(n + " " + m + " " + k + "\n");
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
