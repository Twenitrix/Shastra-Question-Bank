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

    private static final int MAX_P = 1_000_000;

    public static long solveWQS(long k, int[] prices) {
        if (k <= 0 || prices.length <= 1) return 0;
        long[] zeroRes = solveWithPenalty(prices, 0);
        if (zeroRes[1] <= k) return zeroRes[0];

        long lo = 0, hi = 0;
        for (int p : prices) if (p > hi) hi = p;
        while (lo < hi) {
            long mid = lo + (hi - lo + 1) / 2;
            if (solveWithPenalty(prices, mid)[1] >= k) lo = mid;
            else hi = mid - 1;
        }
        long[] res = solveWithPenalty(prices, lo);
        return res[0] + lo * k;
    }

    private static long[] solveWithPenalty(int[] prices, long lambda) {
        long cash = 0, cashCnt = 0;
        long hold = -prices[0], holdCnt = 0;
        for (int i = 1; i < prices.length; i++) {
            int p = prices[i];
            long sellProfit = hold + p - lambda;
            long sellCnt = holdCnt + 1;
            long nextCash = cash, nextCashCnt = cashCnt;
            if (sellProfit > nextCash || (sellProfit == nextCash && sellCnt > nextCashCnt)) {
                nextCash = sellProfit;
                nextCashCnt = sellCnt;
            }
            long buyProfit = cash - p;
            long buyCnt = cashCnt;
            if (buyProfit > hold || (buyProfit == hold && buyCnt > holdCnt)) {
                hold = buyProfit;
                holdCnt = buyCnt;
            }
            cash = nextCash;
            cashCnt = nextCashCnt;
        }
        return new long[]{cash, cashCnt};
    }

    public static long solveClassicDP(long kLong, int[] prices) {
        int n = prices.length;
        if (kLong <= 0 || n <= 1) return 0;
        if (kLong >= n / 2) {
            long profit = 0;
            for (int i = 1; i < n; i++) {
                if (prices[i] > prices[i - 1]) profit += prices[i] - prices[i - 1];
            }
            return profit;
        }
        int k = (int) kLong;
        long[] buy = new long[k + 1];
        long[] sell = new long[k + 1];
        Arrays.fill(buy, Long.MIN_VALUE / 4);
        for (int p : prices) {
            for (int t = 1; t <= k; t++) {
                buy[t] = Math.max(buy[t], sell[t - 1] - p);
                sell[t] = Math.max(sell[t], buy[t] + p);
            }
        }
        return sell[k];
    }

    private static void validate(int idx, long k, int[] prices) {
        if (k < 0 || k > 1_000_000_000L || prices.length < 1 || prices.length > 100_000) {
            throw new IllegalStateException("Bad K/N at " + idx);
        }
        for (int p : prices) {
            if (p < 0 || p > MAX_P) throw new IllegalStateException("Bad Pi at " + idx);
        }
    }

    private static void emit(File inDir, File outDir, int idx, long k, int[] prices) throws IOException {
        validate(idx, k, prices);
        long ans1 = solveWQS(k, prices);
        if (k >= prices.length / 2 || (long) prices.length * Math.min(k, prices.length) <= 4_000_000L) {
            long ans2 = solveClassicDP(k, prices);
            if (ans1 != ans2) {
                throw new IllegalStateException("Mismatch at " + idx + ": wqs=" + ans1 + ", dp=" + ans2);
            }
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(k + " " + prices.length);
            bw.newLine();
            for (int i = 0; i < prices.length; i++) {
                if (i > 0) bw.write(' ');
                bw.write(Integer.toString(prices[i]));
            }
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Long.toString(ans1));
            bw.newLine();
        }
    }

    private static int[] randArray(Random rand, int n, int maxP) {
        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = rand.nextInt(maxP + 1);
        return p;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Stock Trading with K Transactions/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121819L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, 2, new int[]{3, 3, 5, 0, 0, 3, 1, 4});
        emit(inDir, outDir, idx++, 1, new int[]{3, 2, 1});
        emit(inDir, outDir, idx++, 100, new int[]{1, 5, 2, 8, 3});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, 0, new int[]{1, 100});
        emit(inDir, outDir, idx++, 5, new int[]{10});
        emit(inDir, outDir, idx++, 1, new int[]{1, 2});
        emit(inDir, outDir, idx++, 1, new int[]{2, 1});
        emit(inDir, outDir, idx++, 1000000000L, new int[]{0, MAX_P, 0, MAX_P});
        emit(inDir, outDir, idx++, 1, new int[]{1, 3, 2, 8, 4, 9});
        emit(inDir, outDir, idx++, 2, new int[]{2, 4, 1});
        emit(inDir, outDir, idx++, 2, new int[]{1, 2, 4, 2, 5, 7, 2, 4, 9, 0}); // classic ties!
        emit(inDir, outDir, idx++, 3, new int[]{5, 5, 5, 5, 5});
        emit(inDir, outDir, idx++, 2, new int[]{1, 4, 2, 5, 3, 6, 4, 7}); // equal-profit tie test
        emit(inDir, outDir, idx++, 1, new int[]{0, MAX_P});
        emit(inDir, outDir, idx++, 3, new int[]{10, 22, 5, 75, 65, 80});
        emit(inDir, outDir, idx++, 2, new int[]{100, 180, 260, 310, 40, 535, 695});

        // 16 - 54: Small & Medium (N = 10 to 2,000, all cross-checked against O(NK) DP)
        for (int i = 0; i < 39; i++) {
            int n = 10 + i * 50;
            long k = (i % 6 == 0) ? 0 : ((i % 6 == 1) ? 1 : ((i % 6 == 2) ? 1_000_000_000L : 1 + rand.nextInt(Math.max(1, n / 2))));
            int maxP = (i % 4 == 0) ? 20 : MAX_P;
            emit(inDir, outDir, idx++, k, randArray(rand, n, maxP));
        }

        // 55 - 89: Large (N = 5,000 to 90,000, including mid-range K that defeats O(NK)!)
        for (int i = 0; i < 35; i++) {
            int n = 5000 + i * 2400;
            long k;
            if (i % 5 == 0) k = 1;
            else if (i % 5 == 1) k = 1_000_000_000L;
            else if (i % 5 == 2) k = n / 4; // defeats O(NK)!
            else if (i % 5 == 3) k = n / 8;
            else k = 50;
            emit(inDir, outDir, idx++, k, randArray(rand, n, MAX_P));
        }

        // 90 - 99: Max Constraint Stress Cases (N = 100,000, K up to 10^9)
        // 90: Alternating 0 and 10^6, K = 50,000 -> 50,000 * 10^6 = 50,000,000,000 (64-bit long test!)
        {
            int[] p = new int[100_000];
            for (int i = 0; i < 100_000; i++) p[i] = (i % 2 == 0) ? 0 : MAX_P;
            emit(inDir, outDir, idx++, 50_000, p);
        }
        // 91: Alternating 0 and 10^6, K = 25,000 -> 25,000,000,000 (defeats O(NK)!)
        {
            int[] p = new int[100_000];
            for (int i = 0; i < 100_000; i++) p[i] = (i % 2 == 0) ? 0 : MAX_P;
            emit(inDir, outDir, idx++, 25_000, p);
        }
        // 92: N=100,000, K = 10^9
        emit(inDir, outDir, idx++, 1_000_000_000L, randArray(rand, 100_000, MAX_P));
        // 93: N=100,000, K = 0 -> 0
        emit(inDir, outDir, idx++, 0, randArray(rand, 100_000, MAX_P));
        // 94: N=100,000 strictly decreasing, K = 1000 -> 0
        {
            int[] p = new int[100_000];
            for (int i = 0; i < 100_000; i++) p[i] = MAX_P - i * 10;
            emit(inDir, outDir, idx++, 1000, p);
        }
        // 95: N=100,000 strictly increasing, K = 1 -> MAX_P
        {
            int[] p = new int[100_000];
            for (int i = 0; i < 100_000; i++) p[i] = i * 10;
            emit(inDir, outDir, idx++, 1, p);
        }
        // 96 - 99: N=100,000 random with large/mid K (10000, 20000, 30000, 40000)
        long[] ks = {10_000, 20_000, 30_000, 40_000};
        for (long k : ks) {
            emit(inDir, outDir, idx++, k, randArray(rand, 100_000, MAX_P));
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
