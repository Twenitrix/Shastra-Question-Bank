# Editorial: Budget-Capped Block of Cells

## 1. Problem Overview

Given an $N \times M$ integer grid ($1 \le N, M \le 100$, $|\text{value}| \le 10^4$) and a limit `K` ($|K| \le 10^9$), find the maximum sum of any non-empty rectangular submatrix whose total sum is $\le K$.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Enumerate All Submatrices)
- **Idea:** Precompute 2D prefix sums in $\mathcal{O}(NM)$ and iterate over all $0 \le r_1 \le r_2 < N$ and $0 \le c_1 \le c_2 < M$.
- **Why it isn't ideal:** Takes $\mathcal{O}(N^2 M^2)$ ($pprox 2.5 \times 10^7$ iterations for $100 \times 100$), and does not exploit 1D ordered prefix structure.

### Approach 2: 2D-to-1D Compression + Kadane Fast-Path + `TreeSet` (Optimal)
- **Key Observation:** Fix row boundaries `(r1, r2)` (transposing conceptually if $N > M$ so the pair loop runs on the smaller dimension). Accumulate column sums into a 1D array `sum[c]`. Every submatrix spanning rows `r1..r2` corresponds to a contiguous 1D subarray of `sum[]`.
- **1D Subarray Sum $\le K$:** Using running prefix sum `prefix`, a subarray ending at column `c` with prior prefix `prev` satisfies `prefix - prev <= K`, equivalently `prev >= prefix - K`. Minimizing `prev` maximizes `prefix - prev`, which `TreeSet.ceiling(prefix - K)` answers in $\mathcal{O}(\log \max(N, M))$.
- **Kadane's Fast-Path:** Before allocating/populating the `TreeSet`, compute the unconstrained max subarray sum `kadaneMax` in $\mathcal{O}(\max(N, M))$. If `kadaneMax <= K`, it is already the optimal answer for `(r1, r2)`, skipping all `TreeSet` operations!

---

## 3. Algorithm

1. Choose `rows = min(N, M)` and `cols = max(N, M)` by indexing transposed when `N > M`.
2. Initialize `best = Long.MIN_VALUE`.
3. For `r1 = 0` to `rows - 1`:
   - Zero `long[] sum = new long[cols]`.
   - For `r2 = r1` to `rows - 1`:
     - Update `sum[c]` and track `kadaneMax`.
     - If `kadaneMax <= K`: update `best = Math.max(best, kadaneMax)`, return `K` if `best == K`, and `continue`.
     - Else scan `TreeSet<Long>` seeded with `0L`: query `ceiling(prefix - K)`, update `best`, and insert `prefix`.
4. Return `best`.

---

## 4. Dry Run (`Example 2: [[-5, 2], [3, -4]], K = -1`)

- `r1 = 0, r2 = 0`: `sum = [-5, 2]`, `kadaneMax = 2 > -1`. `TreeSet` queries `-5` (`-5 - 0 = -5`) and `-3` (`-3 - 0 = -3`) $\implies$ `best = -3`.
- `r1 = 0, r2 = 1`: `sum = [-2, -2]`, `kadaneMax = -2 <= -1` $\implies$ `best = -2`.
- `r1 = 1, r2 = 1`: `sum = [3, -4]`, `kadaneMax = 3 > -1`. `TreeSet`: `prefix = 3` (`ceiling(4) = null`); `prefix = -1` (`ceiling(0) = 0` $\implies -1 - 0 = -1 == K$) $\implies$ early return `-1`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(\min(N, M)^2 \cdot \max(N, M) \log \max(N, M))$, heavily pruned by Kadane's fast-path and early termination on `best == K`.
- **Space Complexity:** $\mathcal{O}(\max(N, M))$ auxiliary space beyond the input grid.

---

## 6. Edge Cases

1. **All-Negative Grid / Negative `K`:** Initializing `best = Long.MIN_VALUE` guarantees negative answers like `-1` are never clobbered by `0`.
2. **Rectangular Skewed Grids (`1 x 100` vs `100 x 1`):** Transposing makes the outer loop $\mathcal{O}(1^2)$.
3. **64-bit Arithmetic:** Computing `prefix - k` in `long` prevents overflow when $|K| \le 10^9$.

---

## 7. Java Implementation

```java
import java.util.TreeSet;

class Solution {
    public long maxSumSubmatrix(int[][] grid, long k) {
        int n = grid.length;
        int m = grid[0].length;
        boolean transpose = n > m;
        int rows = transpose ? m : n;
        int cols = transpose ? n : m;

        long best = Long.MIN_VALUE;

        for (int r1 = 0; r1 < rows; r1++) {
            long[] sum = new long[cols];
            for (int r2 = r1; r2 < rows; r2++) {
                long kadaneCur = 0;
                long kadaneMax = Long.MIN_VALUE;
                for (int c = 0; c < cols; c++) {
                    sum[c] += transpose ? grid[c][r2] : grid[r2][c];
                    kadaneCur = Math.max(sum[c], kadaneCur + sum[c]);
                    kadaneMax = Math.max(kadaneMax, kadaneCur);
                }

                if (kadaneMax <= k) {
                    best = Math.max(best, kadaneMax);
                    if (best == k) return k;
                    continue;
                }

                TreeSet<Long> prefixes = new TreeSet<>();
                prefixes.add(0L);
                long prefix = 0;
                for (int c = 0; c < cols; c++) {
                    prefix += sum[c];
                    Long ceiling = prefixes.ceiling(prefix - k);
                    if (ceiling != null) {
                        best = Math.max(best, prefix - ceiling);
                        if (best == k) return k;
                    }
                    prefixes.add(prefix);
                }
            }
        }

        return best;
    }
}
```
