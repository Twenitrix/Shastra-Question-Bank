# Editorial: How Many Longest Climbs

## 1. Problem Overview

Given an integer array `A` of length $N$ ($1 \le N \le 5 \times 10^4$, $1 \le A_i \le 10^9$), count the number of distinct Longest Strictly Increasing Subsequences (LIS) modulo $10^9 + 7$.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force $\mathcal{O}(N^2)$ DP
- **Idea:** For each index `i`, scan all `j < i` with `A[j] < A[i]` to compute `len[i]` (longest LIS ending at `i`) and `cnt[i]` (sum of `cnt[j]` achieving `len[i] - 1`).
- **Why it fails:** Takes $\sim 1.25 \times 10^9$ comparisons at $N = 5 \times 10^4$, exceeding typical time limits (TLE).

### Approach 2: Coordinate Compression + Fenwick Tree over `(len, cnt)` (Optimal)
- **Key Observation:** Rather than scanning every `j < i`, we only care about previously processed elements with value strictly less than `A[i]`. If we maintain a data structure indexed by **value rank**, finding the maximum LIS length and accumulated count for all values `< A[i]` becomes a **prefix range query** `[1 .. rank(A[i]) - 1]`!
- **Monoid Merge Operation:** Combining two `(len, cnt)` summaries picks the strictly larger `len`, or sums `cnt % MOD` when lengths match. Since prefix queries in a Fenwick Tree (BIT) combine disjoint blocks monotonically, both queries and point updates take $\mathcal{O}(\log N)$.

---

## 3. Algorithm

1. Copy `A`, sort it, and deduplicate into `unique[0..k-1]`.
2. Allocate `bitLen[k + 1]` and `bitCnt[k + 1]`.
3. For each `x` in `A`:
   - Binary search `unique` for 1-indexed rank `r`.
   - Query BIT indices `r - 1` downward (`idx -= idx & -idx`) to get `(bestLen, bestCnt)`.
   - Set `curLen = bestLen + 1`, `curCnt = (bestLen == 0) ? 1 : bestCnt`.
   - Update BIT indices `r` upward (`idx += idx & -idx`) by merging `(curLen, curCnt)`.
4. Query `[1 .. k]` in BIT to collect total count achieving overall `maxLen` modulo `1000000007`.

---

## 4. Dry Run (`A = [1, 3, 5, 4, 7]`)

Sorted unique ranks: `1->1, 3->2, 4->3, 5->4, 7->5`.
- `1 (r=1)` $\to$ update `(1, 1)` at `r=1`.
- `3 (r=2)`: query `[1..1]`=`(1,1)` $\to$ update `(2, 1)` at `r=2`.
- `5 (r=4)`: query `[1..3]`=`(2,1)` $\to$ update `(3, 1)` at `r=4`.
- `4 (r=3)`: query `[1..2]`=`(2,1)` $\to$ update `(3, 1)` at `r=3`.
- `7 (r=5)`: query `[1..4]` merges `r=3:(3,1)` and `r=4:(3,1)` $\to$ `(3, 2)` $\to$ update `(4, 2)` at `r=5`.
- Overall query `[1..5]` gives `(4, 2)` $\implies$ `2`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N \log N)$ — sorting + $N$ Fenwick queries/updates.
- **Space Complexity:** $\mathcal{O}(N)$ auxiliary space.

---

## 6. Edge Cases

1. **All Elements Equal (`[2, 2, 2, 2, 2]`):** Same rank `r = 1`; `[1..0]` returns `(0, 0)`, giving `(1, 1)` per element $\implies$ merges to `5`.
2. **Strictly Decreasing:** Every element has `len = 1`, total count = `N`.
3. **Exponential LIS Multiplicity:** Diamond pairs `(2,1, 4,3, ...)` yield $2^{N/2}$ climbs, safely reduced `% 1000000007` at every merge.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    private static final int MOD = 1_000_000_007;

    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int k = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[k++] = sorted[i];
            }
        }

        int[] bitLen = new int[k + 1];
        int[] bitCnt = new int[k + 1];

        for (int x : nums) {
            int r = Arrays.binarySearch(sorted, 0, k, x) + 1;

            int bestLen = 0;
            int bestCnt = 0;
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

        int maxLen = 0;
        int totalCnt = 0;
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
}
```
