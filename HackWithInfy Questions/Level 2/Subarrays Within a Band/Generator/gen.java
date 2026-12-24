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

    public static long solveMergeSort(int[] nums, long lo, long hi) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        long[] temp = new long[n + 1];
        return sortAndCount(prefix, temp, 0, n, lo, hi);
    }

    private static long sortAndCount(long[] prefix, long[] temp, int left, int right, long lo, long hi) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        long count = sortAndCount(prefix, temp, left, mid, lo, hi)
                   + sortAndCount(prefix, temp, mid + 1, right, lo, hi);
        int loPtr = mid + 1, hiPtr = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (loPtr <= right && prefix[loPtr] - prefix[i] < lo) loPtr++;
            while (hiPtr <= right && prefix[hiPtr] - prefix[i] <= hi) hiPtr++;
            count += (hiPtr - loPtr);
        }
        int p1 = left, p2 = mid + 1, idx = left;
        while (p1 <= mid && p2 <= right) temp[idx++] = (prefix[p1] <= prefix[p2]) ? prefix[p1++] : prefix[p2++];
        while (p1 <= mid) temp[idx++] = prefix[p1++];
        while (p2 <= right) temp[idx++] = prefix[p2++];
        System.arraycopy(temp, left, prefix, left, right - left + 1);
        return count;
    }

    public static long solveBIT(int[] nums, long lo, long hi) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) prefix[i + 1] = prefix[i] + nums[i];
        long[] sorted = prefix.clone();
        Arrays.sort(sorted);
        int u = 0;
        for (int i = 0; i <= n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[u++] = sorted[i];
        }
        int[] bit = new int[u + 1];
        long ans = 0;
        for (long p : prefix) {
            // Find count of previous prefixes q in [p - hi, p - lo]
            int rightIdx = upperBound(sorted, u, p - lo);     // 1-indexed count <= p - lo
            int leftIdx = lowerBound(sorted, u, p - hi);      // 1-indexed count < p - hi
            ans += query(bit, rightIdx) - query(bit, leftIdx);
            int rank = Arrays.binarySearch(sorted, 0, u, p) + 1;
            for (int idx = rank; idx <= u; idx += idx & -idx) bit[idx]++;
        }
        return ans;
    }

    private static int lowerBound(long[] arr, int len, long target) {
        int l = 0, r = len;
        while (l < r) {
            int m = (l + r) >>> 1;
            if (arr[m] < target) l = m + 1;
            else r = m;
        }
        return l;
    }

    private static int upperBound(long[] arr, int len, long target) {
        int l = 0, r = len;
        while (l < r) {
            int m = (l + r) >>> 1;
            if (arr[m] <= target) l = m + 1;
            else r = m;
        }
        return l;
    }

    private static int query(int[] bit, int idx) {
        int s = 0;
        for (; idx > 0; idx -= idx & -idx) s += bit[idx];
        return s;
    }

    private static void validate(int idx, int[] nums, long lo, long hi) {
        if (nums.length < 1 || nums.length > 100_000) throw new IllegalStateException("Bad N at " + idx);
        for (int v : nums) {
            if (Math.abs(v) > 10_000) throw new IllegalStateException("Bad Ai at " + idx);
        }
        if (lo > hi || Math.abs(lo) > Math.abs(hi) || Math.abs(hi) > 1_000_000_000L) {
            throw new IllegalStateException("Bad LO/HI at " + idx + ": " + lo + " " + hi);
        }
    }

    private static void emit(File inDir, File outDir, int idx, int[] nums, long lo, long hi) throws IOException {
        validate(idx, nums, lo, hi);
        long ans1 = solveMergeSort(nums, lo, hi);
        long ans2 = solveBIT(nums, lo, hi);
        if (ans1 != ans2) {
            throw new IllegalStateException("Mismatch at " + idx + ": ms=" + ans1 + ", bit=" + ans2);
        }

        String idxStr = String.format("%02d", idx);
        try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                new BufferedOutputStream(new FileOutputStream(new File(inDir, "input" + idxStr + ".txt")), 1 << 16),
                StandardCharsets.UTF_8), 1 << 16)) {
            bw.write(nums.length + " " + lo + " " + hi);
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
            bw.write(Long.toString(ans1));
            bw.newLine();
        }
    }

    private static int[] randArray(Random rand, int n, int minV, int maxV) {
        int[] a = new int[n];
        int span = maxV - minV + 1;
        for (int i = 0; i < n; i++) a[i] = minV + rand.nextInt(span);
        return a;
    }

    public static void main(String[] args) throws IOException {
        String baseDir = "C:/Users/Kazi/.gemini/antigravity/scratch/Subarrays Within a Band/Testcases";
        File inDir = new File(baseDir + "/Input");
        File outDir = new File(baseDir + "/Output");
        inDir.mkdirs();
        outDir.mkdirs();

        Random rand = new Random(2026121810L);
        int idx = 0;

        // 00 - 02: Snapshot Samples
        emit(inDir, outDir, idx++, new int[]{-2, 5, -1}, -2, 2);
        emit(inDir, outDir, idx++, new int[]{0}, 0, 0);
        emit(inDir, outDir, idx++, new int[]{1, 2, 3, 4}, 3, 5);

        // 03 - 15: Edge Cases
        emit(inDir, outDir, idx++, new int[]{5}, 5, 5);
        emit(inDir, outDir, idx++, new int[]{5}, 0, 4);
        emit(inDir, outDir, idx++, new int[]{-10000}, -10000, 10000);
        emit(inDir, outDir, idx++, new int[]{0, 0, 0, 0}, 0, 0); // 10
        emit(inDir, outDir, idx++, new int[]{-1, 1, -1, 1, -1}, 0, 0);
        emit(inDir, outDir, idx++, new int[]{10000, -10000, 10000, -10000}, 0, 10000);
        emit(inDir, outDir, idx++, new int[]{1, -2, 3, -4, 5, -6}, -5, 5);
        emit(inDir, outDir, idx++, new int[]{10, 20, 30}, 100, 200);
        emit(inDir, outDir, idx++, new int[]{-10, -20, -30}, -50, 50);
        emit(inDir, outDir, idx++, new int[]{10000, 10000, 10000}, 20000, 30000);
        emit(inDir, outDir, idx++, new int[]{-10000, -10000, -10000}, -30000, 30000);
        emit(inDir, outDir, idx++, new int[]{2, -2, 2, -2, 2}, -2, 2);
        emit(inDir, outDir, idx++, new int[]{1, 2, 3, 4, 5}, 15, 15);

        // 16 - 54: Small & Medium (N = 20 to 10,000)
        for (int i = 0; i < 39; i++) {
            int n = 20 + i * 255;
            int[] a = (i % 4 == 0) ? randArray(rand, n, -10, 10) : randArray(rand, n, -10000, 10000);
            long hi = (i % 5 == 0) ? 0 : (1000L + rand.nextInt(500000));
            long lo = (i % 3 == 0) ? -hi : (i % 3 == 1 ? 0 : rand.nextInt((int) Math.min(hi + 1, 10000)));
            emit(inDir, outDir, idx++, a, lo, hi);
        }

        // 55 - 89: Large (N = 15,000 to 90,000)
        for (int i = 0; i < 35; i++) {
            int n = 15000 + i * 2150;
            int[] a = (i % 3 == 0) ? randArray(rand, n, -100, 100) : randArray(rand, n, -10000, 10000);
            long hi = (i % 4 == 0) ? 50000L : 5_000_000L;
            long lo = (i % 2 == 0) ? -hi : -(hi / 2);
            emit(inDir, outDir, idx++, a, lo, hi);
        }

        // 90 - 99: Max Constraint Stress Cases (N = 100,000)
        // 90: All 0s, [0, 0] -> N*(N+1)/2 = 5,000,050,000 (64-bit long test!)
        emit(inDir, outDir, idx++, new int[100_000], 0, 0);
        // 91: All +10000, [-10^9, 10^9] -> 5,000,050,000 (max prefix sum 10^9)
        emit(inDir, outDir, idx++, randArray(rand, 100_000, 10000, 10000), -1_000_000_000L, 1_000_000_000L);
        // 92: All -10000, [-10^9, 10^9] -> 5,000,050,000 (min prefix sum -10^9)
        emit(inDir, outDir, idx++, randArray(rand, 100_000, -10000, -10000), -1_000_000_000L, 1_000_000_000L);
        // 93: Alternating +10000 / -10000, [0, 0]
        {
            int[] a = new int[100_000];
            for (int i = 0; i < 100_000; i++) a[i] = (i % 2 == 0) ? 10000 : -10000;
            emit(inDir, outDir, idx++, a, 0, 0);
        }
        // 94: Alternating +10000 / -10000, [-10000, 10000]
        {
            int[] a = new int[100_000];
            for (int i = 0; i < 100_000; i++) a[i] = (i % 2 == 0) ? 10000 : -10000;
            emit(inDir, outDir, idx++, a, -10000, 10000);
        }
        // 95 - 99: N = 100,000 random distributions with tight & wide bands
        long[][] bands = {
            {-50000, 50000},
            {0, 100000},
            {-1000000, 1000000},
            {-1, 1},
            {-1_000_000_000L, 1_000_000_000L}
        };
        for (int i = 0; i < 5; i++) {
            emit(inDir, outDir, idx++, randArray(rand, 100_000, -10000, 10000), bands[i][0], bands[i][1]);
        }

        if (idx != 100) throw new IllegalStateException("Expected 100 cases, got " + idx);
        System.out.println("All 100 test cases generated and dual-verified successfully.");
    }
}
