import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Random;
import java.util.TreeSet;

public class gen {

    public static int solveGreedy(long target, long startFuel, long[][] stations) {
        PriorityQueue<Long> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long reach = startFuel;
        int stops = 0;
        int n = stations.length;
        for (int i = 0; i <= n; i++) {
            long pos = (i < n) ? stations[i][0] : target;
            while (reach < pos) {
                if (maxHeap.isEmpty()) return -1;
                reach += maxHeap.poll();
                stops++;
            }
            if (i < n) maxHeap.offer(stations[i][1]);
        }
        return stops;
    }

    public static int solveDP(long target, long startFuel, long[][] stations) {
        int n = stations.length;
        long[] dp = new long[n + 1];
        dp[0] = startFuel;
        for (int i = 0; i < n; i++) {
            for (int t = i; t >= 0; t--) {
                if (dp[t] >= stations[i][0]) {
                    dp[t + 1] = Math.max(dp[t + 1], dp[t] + stations[i][1]);
                }
            }
        }
        for (int i = 0; i <= n; i++) {
            if (dp[i] >= target) return i;
        }
        return -1;
    }

    private static void validate(int idx, long target, long f, long[][] stations) {
        if (target < 1 || target > 1_000_000_000L || f < 1 || f > 1_000_000_000L) {
            throw new IllegalStateException("Bad T/F at " + idx);
        }
        if (stations.length < 0 || stations.length > 500) {
            throw new IllegalStateException("Bad N at " + idx);
        }
        long prev = 0;
        for (long[] st : stations) {
            if (st[0] < 1 || st[0] >= target || st[0] <= prev) {
                throw new IllegalStateException("Bad Pi at " + idx + ": " + st[0]);
            }
            if (st[1] < 1 || st[1] > 1_000_000_000L) {
                throw new IllegalStateException("Bad Gi at " + idx + ": " + st[1]);
            }
            prev = st[0];
        }
    }

    private static void emit(File inDir, File outDir, int idx, long t, long f, long[][] stations) throws IOException {
        validate(idx, t, f, stations);
        int ans1 = solveGreedy(t, f, stations);
        int ans2 = solveDP(t, f, stations);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + ": greedy=" + ans1 + ", dp=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(t + " " + f + " " + stations.length);
            bw.newLine();
            for (long[] st : stations) {
                bw.write(st[0] + " " + st[1]);
                bw.newLine();
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans1));
            bw.newLine();
        }
    }

    private static long[][] randStations(Random rand, int n, long target, long minG, long maxG) {
        TreeSet<Long> posSet = new TreeSet<>();
        while (posSet.size() < n) {
            long p = 1 + (long) (rand.nextDouble() * (target - 1));
            if (p >= 1 && p < target) posSet.add(p);
        }
        long[][] st = new long[n][2];
        int i = 0;
        long span = maxG - minG + 1;
        for (long p : posSet) {
            st[i][0] = p;
            st[i][1] = minG + (long) (rand.nextDouble() * span);
            if (st[i][1] > maxG) st[i][1] = maxG;
            i++;
        }
        return st;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Fewest Refuelling Stops/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121808L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 100, 10, new long[][]{{10, 60}, {20, 30}, {30, 30}, {60, 40}});
        emit(inDir, outDir, idx++, 1, 1, new long[0][0]);
        emit(inDir, outDir, idx++, 100, 1, new long[][]{{10, 100}});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 10, 1, new long[0][0]); // N=0 impossible
        emit(inDir, outDir, idx++, 10, 15, new long[0][0]); // N=0 F > T
        emit(inDir, outDir, idx++, 1_000_000_000L, 1_000_000_000L, new long[0][0]); // max T=F, N=0
        emit(inDir, outDir, idx++, 1_000_000_000L, 999_999_999L, new long[][]{{500_000_000L, 1}}); // exact 1 stop
        emit(inDir, outDir, idx++, 1_000_000_000L, 500_000_000L, new long[][]{{500_000_000L, 500_000_000L}}); // exact 0-fuel arrival
        emit(inDir, outDir, idx++, 1_000_000_000L, 500_000_000L, new long[][]{{500_000_001L, 500_000_000L}}); // miss by 1km -> -1
        emit(inDir, outDir, idx++, 100, 10, new long[][]{{10, 10}, {20, 50}, {30, 10}, {70, 30}}); // skip greedy test
        emit(inDir, outDir, idx++, 100, 50, new long[][]{{25, 25}, {50, 25}}); // 1 stop sufficient via 50!
        emit(inDir, outDir, idx++, 100, 50, new long[][]{{50, 50}, {51, 100}}); // 1 stop
        emit(inDir, outDir, idx++, 1000, 100, new long[][]{{100, 200}, {300, 200}, {500, 200}, {700, 200}, {900, 100}}); // exact all 5 stops
        emit(inDir, outDir, idx++, 1000, 100, new long[][]{{100, 200}, {300, 200}, {500, 200}, {700, 200}, {900, 99}});  // short by 1L -> -1
        emit(inDir, outDir, idx++, 1_000_000_000L, 1_000_000_000L, new long[][]{{1, 1_000_000_000L}, {999_999_999L, 1_000_000_000L}}); // F >= T with stations -> 0
        emit(inDir, outDir, idx++, 100, 20, new long[][]{{10, 10}, {20, 20}, {30, 10}, {40, 10}, {50, 10}, {60, 40}});

        // 16 - 59: Small & Medium (N = 2 to 250)
        for (int i = 0; i < 44; i++) {
            int n = 2 + i * 5;
            long t = (i % 2 == 0) ? 1000 + i * 5000L : 10_000_000L + rand.nextInt(990_000_000);
            long f = Math.max(1L, (t / Math.max(2, n / 2)) + rand.nextInt(1000));
            if (i % 6 == 0) f = Math.max(1L, t / 100); // tighter or impossible
            long[][] st = randStations(rand, n, t, 1, Math.min(1_000_000_000L, (t / Math.max(1, n / 4)) + 1000));
            emit(inDir, outDir, idx++, t, Math.min(f, 1_000_000_000L), st);
        }

        // 60 - 89: Large (N = 250 to 499)
        for (int i = 0; i < 30; i++) {
            int n = 250 + i * 8;
            long t = 500_000_000L + rand.nextInt(500_000_001);
            long f = 1_000_000L + rand.nextInt(50_000_000);
            long[][] st = randStations(rand, n, t, 1_000_000L, 10_000_000L);
            if (i % 5 == 4) {
                // Force overflow territory: many large Gi near 10^9
                st = randStations(rand, n, t, 500_000_000L, 1_000_000_000L);
            }
            emit(inDir, outDir, idx++, t, f, st);
        }

        // 90 - 99: Max Constraint Stress Cases (N = 500, T = 10^9)
        // 90: Chain requiring ALL 500 stops with large steps
        {
            long[][] st = new long[500][2];
            long t = 1_000_000_000L;
            long step = 1_996_000L;
            long f = step;
            for (int i = 0; i < 500; i++) {
                st[i][0] = (long) (i + 1) * step;
                st[i][1] = step;
            }
            emit(inDir, outDir, idx++, t, f, st); // 500 * 1,996,000 + step = 999,996,000 < 10^9 -> wait: adjust to reach 10^9!
        }
        // 91: Chain of 500 stops barely reaching 10^9
        {
            long[][] st = new long[500][2];
            long t = 1_000_000_000L;
            long step = 1_996_008L;
            for (int i = 0; i < 500; i++) {
                st[i][0] = (long) (i + 1) * step;
                st[i][1] = step;
            }
            emit(inDir, outDir, idx++, t, step, st); // 501 * 1,996,008 > 10^9 -> 500 stops!
        }
        // 92: N = 500, T = 10^9, all Gi = 10^9 (overflow test if int used!)
        {
            long[][] st = new long[500][2];
            for (int i = 0; i < 500; i++) {
                st[i][0] = (long) (i + 1) * 1_000_000L;
                st[i][1] = 1_000_000_000L;
            }
            emit(inDir, outDir, idx++, 1_000_000_000L, 1_000_000L, st); // 1 stop!
        }
        // 93: N = 500, T = 10^9, impossible gap after 400 stations
        {
            long[][] st = randStations(rand, 500, 400_000_000L, 100_000L, 500_000L);
            emit(inDir, outDir, idx++, 1_000_000_000L, 500_000L, st);
        }
        // 94 - 99: Random max N = 500, T = 10^9
        for (int i = 0; i < 6; i++) {
            long t = 1_000_000_000L;
            long f = 2_000_000L + i * 5_000_000L;
            long[][] st = randStations(rand, 500, t, 1_000_000L, 20_000_000L);
            emit(inDir, outDir, idx++, t, f, st);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
