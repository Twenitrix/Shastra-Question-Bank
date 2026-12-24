import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Random;

public class gen {

    private static final int MAX_N = 100_000;
    private static final int MAX_M = 200_000;
    private static final long MAX_W = 1_000_000_000L;
    private static final long INF = Long.MAX_VALUE / 4;

    private static final class MinHeap {
        long[] dist;
        int[] node;
        int size = 0;

        MinHeap(int initialCapacity) {
            int cap = Math.max(16, initialCapacity);
            this.dist = new long[cap];
            this.node = new int[cap];
        }

        void push(long d, int u) {
            if (size + 1 >= dist.length) {
                int newCap = dist.length << 1;
                dist = Arrays.copyOf(dist, newCap);
                node = Arrays.copyOf(node, newCap);
            }
            int idx = ++size;
            while (idx > 1) {
                int p = idx >>> 1;
                if (dist[p] <= d) {
                    break;
                }
                dist[idx] = dist[p];
                node[idx] = node[p];
                idx = p;
            }
            dist[idx] = d;
            node[idx] = u;
        }

        void popMin() {
            long d = dist[size];
            int u = node[size];
            size--;
            if (size == 0) {
                return;
            }
            int idx = 1;
            int half = size >>> 1;
            while (idx <= half) {
                int child = idx << 1;
                int right = child + 1;
                if (right <= size && dist[right] < dist[child]) {
                    child = right;
                }
                if (d <= dist[child]) {
                    break;
                }
                dist[idx] = dist[child];
                node[idx] = node[child];
                idx = child;
            }
            dist[idx] = d;
            node[idx] = u;
        }
    }

    private static long solve(int n, int m, int[] us, int[] vs, long[] ws) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int totalEdges = m << 1;
        int[] to = new int[totalEdges];
        int[] next = new int[totalEdges];
        long[] wt = new long[totalEdges];

        int edgePtr = 0;
        for (int i = 0; i < m; i++) {
            int u = us[i];
            int v = vs[i];
            long w = ws[i];

            to[edgePtr] = v;
            wt[edgePtr] = w;
            next[edgePtr] = head[u];
            head[u] = edgePtr++;

            to[edgePtr] = u;
            wt[edgePtr] = w;
            next[edgePtr] = head[v];
            head[v] = edgePtr++;
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        dist[1] = 0L;

        MinHeap heap = new MinHeap(m + 2);
        heap.push(0L, 1);

        while (heap.size > 0) {
            long d = heap.dist[1];
            int u = heap.node[1];
            heap.popMin();

            if (d != dist[u]) {
                continue;
            }
            if (u == n) {
                break;
            }
            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = d + wt[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    heap.push(nd, v);
                }
            }
        }
        return dist[n] >= INF ? -1L : dist[n];
    }

    private static Path resolveBaseDir() {
        Path cwd = Paths.get("").toAbsolutePath().normalize();
        if (cwd.getFileName() != null && cwd.getFileName().toString().equals("Generator")) {
            return cwd.getParent();
        }
        return cwd;
    }

    private static void writeCase(Path inDir, Path outDir, int id, int n, int[] us, int[] vs, long[] ws) throws IOException {
        int m = us.length;
        String nameIn = String.format("input%02d.txt", id);
        String nameOut = String.format("output%02d.txt", id);

        try (BufferedWriter bw = Files.newBufferedWriter(inDir.resolve(nameIn), StandardCharsets.UTF_8)) {
            bw.write(n + " " + m);
            bw.newLine();
            for (int i = 0; i < m; i++) {
                bw.write(us[i] + " " + vs[i] + " " + ws[i]);
                bw.newLine();
            }
        }

        long ans = solve(n, m, us, vs, ws);
        try (BufferedWriter bw = Files.newBufferedWriter(outDir.resolve(nameOut), StandardCharsets.UTF_8)) {
            bw.write(Long.toString(ans));
            bw.newLine();
        }
    }

    public static void main(String[] args) throws Exception {
        Path base = resolveBaseDir();
        Path inDir = base.resolve("Testcases").resolve("Input");
        Path outDir = base.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(20260024L);

        // 00..02: Exact PDF samples
        writeCase(inDir, outDir, 0, 5,
                new int[]{1, 1, 2, 2, 3, 4},
                new int[]{2, 3, 3, 4, 5, 5},
                new long[]{2, 4, 1, 7, 3, 1});
        writeCase(inDir, outDir, 1, 3, new int[]{1}, new int[]{2}, new long[]{5});
        writeCase(inDir, outDir, 2, 1, new int[]{}, new int[]{}, new long[]{});

        // 03..19: Edge/base cases
        writeCase(inDir, outDir, 3, 1, new int[]{1, 1}, new int[]{1, 1}, new long[]{10, MAX_W});
        writeCase(inDir, outDir, 4, 2, new int[]{}, new int[]{}, new long[]{});
        writeCase(inDir, outDir, 5, 2, new int[]{1}, new int[]{2}, new long[]{MAX_W});
        writeCase(inDir, outDir, 6, 2, new int[]{1, 1, 2}, new int[]{2, 2, 1}, new long[]{100, 5, 20});
        writeCase(inDir, outDir, 7, 4, new int[]{1, 2, 3}, new int[]{2, 3, 4}, new long[]{MAX_W, MAX_W, MAX_W});
        writeCase(inDir, outDir, 8, 4, new int[]{1, 2, 3, 4}, new int[]{1, 3, 4, 2}, new long[]{5, 10, 10, 10});
        writeCase(inDir, outDir, 9, 5, new int[]{1, 2, 3, 4, 1}, new int[]{2, 3, 4, 5, 5}, new long[]{1, 1, 1, 1, 10});
        writeCase(inDir, outDir, 10, 5, new int[]{1, 2, 4, 5}, new int[]{2, 3, 5, 4}, new long[]{1, 2, 3, 4});
        writeCase(inDir, outDir, 11, 6, new int[]{1, 1, 2, 3, 4, 5}, new int[]{2, 6, 3, 4, 5, 6}, new long[]{1, 100, 1, 1, 1, 1});
        writeCase(inDir, outDir, 12, 6, new int[]{6, 5, 4, 3, 2}, new int[]{5, 4, 3, 2, 1}, new long[]{10, 20, 30, 40, 50});
        writeCase(inDir, outDir, 13, 3, new int[]{1, 2, 1, 2}, new int[]{2, 3, 3, 3}, new long[]{MAX_W, MAX_W, MAX_W, MAX_W});
        writeCase(inDir, outDir, 14, 7, new int[]{1, 2, 3, 1, 4, 5, 6}, new int[]{2, 3, 7, 4, 5, 6, 7}, new long[]{10, 10, 10, 5, 5, 5, 20});
        writeCase(inDir, outDir, 15, 10, new int[]{1, 2, 3, 4, 5}, new int[]{2, 3, 4, 5, 1}, new long[]{1, 2, 3, 4, 5});
        writeCase(inDir, outDir, 16, 4, new int[]{1, 1, 2, 3, 2}, new int[]{2, 3, 4, 4, 3}, new long[]{100, 1, 1, 100, 1});
        writeCase(inDir, outDir, 17, 5, new int[]{1, 2, 3, 4, 1}, new int[]{2, 3, 4, 5, 5}, new long[]{MAX_W, MAX_W, MAX_W, MAX_W, MAX_W});
        writeCase(inDir, outDir, 18, 8, new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{8, 8, 8, 8, 8, 8, 8}, new long[]{7, 6, 5, 4, 3, 2, 1});
        writeCase(inDir, outDir, 19, 6, new int[]{1, 2, 2, 3, 4, 5, 5}, new int[]{2, 3, 4, 6, 6, 6, 1}, new long[]{10, 20, 5, 15, 30, 2, 100});

        // 20..69: Mid-range random stress cases
        for (int t = 20; t <= 69; t++) {
            int n = 50 + rng.nextInt(4_951);
            int m = (t % 10 == 0) ? 0 : (n + rng.nextInt(Math.min(20_000, n * 4)));
            int[] us = new int[m];
            int[] vs = new int[m];
            long[] ws = new long[m];

            if (t % 5 == 1 && m >= n - 1) {
                // Guarantee connected path + random chords
                for (int i = 0; i < n - 1; i++) {
                    us[i] = i + 1;
                    vs[i] = i + 2;
                    ws[i] = 1L + rng.nextInt(1_000_000_000);
                }
                for (int i = n - 1; i < m; i++) {
                    us[i] = 1 + rng.nextInt(n);
                    vs[i] = 1 + rng.nextInt(n);
                    ws[i] = 1L + rng.nextInt(1_000_000_000);
                }
            } else if (t % 5 == 2) {
                // Two disconnected components (1..n/2 and n/2+1..n)
                int split = n / 2;
                for (int i = 0; i < m; i++) {
                    if (rng.nextBoolean()) {
                        us[i] = 1 + rng.nextInt(split);
                        vs[i] = 1 + rng.nextInt(split);
                    } else {
                        us[i] = split + 1 + rng.nextInt(n - split);
                        vs[i] = split + 1 + rng.nextInt(n - split);
                    }
                    ws[i] = 1L + rng.nextInt(10_000);
                }
            } else {
                for (int i = 0; i < m; i++) {
                    us[i] = 1 + rng.nextInt(n);
                    vs[i] = 1 + rng.nextInt(n);
                    ws[i] = 1L + rng.nextInt(1_000_000_000);
                }
            }
            writeCase(inDir, outDir, t, n, us, vs, ws);
        }

        // 70..99: Pathological worst-case & max-constraint stress cases
        for (int t = 70; t <= 99; t++) {
            int n = (t >= 90 || t % 3 == 0) ? MAX_N : (70_000 + rng.nextInt(30_001));
            int m = (t >= 90 || t % 3 == 0) ? MAX_M : (150_000 + rng.nextInt(50_001));
            int[] us = new int[m];
            int[] vs = new int[m];
            long[] ws = new long[m];

            if (t == 70 || t == 95) {
                // Long chain of max weights -> tests 64-bit path sum ~ 10^14
                m = n - 1;
                us = new int[m];
                vs = new int[m];
                ws = new long[m];
                for (int i = 0; i < m; i++) {
                    us[i] = i + 1;
                    vs[i] = i + 2;
                    ws[i] = MAX_W;
                }
            } else if (t == 71 || t == 96) {
                // Star + dense relaxations (anti-naive Dijkstra re-insertions)
                int idx = 0;
                for (int v = 2; v <= n && idx < m; v++) {
                    us[idx] = 1;
                    vs[idx] = v;
                    ws[idx] = MAX_W - v;
                    idx++;
                }
                for (int v = 2; v < n && idx < m; v++) {
                    us[idx] = v;
                    vs[idx] = v + 1;
                    ws[idx] = 1L;
                    idx++;
                }
                while (idx < m) {
                    us[idx] = 1 + rng.nextInt(n);
                    vs[idx] = 1 + rng.nextInt(n);
                    ws[idx] = 1L + rng.nextInt(1_000_000_000);
                    idx++;
                }
            } else if (t == 72 || t == 97) {
                // All edges between 1 and 2 except N isolated -> unreachable (-1) at max M
                for (int i = 0; i < m; i++) {
                    us[i] = 1 + rng.nextInt(n - 1);
                    vs[i] = 1 + rng.nextInt(n - 1);
                    ws[i] = 1L + rng.nextInt(1_000_000_000);
                }
            } else if (t == 73 || t == 98) {
                // Grid-like layered graph at max N, M
                int idx = 0;
                for (int i = 1; i < n && idx < m; i++) {
                    us[idx] = i;
                    vs[idx] = i + 1;
                    ws[idx] = 1L + rng.nextInt(1_000_000);
                    idx++;
                }
                while (idx < m) {
                    int u = 1 + rng.nextInt(n - 1);
                    int jump = 1 + rng.nextInt(Math.min(50, n - u));
                    us[idx] = u;
                    vs[idx] = u + jump;
                    ws[idx] = 1L + rng.nextInt(1_000_000_000);
                    idx++;
                }
            } else {
                // Random sparse/dense mix at max scale with guaranteed spine
                int idx = 0;
                for (int i = 1; i < n && idx < m; i++) {
                    us[idx] = i;
                    vs[idx] = i + 1;
                    ws[idx] = 500_000_000L + rng.nextInt(500_000_001);
                    idx++;
                }
                while (idx < m) {
                    us[idx] = 1 + rng.nextInt(n);
                    vs[idx] = 1 + rng.nextInt(n);
                    ws[idx] = 1L + rng.nextInt(1_000_000_000);
                    idx++;
                }
            }
            writeCase(inDir, outDir, t, n, us, vs, ws);
        }
    }
}
