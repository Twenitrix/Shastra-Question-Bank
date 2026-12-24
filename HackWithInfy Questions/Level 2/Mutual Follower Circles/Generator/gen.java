import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Random;

public class gen {

    public static int[] solveTarjan(int n, int m, int[] uArr, int[] vArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCap = Math.max(1, m);
        int[] to = new int[edgeCap], next = new int[edgeCap];
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            to[i] = v; next[i] = head[u]; head[u] = i;
        }

        int[] curEdge = head.clone();
        int[] tin = new int[n + 1], low = new int[n + 1], parent = new int[n + 1];
        int[] dfsStack = new int[n + 1], sccStack = new int[n + 1];
        boolean[] onStack = new boolean[n + 1];

        int timer = 0, sccCount = 0, maxSize = 0;
        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;
            int dfsTop = 0, sccTop = 0;
            tin[root] = low[root] = ++timer;
            parent[root] = 0;
            dfsStack[dfsTop++] = root;
            sccStack[sccTop++] = root;
            onStack[root] = true;

            while (dfsTop > 0) {
                int u = dfsStack[dfsTop - 1];
                int e = curEdge[u];
                if (e != -1) {
                    curEdge[u] = next[e];
                    int v = to[e];
                    if (tin[v] == 0) {
                        tin[v] = low[v] = ++timer;
                        parent[v] = u;
                        dfsStack[dfsTop++] = v;
                        sccStack[sccTop++] = v;
                        onStack[v] = true;
                    } else if (onStack[v] && tin[v] < low[u]) {
                        low[u] = tin[v];
                    }
                } else {
                    dfsTop--;
                    if (low[u] == tin[u]) {
                        sccCount++;
                        int size = 0;
                        while (true) {
                            int w = sccStack[--sccTop];
                            onStack[w] = false;
                            size++;
                            if (w == u) break;
                        }
                        if (size > maxSize) maxSize = size;
                    }
                    int p = parent[u];
                    if (p != 0 && low[u] < low[p]) low[p] = low[u];
                }
            }
        }
        return new int[]{sccCount, maxSize};
    }

    public static int[] solveKosaraju(int n, int m, int[] uArr, int[] vArr) {
        int edgeCap = Math.max(1, m);
        int[] head = new int[n + 1], rHead = new int[n + 1];
        Arrays.fill(head, -1);
        Arrays.fill(rHead, -1);
        int[] to = new int[edgeCap], next = new int[edgeCap];
        int[] rTo = new int[edgeCap], rNext = new int[edgeCap];
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            to[i] = v; next[i] = head[u]; head[u] = i;
            rTo[i] = u; rNext[i] = rHead[v]; rHead[v] = i;
        }

        boolean[] vis = new boolean[n + 1];
        int[] cur = head.clone(), dfsStack = new int[n + 1], order = new int[n];
        int ordPtr = 0;
        for (int root = 1; root <= n; root++) {
            if (vis[root]) continue;
            int top = 0;
            vis[root] = true;
            dfsStack[top++] = root;
            while (top > 0) {
                int u = dfsStack[top - 1];
                int e = cur[u];
                if (e != -1) {
                    cur[u] = next[e];
                    int v = to[e];
                    if (!vis[v]) {
                        vis[v] = true;
                        dfsStack[top++] = v;
                    }
                } else {
                    top--;
                    order[ordPtr++] = u;
                }
            }
        }

        Arrays.fill(vis, false);
        int[] rCur = rHead.clone();
        int sccCount = 0, maxSize = 0;
        for (int i = n - 1; i >= 0; i--) {
            int root = order[i];
            if (vis[root]) continue;
            sccCount++;
            int top = 0, size = 0;
            vis[root] = true;
            dfsStack[top++] = root;
            while (top > 0) {
                int u = dfsStack[--top];
                size++;
                for (int e = rCur[u]; e != -1; e = rNext[e]) {
                    int v = rTo[e];
                    if (!vis[v]) {
                        vis[v] = true;
                        dfsStack[top++] = v;
                    }
                }
            }
            if (size > maxSize) maxSize = size;
        }
        return new int[]{sccCount, maxSize};
    }

    private static void validate(int idx, int n, int m, int[] u, int[] v) {
        if (n < 1 || n > 100_000 || m < 0 || m > 300_000 || u.length != m || v.length != m) {
            throw new IllegalStateException("Bad N/M at " + idx);
        }
        for (int i = 0; i < m; i++) {
            if (u[i] < 1 || u[i] > n || v[i] < 1 || v[i] > n) {
                throw new IllegalStateException("Bad edge at " + idx);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, int n, int m, int[] u, int[] v) throws IOException {
        validate(idx, n, m, u, v);
        int[] ans1 = solveTarjan(n, m, u, v);
        int[] ans2 = solveKosaraju(n, m, u, v);
        if (ans1[0] != ans2[0] || ans1[1] != ans2[1]) {
            throw new IllegalStateException("Mismatch at " + idx + ": tarjan=" + Arrays.toString(ans1) + ", kosaraju=" + Arrays.toString(ans2));
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(n + " " + m);
            bw.newLine();
            for (int i = 0; i < m; i++) {
                bw.write(u[i] + " " + v[i]);
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(ans1[0] + " " + ans1[1]);
            bw.newLine();
        }
    }

    private static void emitClusteredGraph(File inDir, File outDir, int idx, Random rand, int n, int m, int numClusters) throws IOException {
        int[] u = new int[m], v = new int[m];
        int ptr = 0;
        // Build cyclic clusters, plus directed DAG edges between clusters
        int clusterSize = Math.max(1, n / numClusters);
        for (int c = 0; c < numClusters && ptr < m; c++) {
            int start = c * clusterSize + 1;
            int end = (c == numClusters - 1) ? n : Math.min(n, (c + 1) * clusterSize);
            if (start < end) {
                for (int x = start; x < end && ptr < m; x++) { u[ptr] = x; v[ptr] = x + 1; ptr++; }
                if (ptr < m) { u[ptr] = end; v[ptr] = start; ptr++; }
            }
        }
        while (ptr < m) {
            if (rand.nextInt(5) == 0) {
                // Random cross-edge possibly merging two clusters
                u[ptr] = 1 + rand.nextInt(n);
                v[ptr] = 1 + rand.nextInt(n);
            } else {
                // Intra-cluster or forward DAG edge
                int a = 1 + rand.nextInt(n);
                int b = Math.min(n, a + rand.nextInt(Math.max(1, clusterSize)));
                u[ptr] = a;
                v[ptr] = b;
            }
            ptr++;
        }
        emit(inDir, outDir, idx, n, m, u, v);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Mutual Follower Circles/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121825L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 5, 5, new int[]{1, 2, 3, 3, 4}, new int[]{2, 3, 1, 4, 5});
        emit(inDir, outDir, idx++, 3, 0, new int[0], new int[0]);
        emit(inDir, outDir, idx++, 2, 2, new int[]{1, 2}, new int[]{2, 1});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 1, 0, new int[0], new int[0]); // 1 1
        emit(inDir, outDir, idx++, 1, 1, new int[]{1}, new int[]{1}); // 1 1
        emit(inDir, outDir, idx++, 2, 1, new int[]{1}, new int[]{2}); // 2 1
        emit(inDir, outDir, idx++, 2, 3, new int[]{1, 1, 2}, new int[]{2, 2, 1}); // parallel -> 1 2
        emit(inDir, outDir, idx++, 6, 5, new int[]{1,2,3,4,5}, new int[]{2,3,4,5,6}); // directed chain -> 6 1
        emit(inDir, outDir, idx++, 6, 6, new int[]{1,2,3,4,5,6}, new int[]{2,3,4,5,6,1}); // cycle -> 1 6
        emit(inDir, outDir, idx++, 8, 9, new int[]{1,2,3, 4,5,6, 3,6,7}, new int[]{2,3,1, 5,6,4, 7,7,8}); // 4 SCCs, max 3
        emit(inDir, outDir, idx++, 7, 9, new int[]{1,2,3,1, 4,5,6,4, 3}, new int[]{2,3,1,1, 5,6,7,4, 4}); // 3 SCCs, max 3
        emit(inDir, outDir, idx++, 10, 0, new int[0], new int[0]); // 10 1
        emit(inDir, outDir, idx++, 6, 7, new int[]{1,2, 3,4, 5,6, 2}, new int[]{2,1, 4,3, 6,5, 3}); // 3 pairs -> 3 2
        emit(inDir, outDir, idx++, 5, 10, new int[]{1,2,3,4,5, 2,3,4,5,1}, new int[]{2,3,4,5,1, 1,2,3,4,5}); // 1 5
        emit(inDir, outDir, idx++, 7, 7, new int[]{1,2,3,4,5,6,7}, new int[]{2,3,1,5,4,7,6}); // sizes 3,2,2 -> 3 3
        emit(inDir, outDir, idx++, 8, 12, new int[]{1,2,3,4, 4,5,6,7,8, 8,5, 2}, new int[]{2,3,4,1, 5,6,7,8,5, 1, 2, 1}); // single big SCC -> 1 8

        // 16 - 54: Small & Medium (N = 10 to 1,000, M up to 4,000)
        for (int i = 0; i < 39; i++) {
            int n = 10 + i * 25;
            int m = Math.min(4000, n * 3);
            int clusters = Math.max(1, 2 + (i % 15));
            emitClusteredGraph(inDir, outDir, idx++, rand, n, m, clusters);
        }

        // 55 - 89: Large (N = 2,000 to 80,000, M up to 240,000)
        for (int i = 0; i < 35; i++) {
            int n = 2000 + i * 2250;
            int m = Math.min(240_000, n * 2 + 5000);
            int clusters = 5 + (i % 20) * 5;
            emitClusteredGraph(inDir, outDir, idx++, rand, n, m, clusters);
        }

        // 90 - 99: Max Constraint Stress Cases (N = 10^5, M up to 3*10^5)
        // 90: Single 100,000-node directed cycle (crashes recursive Tarjan!) -> 1 100000
        {
            int n = 100_000, m = 100_000;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < n - 1; i++) { u[i] = i + 1; v[i] = i + 2; }
            u[n - 1] = n; v[n - 1] = 1;
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 91: Directed chain of 100,000 nodes -> 100000 1
        {
            int n = 100_000, m = 99_999;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < m; i++) { u[i] = i + 1; v[i] = i + 2; }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 92: N = 100,000, M = 0 -> 100000 1
        emit(inDir, outDir, idx++, 100_000, 0, new int[0], new int[0]);
        // 93: N = 100,000, M = 300,000 full DAG (u < v) -> 100000 1
        {
            int n = 100_000, m = 300_000;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < m; i++) {
                int a = 1 + rand.nextInt(n - 1);
                int b = a + 1 + rand.nextInt(n - a);
                u[i] = a; v[i] = b;
            }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 94: N = 100,000, M = 300,000 one giant SCC + extra random edges -> 1 100000
        {
            int n = 100_000, m = 300_000;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < n - 1; i++) { u[i] = i + 1; v[i] = i + 2; }
            u[n - 1] = n; v[n - 1] = 1;
            for (int i = n; i < m; i++) {
                u[i] = 1 + rand.nextInt(n);
                v[i] = 1 + rand.nextInt(n);
            }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 95 - 99: N = 100,000, M = 300,000 varied cluster sizes
        int[] cl = {2, 10, 50, 200, 1000};
        for (int c : cl) {
            emitClusteredGraph(inDir, outDir, idx++, rand, 100_000, 300_000, c);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
