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

    public static long[] solveTarjanIterative(int n, int m, int[] uArr, int[] vArr) {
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
        int[] parentNode = new int[n + 1], parentEdge = new int[n + 1], stack = new int[n + 1];
        long[] bridges = new long[Math.max(1, m)];
        int bc = 0, timer = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;
            int top = 0;
            tin[root] = low[root] = ++timer;
            parentNode[root] = 0;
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
                        if (low[u] > tin[p]) {
                            int a = Math.min(p, u), b = Math.max(p, u);
                            bridges[bc++] = (((long) a) << 20) | b;
                        }
                    }
                }
            }
        }
        long[] res = Arrays.copyOf(bridges, bc);
        Arrays.sort(res);
        return res;
    }

    public static long[] solveBruteForce(int n, int m, int[] uArr, int[] vArr) {
        int baseComps = countComponents(n, m, uArr, vArr, -1);
        long[] bridges = new long[Math.max(1, m)];
        int bc = 0;
        for (int skip = 0; skip < m; skip++) {
            if (countComponents(n, m, uArr, vArr, skip) > baseComps) {
                int a = Math.min(uArr[skip], vArr[skip]);
                int b = Math.max(uArr[skip], vArr[skip]);
                bridges[bc++] = (((long) a) << 20) | b;
            }
        }
        long[] res = Arrays.copyOf(bridges, bc);
        Arrays.sort(res);
        return res;
    }

    private static int countComponents(int n, int m, int[] uArr, int[] vArr, int skipEdge) {
        int[] p = new int[n + 1];
        for (int i = 1; i <= n; i++) p[i] = i;
        int comps = n;
        for (int i = 0; i < m; i++) {
            if (i == skipEdge) continue;
            int ru = find(p, uArr[i]), rv = find(p, vArr[i]);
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
            if (u[i] < 1 || u[i] > n || v[i] < 1 || v[i] > n || u[i] == v[i]) {
                throw new IllegalStateException("Bad edge at " + idx + ": " + u[i] + " " + v[i]);
            }
        }
    }

    private static void emit(File inDir, File outDir, int idx, int n, int m, int[] u, int[] v) throws IOException {
        validate(idx, n, m, u, v);
        long[] ans = solveTarjanIterative(n, m, u, v);
        if (m <= 350 && n <= 200) {
            long[] bf = solveBruteForce(n, m, u, v);
            if (!Arrays.equals(ans, bf)) {
                throw new IllegalStateException("Mismatch at " + idx);
            }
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
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(Integer.toString(ans.length));
            bw.newLine();
            for (long packed : ans) {
                bw.write((packed >>> 20) + " " + (packed & 0xFFFFFL));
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
            int a = 1 + rand.nextInt(n);
            int b = 1 + rand.nextInt(n);
            if (a != b) {
                u[ptr] = a;
                v[ptr] = b;
                ptr++;
            }
        }
        emit(inDir, outDir, idx, n, m, u, v);
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Critical Cables/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121823L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 5, 5, new int[]{1, 2, 3, 3, 4}, new int[]{2, 3, 1, 4, 5});
        emit(inDir, outDir, idx++, 4, 4, new int[]{1, 2, 3, 4}, new int[]{2, 3, 4, 1});
        emit(inDir, outDir, idx++, 2, 2, new int[]{1, 1}, new int[]{2, 2});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 1, 0, new int[0], new int[0]); // 0
        emit(inDir, outDir, idx++, 5, 0, new int[0], new int[0]); // 0
        emit(inDir, outDir, idx++, 2, 1, new int[]{2}, new int[]{1}); // 1 / 1 2
        emit(inDir, outDir, idx++, 6, 5, new int[]{5, 3, 2, 4, 1}, new int[]{6, 4, 3, 5, 2}); // chain reversed edges -> 5 bridges sorted
        emit(inDir, outDir, idx++, 6, 6, new int[]{1, 2, 2, 3, 4, 5}, new int[]{2, 3, 3, 4, 5, 6}); // parallel middle edge kills 2-3 bridge!
        emit(inDir, outDir, idx++, 7, 7, new int[]{1,2,3,1, 4,5,6}, new int[]{2,3,1,4, 5,6,4}); // two cycles joined by 1-4 bridge
        emit(inDir, outDir, idx++, 6, 3, new int[]{1, 3, 5}, new int[]{2, 4, 6}); // 3 disconnected edges -> 3 bridges
        emit(inDir, outDir, idx++, 8, 8, new int[]{1,2,3,4,1, 5,6,7}, new int[]{2,3,4,1,5, 6,7,8}); // cycle + tail
        emit(inDir, outDir, idx++, 5, 4, new int[]{1,1,1,1}, new int[]{2,3,4,5}); // star -> 4 bridges
        emit(inDir, outDir, idx++, 5, 8, new int[]{1,1,1,1, 1,1,1,1}, new int[]{2,2,3,3, 4,4,5,5}); // doubled star -> 0 bridges
        emit(inDir, outDir, idx++, 4, 6, new int[]{1,1,1,2,2,3}, new int[]{2,3,4,3,4,4}); // K4 -> 0
        emit(inDir, outDir, idx++, 6, 7, new int[]{1,2,3,1,4,5,6}, new int[]{2,3,4,4,5,6,4}); // barbell without bridge? Wait: 1-2-3-4-1 + 4-5-6-4 = 0 bridges!
        emit(inDir, outDir, idx++, 8, 9, new int[]{1,2,3,1, 4,5, 5,6,7}, new int[]{2,3,4,3, 5,6, 7,7,8}); // mixed!

        // 16 - 54: Small & Medium (N = 10 to 180, M <= 350, all cross-checked against brute-force!)
        for (int i = 0; i < 39; i++) {
            int n = 10 + i * 4;
            int m = Math.min(350, n + (i % 5) * 20);
            boolean treeFirst = (i % 4 != 3);
            emitRandomGraph(inDir, outDir, idx++, rand, n, m, treeFirst);
        }

        // 55 - 89: Large (N = 1,000 to 80,000, M up to 180,000)
        for (int i = 0; i < 35; i++) {
            int n = 1000 + i * 2300;
            int m = Math.min(180_000, n + (i % 4) * n / 2);
            emitRandomGraph(inDir, outDir, idx++, rand, n, m, (i % 5 != 4));
        }

        // 90 - 99: Max Constraint Stress Cases (N = 10^5, M up to 2*10^5)
        // 90: Single chain of 100,000 nodes (99,999 bridges, crashes recursive DFS!)
        {
            int n = 100_000, m = 99_999;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < m; i++) { u[i] = m - i; v[i] = m - i + 1; } // reversed order to test sorting too
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 91: Chain of 100,000 nodes with parallel duplicate edges on EVERY link -> 0 bridges!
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
        // 92: Single 100,000-cycle -> 0 bridges
        {
            int n = 100_000, m = 100_000;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < n - 1; i++) { u[i] = i + 1; v[i] = i + 2; }
            u[n - 1] = n; v[n - 1] = 1;
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 93: Star graph N = 100,000 -> 99,999 bridges
        {
            int n = 100_000, m = 99_999;
            int[] u = new int[m], v = new int[m];
            for (int i = 0; i < m; i++) { u[i] = i + 2; v[i] = 1; }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 94: Two dense 50k rings connected by a single bridge -> 1 bridge
        {
            int n = 100_000, m = 200_000;
            int[] u = new int[m], v = new int[m];
            int ptr = 0;
            for (int i = 1; i < 50_000; i++) { u[ptr] = i; v[ptr] = i + 1; ptr++; }
            u[ptr] = 50_000; v[ptr] = 1; ptr++;
            for (int i = 50_001; i < 100_000; i++) { u[ptr] = i; v[ptr] = i + 1; ptr++; }
            u[ptr] = 100_000; v[ptr] = 50_001; ptr++;
            u[ptr] = 25_000; v[ptr] = 75_000; ptr++; // THE single bridge!
            while (ptr < m) {
                if (ptr % 2 == 0) {
                    int a = 1 + rand.nextInt(50_000), b = 1 + rand.nextInt(50_000);
                    if (a != b) { u[ptr] = a; v[ptr] = b; ptr++; }
                } else {
                    int a = 50_001 + rand.nextInt(50_000), b = 50_001 + rand.nextInt(50_000);
                    if (a != b) { u[ptr] = a; v[ptr] = b; ptr++; }
                }
            }
            emit(inDir, outDir, idx++, n, m, u, v);
        }
        // 95 - 99: N = 100,000, M = 200,000 random multi-graphs (connected and disconnected)
        for (int i = 0; i < 5; i++) {
            emitRandomGraph(inDir, outDir, idx++, rand, 100_000, 200_000, i % 2 == 0);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
