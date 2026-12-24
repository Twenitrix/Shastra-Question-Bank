# Editorial: Merging Sand Piles

## 1. Problem Overview

Given $N$ weights in a row ($1 \le N \le 500$, $1 \le A_i \le 10^4$), repeatedly merge two **adjacent** piles at cost equal to their sum until one pile remains. Print the minimum total cost.

---

## 2. Approaches & Intuition

### Approach 1: Greedy (Always Merge Minimum Adjacent Pair)
- **Why it fails:** Unlike Huffman coding (where any two elements merge), adjacency prevents freely pairing small distant piles. Example: `[6, 4, 4, 6]` merges `(4,4)=8` $\to$ `(6,8)=14` $\to$ `(14,6)=20` (`42`), whereas optimal pairs `(6,4)=10` and `(4,6)=10` $\to$ `(10,10)=20` (`40`).

### Approach 2: Better — Standard Interval DP ($\mathcal{O}(N^3)$)
- **Idea:** Any sequence merging `[l..r]` executes one final merge combining `[l..k]` and `[k+1..r]` (`l <= k < r`), paying final cost `sum(l, r)`:
  $$\text{dp}[l][r] = \min_{l \le k < r} (\text{dp}[l][k] + \text{dp}[k+1][r]) + \text{sum}(l, r)$$

### Approach 3: Interval DP + Knuth's Optimization (Optimal: $\mathcal{O}(N^2)$)
- **Key Observation:** Because interval weight sums `sum(l, r)` satisfy monotonicity and the **Quadrangle Inequality**, the optimal split point `opt[l][r]` is monotonic:
  $$\text{opt}[l][r - 1] \le \text{opt}[l][r] \le \text{opt}[l + 1][r]$$
- Restricting the inner `k` search to `[opt[l][r-1], opt[l+1][r]]` telescopes across all intervals of a given length, dropping time complexity from $\mathcal{O}(N^3)$ down to $\mathcal{O}(N^2)$!

---

## 3. Algorithm

1. Precompute `long[] prefix = new long[N + 1]`.
2. Initialize `dp[N][N]`, `opt[N][N]` with `opt[i][i] = i`.
3. For `len = 2` to `N`:
   - For `l = 0` to `N - len`, set `r = l + len - 1`, `sum = prefix[r+1] - prefix[l]`.
   - If `len == 2`: `dp[l][r] = sum`, `opt[l][r] = l`.
   - Else search `k` from `opt[l][r-1]` to `Math.min(r-1, opt[l+1][r])` to minimize `dp[l][k] + dp[k+1][r] + sum`, recording `opt[l][r]`.
4. Return `dp[0][N - 1]`.

---

## 4. Dry Run (`A = [4, 1, 1, 4]`)

- Length 2: `[0..1]=5, [1..2]=2, [2..3]=5`.
- Length 3: `[0..2]=min(0+2, 5+0)+6=8` (`opt=0`); `[1..3]=min(0+5, 2+0)+6=8` (`opt=2`).
- Length 4 (`[0..3]`): search `k` in `[0..2]` $\implies$ `k=0` (`0+8+10=18`) and `k=2` (`8+0+10=18`) $\implies$ `18`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N^2)$ with Knuth's Optimization ($\sim 1\text{ ms}$ for $N = 500$).
- **Space Complexity:** $\mathcal{O}(N^2)$.

---

## 6. Edge Cases

1. **`N = 1`:** Zero merges $\implies$ `0`.
2. **`N = 2`:** Single merge $\implies$ `A[0] + A[1]`.
3. **Anti-Greedy Inputs (`[6, 4, 4, 6]`):** Handled optimally without greedy pitfalls.

---

## 7. Java Implementation

```java
class Solution {
    public long minMergeCost(int[] stones) {
        int n = stones.length;
        if (n <= 1) {
            return 0;
        }

        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + stones[i];
        }

        long[][] dp = new long[n][n];
        int[][] opt = new int[n][n];
        for (int i = 0; i < n; i++) {
            opt[i][i] = i;
        }

        for (int len = 2; len <= n; len++) {
            for (int l = 0; l + len <= n; l++) {
                int r = l + len - 1;
                long sum = prefix[r + 1] - prefix[l];
                if (len == 2) {
                    dp[l][r] = sum;
                    opt[l][r] = l;
                    continue;
                }

                long best = Long.MAX_VALUE;
                int bestK = l;
                int startK = opt[l][r - 1];
                int endK = Math.min(r - 1, opt[l + 1][r]);
                for (int k = startK; k <= endK; k++) {
                    long cost = dp[l][k] + dp[k + 1][r] + sum;
                    if (cost < best) {
                        best = cost;
                        bestK = k;
                    }
                }
                dp[l][r] = best;
                opt[l][r] = bestK;
            }
        }

        return dp[0][n - 1];
    }
}
```
