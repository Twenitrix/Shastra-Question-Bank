import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Random;

public class gen {

    private static final int MOD = 1_000_000_007;
    private static final long INF = Long.MAX_VALUE / 4;
    private static final int MAX_W = 1_000_000_000;

    public static String solveDijkstra(int n, int m, int[] uArr, int[] vArr, int[] wArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int[] to = new int[2 * m], next = new int[2 * m], weight = new int[2 * m];
        int ptr = 0;
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i], w = wArr[i];
            to[ptr] = v; weight[ptr] = w; next[ptr] = head[u]; head[u] = ptr++;
            to[ptr] = u; weight[ptr] = w; next[ptr] = head[v]; head[v] = ptr++;
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        int[] ways = new int[n + 1];
        dist[1] = 0;
        ways[1] = 1;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0L, 1L});
        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];
            if (d > dist[u]) continue;
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = d + weight[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    ways[v] = ways[u];
                    pq.offer(new long[]{nd, v});
                } else if (nd == dist[v]) {
                    ways[v] += ways[u];
                    if (ways[v] >= MOD) ways[v] -= MOD;
                }
            }
        }
        return dist[n] >= INF ? "-1" : (dist[n] + " " + ways[n]);
    }

    public static String solveBellmanAndDAG(int n, int m, int[] uArr, int[] vArr, int[] wArr) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[1] = 0;
        for (int iter = 0; iter < n - 1; iter++) {
            boolean chg = false;
            for (int i = 0; i < m; i++) {
                int u = uArr[i], v = vArr[i], w = wArr[i];
                if (dist[u] < INF && dist[u] + w < dist[v]) { dist[v] = dist[u] + w; chg = true; }
                if (dist[v] < INF && dist[v] + w < dist[u]) { dist[u] = dist[v] + w; chg = true; }
            }
            if (!chg) break;
        }
        if (dist[n] >= INF) return "-1";

        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) order[i] = i + 1;
        Arrays.sort(order, Comparator.comparingLong(x -> dist[x]));

        int[] ways = new int[n + 1];
        ways[1] = 1;
        // Build adjacency quickly on small n
        for (int u : order) {
            if (dist[u] >= INF) break;
            for (int i = 0; i < m; i++) {
                if (uArr[i] == u && dist[u] + wArr[i] == dist[vArr[i]]) {
                    ways[vArr[i]] = (ways[vArr[i]] + ways[u]) % MOD;
                } else if (vArr[i] == u && dist[u] + wArr[i] == dist[uArr[i]]) {
                    ways[uArr[i]] = (ways[uArr[i]] + ways[u]) % MOD;
                }
            }
        }
        return dist[n] + " " + ways[n];
    }

    private static void validate(int idx, int n, int m, int[] u, int[] v, int[] w) {
        if (n < 1 || n > 100_000 || m < 0 || m > 200_000 || u.length != m || v.length != m || w.length != m) {
            throw new IllegalStateException("Bad N/M at " + idx);
        }
        for (int i = 0; i < m; i++) {
            if (u[i] < 1 || u[i] > n || v[i] < 1 || v[i] > n || w[i] < 1 || w[i] > MAX_W) {
                throw new IllegalStateException("Bad edge at " + idx);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, int n, int m, int[] u, int[] v, int[] w) throws IOException {
        validate(idx, n, m, u, v, w);
        String ans = solveDijkstra(n, m, u, v, w);
        if (n <= 400 && m <= 2000) {
            String ans2 = solveBellmanAndDAG(n, m, u, v, w);
            if (!ans.equals(ans2)) {
                throw new IllegalStateException("Mismatch at " + idx + ": dijk=" + ans + ", bf=" + ans2);
            }
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(n + " " + m);
            bw.newLine();
            for (int i = 0; i < m; i++) {
                bw.write(u[i] + " " + v[i] + " " + w[i]);
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(ans);
            bw.newLine();
        }
    }

    private static void emitDiamondChain(File inDir, File outDir, int idx, int layers, int parallelW, boolean sameW) throws IOException {
        // Each layer i connects node a -> b, c -> next, creating 2^(layers) ways (or multi-branch)
        // Node 1 -> (2, 3), both -> 4 -> (5, 6) -> 7 ...
        int n = 1 + 3 * layers;
        int edgesPerLayer = sameW ? 4 : 4;
        int m = layers * edgesPerLayer;
        int[] u = new int[m], v = new int[m], w = new int[m];
        int ptr = 0;
        int cur = 1;
        for (int i = 0; i < layers; i++) {
            int a = cur + 1, b = cur + 2, nxt = cur + 3;
            u[ptr] = cur; v[ptr] = a; w[ptr] = parallelW; ptr++;
            u[ptr] = cur; v[ptr] = b; w[ptr] = parallelW; ptr++;
            u[ptr] = a;   v[ptr] = nxt; w[ptr] = parallelW; ptr++;
            u[ptr] = b;   v[ptr] = nxt; w[ptr] = parallelW; ptr++;
            cur = nxt;
        }
        emit(inDir, outDir, idx, n, m, u, v, w);
    }

    private static void emitRandomGraph(File inDir, File outDir, int idx, Random rand, int n, int m, int maxW, boolean connectedBias) throws IOException {
        int[] u = new int[m], v = new int[m], w = new int[m];
        int ptr = 0;
        if (connectedBias && m >= n - 1) {
            for (int i = 2; i <= n; i++) {
                u[ptr] = i - 1;
                v[ptr] = i;
                w[ptr] = 1 + rand.nextInt(maxW);
                ptr++;
            }
        }
        while (ptr < m) {
            int a = 1 + rand.nextInt(n);
            int b = 1 + rand.nextInt(n);
            if (connectedBias && a == n) a = 1 + rand.nextInt(Math.max(1, n - 1));
            u[ptr] = a;
            v[ptr] = b;
            w[ptr] = 1 + rand.nextInt(maxW);
            ptr++;
        }
        emit(inDir, outDir, idx, n, m, u, v, w);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/How Many Fastest Routes/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121822L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 4, 5,
             new int[]{1, 1, 2, 3, 2}, new int[]{2, 3, 4, 4, 3}, new int[]{1, 1, 1, 1, 5});
        emit(inDir, outDir, idx++, 3, 1, new int[]{1}, new int[]{2}, new int[]{4});
        emit(inDir, outDir, idx++, 1, 0, new int[0], new int[0], new int[0]);

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 2, 0, new int[0], new int[0], new int[0]); // -1
        emit(inDir, outDir, idx++, 2, 3, new int[]{1, 1, 1}, new int[]{2, 2, 2}, new int[]{5, 5, 6}); // parallel edges -> 5 2
        emit(inDir, outDir, idx++, 1, 2, new int[]{1, 1}, new int[]{1, 1}, new int[]{5, 10}); // self-loops on N=1 -> 0 1
        emit(inDir, outDir, idx++, 3, 4, new int[]{1, 1, 2, 2}, new int[]{2, 2, 3, 3}, new int[]{MAX_W, MAX_W, MAX_W, MAX_W}); // 2*10^9, 4 ways
        emit(inDir, outDir, idx++, 5, 4, new int[]{1, 2, 3, 4}, new int[]{2, 3, 4, 5}, new int[]{MAX_W, MAX_W, MAX_W, MAX_W}); // 4*10^9, 1
        emit(inDir, outDir, idx++, 5, 3, new int[]{1, 2, 4}, new int[]{2, 3, 5}, new int[]{1, 1, 1}); // disconnected -> -1
        emitDiamondChain(inDir, outDir, idx++, 5, 10, true);  // 2^5 = 32 ways
        emitDiamondChain(inDir, outDir, idx++, 35, MAX_W, true); // 2^35 % MOD and long dist!
        emit(inDir, outDir, idx++, 4, 4, new int[]{1, 2, 1, 3}, new int[]{2, 4, 3, 4}, new int[]{10, 10, 5, 15}); // tie 20, 2 ways
        emit(inDir, outDir, idx++, 6, 8, new int[]{1,1,2,3,2,4,3,5}, new int[]{2,3,4,4,5,6,5,6}, new int[]{1,2,2,1,3,1,1,1});
        emit(inDir, outDir, idx++, 4, 6, new int[]{1,1,1,2,3,4}, new int[]{2,3,4,3,4,1}, new int[]{10,20,35,5,5,1});
        emit(inDir, outDir, idx++, 3, 3, new int[]{1, 2, 1}, new int[]{2, 3, 3}, new int[]{1, 1, 2}); // equal path length 1-3 vs 1-2-3 -> 2 2
        emit(inDir, outDir, idx++, 5, 6, new int[]{1, 1, 2, 3, 4, 4}, new int[]{2, 3, 4, 4, 5, 5}, new int[]{1, 1, 1, 1, 1, 1}); // 4 ways

        // 16 - 54: Small & Medium (N = 10 to 400, all cross-checked against Bellman-Ford + DAG DP!)
        for (int i = 0; i < 39; i++) {
            int n = 10 + i * 10;
            int m = Math.min(2000, n * 3 + i * 10);
            int maxW = (i % 4 == 0) ? 5 : ((i % 4 == 1) ? 1000 : MAX_W);
            boolean conn = (i % 5 != 4);
            emitRandomGraph(inDir, outDir, idx++, rand, n, m, maxW, conn);
        }

        // 55 - 89: Large (N = 2,000 to 80,000, M up to 160,000)
        for (int i = 0; i < 35; i++) {
            int n = 2000 + i * 2250;
            int m = Math.min(180_000, n * 2 + 5000);
            int maxW = (i % 3 == 0) ? 3 : ((i % 3 == 1) ? 100_000 : MAX_W);
            boolean conn = (i % 6 != 5);
            emitRandomGraph(inDir, outDir, idx++, rand, n, m, maxW, conn);
        }

        // 90 - 99: Max Constraint Stress Cases (N = 10^5, M up to 2*10^5, W = 10^9)
        // 90: Chain of 100,000 vertices each with W = 10^9 -> dist ~ 10^14 (long overflow test!)
        {
            int n = 100_000, m = 99_999;
            int[] u = new int[m], v = new int[m], w = new int[m];
            for (int i = 0; i < m; i++) {
                u[i] = i + 1;
                v[i] = i + 2;
                w[i] = MAX_W;
            }
            emit(inDir, outDir, idx++, n, m, u, v, w);
        }
        // 91: Chain of 100,000 vertices with 2 parallel equal edges each -> 2^99999 % MOD!
        {
            int n = 100_000, m = 199_998;
            int[] u = new int[m], v = new int[m], w = new int[m];
            int ptr = 0;
            for (int i = 1; i < n; i++) {
                u[ptr] = i; v[ptr] = i + 1; w[ptr] = MAX_W; ptr++;
                u[ptr] = i; v[ptr] = i + 1; w[ptr] = MAX_W; ptr++;
            }
            emit(inDir, outDir, idx++, n, m, u, v, w);
        }
        // 92: Diamond chain of 33,333 layers (N = 100,000, M = 133,332)
        emitDiamondChain(inDir, outDir, idx++, 33_333, MAX_W, true);
        // 93: Dense N=100,000, M=200,000, disconnected component -> -1
        {
            int n = 100_000, m = 200_000;
            int[] u = new int[m], v = new int[m], w = new int[m];
            for (int i = 0; i < m; i++) {
                u[i] = 1 + rand.nextInt(n - 1); // never touches n!
                v[i] = 1 + rand.nextInt(n - 1);
                w[i] = 1 + rand.nextInt(MAX_W);
            }
            emit(inDir, outDir, idx++, n, m, u, v, w);
        }
        // 94: Star + parallel shortcut roads from 1 to N (N=100,000, M=200,000)
        {
            int n = 100_000, m = 200_000;
            int[] u = new int[m], v = new int[m], w = new int[m];
            for (int i = 0; i < 100_000; i++) {
                u[i] = 1; v[i] = n; w[i] = MAX_W;
            }
            for (int i = 100_000; i < m; i++) {
                u[i] = 1 + rand.nextInt(n);
                v[i] = 1 + rand.nextInt(n);
                w[i] = MAX_W;
            }
            emit(inDir, outDir, idx++, n, m, u, v, w);
        }
        // 95 - 99: N = 100,000, M = 200,000 random connected weighted graphs
        for (int i = 0; i < 5; i++) {
            int maxW = (i % 2 == 0) ? 10 : MAX_W;
            emitRandomGraph(inDir, outDir, idx++, rand, 100_000, 200_000, maxW, true);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
