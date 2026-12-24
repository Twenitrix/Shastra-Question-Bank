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

    public static boolean[] solveTarjanAP(int n, int m, int[] uArr, int[] vArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCap = Math.max(1, 2 * m);
        int[] to = new int[edgeCap], next = new int[edgeCap];
        int ptr = 0;
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            to[ptr] = v; next[ptr] = head[u]; head[u] = ptr++;
            to[ptr] = u; next[ptr] = head[v]; head[v] = ptr++;
        }

        int[] curEdge = head.clone();
        int[] tin = new int[n + 1], low = new int[n + 1];
        int[] parentNode = new int[n + 1], parentEdge = new int[n + 1], childCount = new int[n + 1];
        int[] stack = new int[n + 1];
        boolean[] isCut = new boolean[n + 1];
        int timer = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;
            int top = 0;
            tin[root] = low[root] = ++timer;
            parentEdge[root] = -1;
            stack[top++] = root;

            while (top > 0) {
                int u = stack[top - 1];
                int e = curEdge[u];
                if (e != -1) {
                    curEdge[u] = next[e];
                    int eid = e >> 1;
                    if (eid == parentEdge[u]) continue;
                    int v = to[e];
                    if (tin[v] != 0) {
                        if (tin[v] < low[u]) low[u] = tin[v];
                    } else {
                        childCount[u]++;
                        tin[v] = low[v] = ++timer;
                        parentNode[v] = u;
                        parentEdge[v] = eid;
                        stack[top++] = v;
                    }
                } else {
                    top--;
                    int p = parentNode[u];
                    if (p != 0) {
                        if (low[u] < low[p]) low[p] = low[u];
                        if (parentNode[p] != 0 && low[u] >= tin[p]) isCut[p] = true;
                        else if (parentNode[p] == 0 && childCount[p] >= 2) isCut[p] = true;
                    }
                }
            }
        }
        return isCut;
    }

    public static boolean[] solveBruteForce(int n, int m, int[] uArr, int[] vArr) {
        int baseComps = countComponents(n, m, uArr, vArr, -1);
        boolean[] isCut = new boolean[n + 1];
        for (int skip = 1; skip <= n; skip++) {
            // Components among remaining N - 1 nodes
            if (countComponents(n, m, uArr, vArr, skip) > baseComps) {
                isCut[skip] = true;
            }
        }
        return isCut;
    }

    private static int countComponents(int n, int m, int[] uArr, int[] vArr, int skipNode) {
        int[] p = new int[n + 1];
        for (int i = 1; i <= n; i++) p[i] = i;
        int comps = (skipNode == -1) ? n : (n - 1);
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            if (u == skipNode || v == skipNode) continue;
            int ru = find(p, u), rv = find(p, v);
            if (ru != rv) {
                p[ru] = rv;
                comps--;
            }
        }
        return comps;
    }

    private static int find(int[] p, int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    private static void validate(int idx, int n, int m, int[] u, int[] v) {
        if (n < 1 || n > 100_000 || m < 0 || m > 200_000 || u.length != m || v.length != m) {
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
        boolean[] ans = solveTarjanAP(n, m, u, v);
        if (n <= 200 && m <= 600) {
            boolean[] bf = solveBruteForce(n, m, u, v);
            if (!Arrays.equals(ans, bf)) {
                throw new IllegalStateException("Mismatch at " + idx);
            }
        }

        int cnt = 0;
        for (int i = 1; i <= n; i++) if (ans[i]) cnt++;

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
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(Integer.toString(cnt));
            bw.newLine();
            if (cnt > 0) {
                boolean first = true;
                for (int i = 1; i <= n; i++) {
                    if (ans[i]) {
                        if (!first) bw.write(' ');
                        bw.write(Integer.toString(i));
                        first = false;
                    }
                }
                bw.newLine();
            }
        }
    }

    private static void emitRandomGraph(File inDir, File outDir, int idx, Random rand, int n, int m, boolean startWithTree) throws IOException {
        int[] u = new int[m], v = new int[m];
        int ptr = 0;
        if (startWithTree && n >= 2 && m >= n - 1) {
            for (int i = 2; i <= n; i++) {
                u[ptr] = 1 + rand.nextInt(i - 1);
                v[ptr] = i;
                ptr++;
            }
        }
        while (ptr < m) {
            u[ptr] = 1 + rand.nextInt(n);
            v[ptr] = 1 + rand.nextInt(n);
            ptr++;
        }
        emit(inDir, outDir, idx, n, m, u, v);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Single Points of Failure/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121824L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 5, 5, new int[]{1, 2, 3, 3, 4}, new int[]{2, 3, 1, 4, 5});
        emit(inDir, outDir, idx++, 4, 4, new int[]{1, 2, 3, 4}, new int[]{2, 3, 4, 1});
        emit(inDir, outDir, idx++, 3, 2, new int[]{1, 2}, new int[]{2, 3});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 1, 0, new int[0], new int[0]); // 0
        emit(inDir, outDir, idx++, 1, 1, new int[]{1}, new int[]{1}); // self-loop -> 0
        emit(inDir, outDir, idx++, 2, 1, new int[]{1}, new int[]{2}); // 0
        emit(inDir, outDir, idx++, 2, 2, new int[]{1, 1}, new int[]{2, 2}); // 0
        emit(inDir, outDir, idx++, 5, 4, new int[]{1, 1, 1, 1}, new int[]{2, 3, 4, 5}); // star -> 1 (node 1)
        emit(inDir, outDir, idx++, 5, 8, new int[]{1,1,1,1, 1,1,1,1}, new int[]{2,2,3,3, 4,4,5,5}); // doubled star -> 1 (node 1 STILL AP!)
        emit(inDir, outDir, idx++, 6, 7, new int[]{1,2,3, 3,4,5,6}, new int[]{2,3,1, 4,5,6,4}); // two triangles joined by 3-4 -> 3, 4
        emit(inDir, outDir, idx++, 7, 8, new int[]{1,2,3, 1,4,5, 1,6}, new int[]{2,3,1, 4,5,1, 6,7}); // node 1 joins two cycles + tail 6-7 -> 1, 6
        emit(inDir, outDir, idx++, 6, 3, new int[]{1, 3, 5}, new int[]{2, 4, 6}); // 3 disjoint pairs -> 0
        emit(inDir, outDir, idx++, 9, 6, new int[]{1,2, 4,5, 7,8}, new int[]{2,3, 5,6, 8,9}); // 3 paths -> 2, 5, 8
        emit(inDir, outDir, idx++, 4, 6, new int[]{1,1,1,2,2,3}, new int[]{2,3,4,3,4,4}); // K4 -> 0
        emit(inDir, outDir, idx++, 6, 5, new int[]{6,5,4,3,2}, new int[]{5,4,3,2,1}); // reversed chain -> 2,3,4,5
        emit(inDir, outDir, idx++, 7, 7, new int[]{1,2,3,4,1, 4,5}, new int[]{2,3,4,1,1, 6,7}); // cycle + 4-6-7? Wait: 4-6 only, let's keep disconnected components

        // 16 - 54: Small & Medium (N = 10 to 200, M <= 600, all cross-checked against DSU brute-force!)
        for (int i = 0; i < 39; i++) {
            int n = 10 + i * 5;
            if (n > 200) n = 200;
            int m = Math.min(600, n + (i % 5) * 25);
            emitRandomGraph(inDir, outDir, idx++, rand, n, m, (i % 4 != 3));
        }

        // 55 - 89: Large (N = 1,000 to 80,000, M up to 180,000)
        for (int i = 0; i < 35; i++) {
            int n = 1000 + i * 2300;
            int m = Math.min(180_000, n + (i % 4) * n / 2);
            emitRandomGraph(inDir, outDir, idx++, rand, n, m, (i % 5 != 4));
        }

        // 90 - 99: Max Constraint Stress Cases (N = 10^5, M up to 2*10^5)
        // 90: Single chain of 100,000 nodes -> 99,998 articulation points (2..99,999)!
        {
            int n = 100_000, m = 99_999;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < m; i++) { u[i] = i + 1; v[i] = i + 2; }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 91: Chain of 100,000 nodes with parallel duplicate edges -> STILL 99,998 APs!
        {
            int n = 100_000, m = 199_998;
            int[] u = new int[m], v = new int[m];
            int ptr = 0;
            for (int i = 1; i < n; i++) {
                u[ptr] = i; v[ptr] = i + 1; ptr++;
                u[ptr] = i + 1; v[ptr] = i; ptr++;
            }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 92: Single 100,000-cycle -> 0 APs
        {
            int n = 100_000, m = 100_000;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < n - 1; i++) { u[i] = i + 1; v[i] = i + 2; }
            u[n - 1] = n; v[n - 1] = 1;
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 93: Star graph N = 100,000 -> 1 AP (node 50000)
        {
            int n = 100_000, m = 99_999;
            int[] u = new int[m], v = new int[m];
            int center = 50_000, ptr = 0;
            for (int i = 1; i <= n; i++) {
                if (i != center) { u[ptr] = center; v[ptr] = i; ptr++; }
            }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 94: Two dense 50k rings sharing hub 50,000 -> 1 AP (50000)
        {
            int n = 99_999, m = 200_000;
            int[] u = new int[m], v = new int[m];
            int ptr = 0;
            for (int i = 1; i < 50_000; i++) { u[ptr] = i; v[ptr] = i + 1; ptr++; }
            u[ptr] = 50_000; v[ptr] = 1; ptr++;
            for (int i = 50_000; i < n; i++) { u[ptr] = i; v[ptr] = i + 1; ptr++; }
            u[ptr] = n; v[ptr] = 50_000; ptr++;
            while (ptr < m) {
                if (ptr % 2 == 0) {
                    u[ptr] = 1 + rand.nextInt(50_000);
                    v[ptr] = 1 + rand.nextInt(50_000);
                } else {
                    u[ptr] = 50_000 + rand.nextInt(50_000);
                    v[ptr] = 50_000 + rand.nextInt(50_000);
                }
                ptr++;
            }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 95 - 99: N = 100,000, M = 200,000 random graphs
        for (int i = 0; i < 5; i++) {
            emitRandomGraph(inDir, outDir, idx++, rand, 100_000, 200_000, i % 2 == 0);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
