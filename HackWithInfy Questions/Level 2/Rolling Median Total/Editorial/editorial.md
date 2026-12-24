# Editorial: Rolling Median Total

## 1. Problem Overview

Given an array `A` of $N$ integers ($1 \le K \le N \le 10^5$, $|A_i| \le 10^9$), compute the sum of the $\lfloor (K + 1) / 2 \rfloor$-th smallest element (1-indexed) over all $N - K + 1$ windows of length $K$.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Copy & Sort Every Window)
- **Idea:** Extract each subarray `A[i..i+K-1]`, sort it, and add `window[(K-1)/2]`.
- **Why it fails:** Takes $\mathcal{O}(N K \log K)$, which times out when $N = 10^5, K = 5 \times 10^4$.

### Approach 2: Better — Two Balanced BSTs (`TreeSet`)
- **Idea:** Store `(value, index)` pairs across two `TreeSet`s maintaining `left.size() == (K + 1) / 2` and `max(left) <= min(right)`. Each slide adds one element, removes the outgoing index, and rebalances in $\mathcal{O}(\log K)$.
- **Tradeoff:** Works in $\mathcal{O}(N \log K)$, though boxing `Integer` objects incurs higher constant factor.

### Approach 3: Coordinate Compression + Fenwick Tree Binary Lifting (Optimal)
- **Key Observation:** Compress the at most $N$ values of `A` into 1-indexed ranks `[1..U]` (`U <= N`). Maintain active window frequencies in a primitive `int[] bit` array.
- **Finding the $t$-th Order Statistic:** Stepping downward through powers of 2 from `highestOneBit(U)` to `1`, greedily advance `pos += step` whenever `sum + bit[pos + step] < t`. At termination, `pos + 1` is the exact rank of the $t$-th smallest element in $\mathcal{O}(\log N)$ with zero object allocation!

---

## 3. Algorithm

1. Sort and deduplicate `A` into `unique[0..u-1]`; precompute `rank[i]` for every `A[i]`.
2. Initialize `bit[u + 1]`, `target = (k + 1) / 2`, `maxPow = Integer.highestOneBit(u)`, `long total = 0`.
3. Loop `i = 0` to `n - 1`:
   - Increment `bit` at `rank[i]` by `+1`; if `i >= k`, decrement `rank[i - k]` by `-1`.
   - If `i >= k - 1`: binary lift on `bit` to locate `pos` and add `unique[pos]` to `total`.
4. Return `total`.

---

## 4. Dry Run (`N = 7, K = 3, A = [1, 3, -1, -3, 5, 3, 6]`)

`target = 2`, windows yield medians `1`, `-1`, `-1`, `3`, `5` $\implies$ sum = `7`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N \log N)$.
- **Space Complexity:** $\mathcal{O}(N)$.

---

## 6. Edge Cases

1. **`K = 1`:** Sums all `A[i]`.
2. **Duplicates:** BIT frequency counts naturally handle arbitrary duplicate multiplicities.
3. **64-bit `long` Total:** Sums up to $\pm 10^5 \times 10^9 = \pm 10^{14}$.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public long rollingMedianTotal(int[] a, int k) {
        int n = a.length;
        int[] unique = a.clone();
        Arrays.sort(unique);

        int u = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || unique[i] != unique[i - 1]) {
                unique[u++] = unique[i];
            }
        }

        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            rank[i] = Arrays.binarySearch(unique, 0, u, a[i]) + 1;
        }

        int[] bit = new int[u + 1];
        int target = (k + 1) / 2;
        int maxPow = Integer.highestOneBit(u);
        long total = 0;

        for (int i = 0; i < n; i++) {
            for (int idx = rank[i]; idx <= u; idx += idx & -idx) {
                bit[idx]++;
            }
            if (i >= k) {
                for (int idx = rank[i - k]; idx <= u; idx += idx & -idx) {
                    bit[idx]--;
                }
            }
            if (i >= k - 1) {
                int pos = 0;
                int sum = 0;
                for (int step = maxPow; step > 0; step >>= 1) {
                    if (pos + step <= u && sum + bit[pos + step] < target) {
                        pos += step;
                        sum += bit[pos];
                    }
                }
                total += unique[pos];
            }
        }

        return total;
    }
}
```
