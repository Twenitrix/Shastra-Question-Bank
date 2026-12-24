# Editorial: Combined Median

## 1. Problem Overview

Given two non-decreasing sorted integer arrays `A` (size `N`) and `B` (size `M`) where $1 \le N, M \le 10^6$ and $|A_i|, |B_j| \le 10^9$, compute **twice the median** of their combined sorted sequence.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Full Merge)
- **Idea:** Merge `A` and `B` into a sorted array of size $N + M$ (or advance two pointers up to index $\lfloor(N+M)/2\rfloor$) and sum the middle element(s).
- **Why it fails:** Requires $\mathcal{O}(N + M)$ time, violating the problem's $\mathcal{O}(\log(N + M))$ requirement on $N, M = 10^6$.

### Approach 2: Binary Search on Partition (Optimal)
- **Key Observation:** Finding the median means partitioning the combined $N + M$ elements into a left half of size `leftHalf = (N + M + 1) / 2` and a right half of size `(N + M) - leftHalf`, such that **every element in the left half is $\le$ every element in the right half**.
- **Choosing `cut1` and `cut2`:** Suppose we always binary search on the **smaller** array (`A`, by swapping if `N > M`). Choosing `cut1` elements from `A` ($0 \le \text{cut1} \le N$) uniquely fixes `cut2 = leftHalf - cut1` elements from `B`.
- **Boundary Check:** Let `l1 = A[cut1-1]`, `r1 = A[cut1]`, `l2 = B[cut2-1]`, `r2 = B[cut2]` (using `Integer.MIN_VALUE` / `Integer.MAX_VALUE` sentinels out of bounds). Because `A` and `B` are already sorted (`l1 <= r1`, `l2 <= r2`), the split is globally valid iff `l1 <= r2 && l2 <= r1`.
  - If `l1 > r2`, we took too many elements from `A` $\implies$ `high = cut1 - 1`.
  - If `l2 > r1`, we took too few elements from `A` $\implies$ `low = cut1 + 1`.
- **Avoiding Fractions:** If `N + M` is odd, twice the median is $2 \cdot \max(l_1, l_2)$; if even, twice the average $\frac{\max(l_1, l_2) + \min(r_1, r_2)}{2}$ is simply $\max(l_1, l_2) + \min(r_1, r_2)$.

---

## 3. Algorithm

1. If `a.length > b.length`, recursively call `findTwiceMedian(b, a)` so `a` is the smaller array.
2. Compute `leftHalf = (n + m + 1) / 2` and set `low = 0, high = n`.
3. Binary search `cut1 = low + (high - low) / 2` and `cut2 = leftHalf - cut1`:
   - Fetch `l1, r1, l2, r2` with `Integer.MIN_VALUE` / `Integer.MAX_VALUE` sentinels.
   - If `l1 <= r2 && l2 <= r1`:
     - Return `2L * Math.max(l1, l2)` if `(n + m)` is odd, else `(long) Math.max(l1, l2) + Math.min(r1, r2)`.
   - Else if `l1 > r2`: `high = cut1 - 1`.
   - Else: `low = cut1 + 1`.

---

## 4. Dry Run (`A = [1, 3]`, `B = [2, 4]`)

- $N = 2, M = 2$, `leftHalf = (4 + 1) / 2 = 2`.
- `low = 0, high = 2` $\implies$ `cut1 = 1, cut2 = 1`.
- `l1 = 1, r1 = 3, l2 = 2, r2 = 4`.
- Check: `1 <= 4` and `2 <= 3` — valid split!
- $N + M = 4$ (even) $\implies$ `max(1, 2) + min(3, 4) = 2 + 3 = 5`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(\log(\min(N, M)))$ — at most $\sim 20$ iterations even when $N = M = 10^6$.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space.

---

## 6. Edge Cases

1. **Disjoint Arrays (`A` strictly below/above `B`):** Sentinels safely allow `cut1 = 0` or `cut1 = N`.
2. **Skewed Sizes (`N = 1, M = 10^6`):** Swapping ensures binary search runs over length `1` in at most 2 iterations.
3. **32-bit Overflow:** Values up to $\pm 10^9$ double/sum to $\pm 2 \times 10^9$, safely computed in 64-bit `long` (note $2 \times 10^9$ fits inside signed 32-bit `int` max `2,147,483,647`, and `long` avoids any intermediate sentinel overflow).
4. **Identical Elements:** Non-strict `<=` handles duplicates cleanly.

---

## 7. Java Implementation

```java
class Solution {
    public long findTwiceMedian(int[] a, int[] b) {
        if (a.length > b.length) {
            return findTwiceMedian(b, a);
        }

        int n = a.length;
        int m = b.length;
        int leftHalf = (n + m + 1) / 2;

        int low = 0;
        int high = n;

        while (low <= high) {
            int cut1 = low + (high - low) / 2;
            int cut2 = leftHalf - cut1;

            int l1 = (cut1 == 0) ? Integer.MIN_VALUE : a[cut1 - 1];
            int l2 = (cut2 == 0) ? Integer.MIN_VALUE : b[cut2 - 1];
            int r1 = (cut1 == n) ? Integer.MAX_VALUE : a[cut1];
            int r2 = (cut2 == m) ? Integer.MAX_VALUE : b[cut2];

            if (l1 <= r2 && l2 <= r1) {
                if (((n + m) & 1) == 1) {
                    return 2L * Math.max(l1, l2);
                } else {
                    return (long) Math.max(l1, l2) + (long) Math.min(r1, r2);
                }
            } else if (l1 > r2) {
                high = cut1 - 1;
            } else {
                low = cut1 + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted.");
    }
}
```
