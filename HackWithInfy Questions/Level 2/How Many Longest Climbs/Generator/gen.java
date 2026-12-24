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

    private static final int MOD = 1_000_000_007;

    public static int solveFenwick(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int k = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[k++] = sorted[i];
        }

        int[] bitLen = new int[k + 1];
        int[] bitCnt = new int[k + 1];

        for (int x : nums) {
            int r = Arrays.binarySearch(sorted, 0, k, x) + 1;
            int bestLen = 0, bestCnt = 0;
            for (int idx = r - 1; idx > 0; idx -= idx & -idx) {
                if (bitLen[idx] > bestLen) {
                    bestLen = bitLen[idx];
                    bestCnt = bitCnt[idx];
                } else if (bitLen[idx] == bestLen && bitLen[idx] > 0) {
                    bestCnt = (bestCnt + bitCnt[idx]) % MOD;
                }
            }
            int curLen = bestLen + 1;
            int curCnt = (bestLen == 0) ? 1 : bestCnt;
            for (int idx = r; idx <= k; idx += idx & -idx) {
                if (curLen > bitLen[idx]) {
                    bitLen[idx] = curLen;
                    bitCnt[idx] = curCnt;
                } else if (curLen == bitLen[idx]) {
                    bitCnt[idx] = (bitCnt[idx] + curCnt) % MOD;
                }
            }
        }

        int maxLen = 0, totalCnt = 0;
        for (int idx = k; idx > 0; idx -= idx & -idx) {
            if (bitLen[idx] > maxLen) {
                maxLen = bitLen[idx];
                totalCnt = bitCnt[idx];
            } else if (bitLen[idx] == maxLen && bitLen[idx] > 0) {
                totalCnt = (totalCnt + bitCnt[idx]) % MOD;
            }
        }
        return totalCnt;
    }

    public static int solveQuadratic(int[] nums) {
        int n = nums.length;
        int[] len = new int[n];
        int[] cnt = new int[n];
        Arrays.fill(len, 1);
        Arrays.fill(cnt, 1);
        int maxLen = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    if (len[j] + 1 > len[i]) {
                        len[i] = len[j] + 1;
                        cnt[i] = cnt[j];
                    } else if (len[j] + 1 == len[i]) {
                        cnt[i] = (cnt[i] + cnt[j]) % MOD;
                    }
                }
            }
            if (len[i] > maxLen) maxLen = len[i];
        }
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (len[i] == maxLen) ans = (ans + cnt[i]) % MOD;
        }
        return ans;
    }

    private static void validate(int idx, int[] nums) {
        if (nums.length < 1 || nums.length > 50_000) throw new IllegalStateException("Bad N at " + idx);
        for (int v : nums) {
            if (v < 1 || v > 1_000_000_000) throw new IllegalStateException("Bad Ai at " + idx + ": " + v);
        }
    }

    private static void emit(File inDir, File outDir, int idx, int[] nums) throws IOException {
        validate(idx, nums);
        int ans = solveFenwick(nums);
        if (nums.length <= 2500) {
            int ans2 = solveQuadratic(nums);
            if (ans != ans2) {
                throw new IllegalStateException("Mismatch at " + idx + ": bit=" + ans + ", dp=" + ans2);
            }
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(Integer.toString(nums.length));
            bw.newLine();
            for (int i = 0; i < nums.length; i++) {
                if (i > 0) bw.write(' ');
                bw.write(Integer.toString(nums[i]));
            }
            bw.newLine();
        }
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(outDir, "output" + idxStr + ".txt"))),
                StandardCharsets.UTF_8))) {
            bw.write(Integer.toString(ans));
            bw.newLine();
        }
    }

    private static int[] randArray(Random rand, int n, int maxVal) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = 1 + rand.nextInt(maxVal);
        return a;
    }

    private static int[] diamondPairs(int pairs) {
        // 2*pairs elements: (1,2), (3,4)... swapped in pairs => 2^pairs longest climbs!
        int[] a = new int[pairs * 2];
        for (int i = 0; i < pairs; i++) {
            a[2 * i] = 2 * i + 2;
            a[2 * i + 1] = 2 * i + 1;
        }
        return a;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/How Many Longest Climbs/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121807L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new int[]{1, 3, 5, 4, 7});
        emit(inDir, outDir, idx++, new int[]{2, 2, 2, 2, 2});
        emit(inDir, outDir, idx++, new int[]{9});

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, new int[]{1000000000});
        emit(inDir, outDir, idx++, new int[]{1, 2});
        emit(inDir, outDir, idx++, new int[]{2, 1});
        emit(inDir, outDir, idx++, new int[]{1, 2, 3, 4, 5});
        emit(inDir, outDir, idx++, new int[]{5, 4, 3, 2, 1});
        emit(inDir, outDir, idx++, new int[]{1, 1, 2, 2, 3, 3});
        emit(inDir, outDir, idx++, new int[]{10, 9, 2, 5, 3, 7, 101, 18});
        emit(inDir, outDir, idx++, new int[]{1, 2, 4, 3, 5, 4, 7, 2});
        emit(inDir, outDir, idx++, diamondPairs(5));   // 2^5 = 32 ways
        emit(inDir, outDir, idx++, diamondPairs(20));  // 2^20 = 1048576 ways
        emit(inDir, outDir, idx++, diamondPairs(35));  // 2^35 % MOD (tests 32-bit overflow if un-modded!)
        emit(inDir, outDir, idx++, new int[]{1000000000, 999999999, 1000000000});
        emit(inDir, outDir, idx++, new int[]{3, 1, 2, 1, 2, 3});

        // 16 - 49: Small-to-Medium (N = 10 to 2,500, all cross-checked against O(N^2) DP)
        for (int i = 0; i < 34; i++) {
            int n = 10 + i * 73;
            int mode = i % 5;
            if (mode == 0) emit(inDir, outDir, idx++, randArray(rand, n, 1_000_000_000));
            else if (mode == 1) emit(inDir, outDir, idx++, randArray(rand, n, 25)); // heavy duplicates
            else if (mode == 2) emit(inDir, outDir, idx++, diamondPairs(n / 2)); // huge mod counts
            else if (mode == 3) {
                // Sawtooth blocks of size 5
                int[] a = new int[n];
                for (int j = 0; j < n; j++) a[j] = (j / 5) * 10 + (5 - (j % 5));
                emit(inDir, outDir, idx++, a);
            } else {
                // Almost sorted with random noise
                int[] a = new int[n];
                for (int j = 0; j < n; j++) a[j] = j * 10 + rand.nextInt(30) + 1;
                emit(inDir, outDir, idx++, a);
            }
        }

        // 50 - 89: Large (N = 3,000 to 45,000)
        for (int i = 0; i < 40; i++) {
            int n = 3000 + i * 1050;
            int mode = i % 4;
            if (mode == 0) emit(inDir, outDir, idx++, randArray(rand, n, 1_000_000_000));
            else if (mode == 1) emit(inDir, outDir, idx++, randArray(rand, n, 500));
            else if (mode == 2) {
                // 3-way inverted blocks -> 3^(n/3) % MOD
                int[] a = new int[n];
                for (int j = 0; j < n; j++) a[j] = (j / 3) * 10 + (3 - (j % 3));
                emit(inDir, outDir, idx++, a);
            } else {
                int[] a = new int[n];
                for (int j = 0; j < n; j++) a[j] = j + 1 + rand.nextInt(50);
                emit(inDir, outDir, idx++, a);
            }
        }

        // 90 - 99: Max Constraint Stress Cases (N = 50,000)
        // 90: Strictly increasing 1..50000 -> 1
        {
            int[] a = new int[50_000];
            for (int j = 0; j < 50_000; j++) a[j] = j + 1;
            emit(inDir, outDir, idx++, a);
        }
        // 91: Strictly decreasing 50000..1 -> 50000
        {
            int[] a = new int[50_000];
            for (int j = 0; j < 50_000; j++) a[j] = 1_000_000_000 - j;
            emit(inDir, outDir, idx++, a);
        }
        // 92: All identical 10^9 -> 50000
        {
            int[] a = new int[50_000];
            Arrays.fill(a, 1_000_000_000);
            emit(inDir, outDir, idx++, a);
        }
        // 93: 25000 diamond pairs -> 2^25000 % MOD
        emit(inDir, outDir, idx++, diamondPairs(25_000));
        // 94: Heavy blocks of 10 identical increasing steps -> 10^5000 % MOD
        {
            int[] a = new int[50_000];
            for (int j = 0; j < 50_000; j++) a[j] = (j / 10) + 1;
            emit(inDir, outDir, idx++, a);
        }
        // 95 - 99: Full-range random N = 50,000
        for (int i = 0; i < 5; i++) {
            int maxV = (i % 2 == 0) ? 1_000_000_000 : 200;
            emit(inDir, outDir, idx++, randArray(rand, 50_000, maxV));
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and verified successfully.");
    }
}
