# Editorial: Cutting a Wooden Stick

## 1. Problem Overview

Given a stick of length `L` ($2 \le L \le 10^6$) and `N` distinct cut coordinates ($1 \le N \le 100$, $0 < C_i < L$), choose an ordering of the `N` cuts to minimize total cost, where each cut costs the length of the stick segment currently being split.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (All Cut Permutations)
- **Idea:** Try all $N!$ cut orders and simulate segment splitting.
- **Why it fails:** $100!$ is astronomical, causing immediate TLE.

### Approach 2: Better — Coordinate Augmentation + Standard Interval DP ($\mathcal{O}(N^3)$)
- **Key Observation:** Sort `cuts[]` and prepend `0` and append `L`, forming `pos[0..M-1]` where `M = N + 2`. Every piece formed during cutting corresponds to an interval `(pos[i], pos[j])` with interior cut positions `i < k < j`.
- Choosing `pos[k]` as the **first** cut inside `[pos[i], pos[j]]` incurs immediate cost `pos[j] - pos[i]` and splits the piece into independent subproblems `[pos[i], pos[k]]` and `[pos[k], pos[j]]`:
  $$\text{dp}[i][j] = (\text{pos}[j] - \text{pos}[i]) + \min_{i < k < j} \big(\text{dp}[i][k] + \text{dp}[k][j]\big)$$
  with base case `dp[i][i + 1] = 0` (no interior cuts).

### Approach 3: Interval DP + Knuth's Optimization (Optimal: $\mathcal{O}(N^2)$)
- **Key Observation:** Because segment lengths `w(i, j) = pos[j] - pos[i]` satisfy the Quadrangle Inequality and monotonicity, the optimal first-cut index `opt[i][j]` is monotonic:
  $$\text{opt}[i][j - 1] \le \text{opt}[i][j] \le \text{opt}[i + 1][j]$$
- Restricting `k` to `[opt[i][j - 1], opt[i + 1][j]]` improves the time complexity from $\mathcal{O}(N^3)$ to $\mathcal{O}(N^2)$!

---

## 3. Algorithm

1. Construct `pos[0..N+1]` containing `0`, the sorted `cuts[]`, and `L` (`m = N + 2`).
2. Allocate `long[][] dp = new long[m][m]` and `int[][] opt = new int[m][m]`.
3. For span `len = 2` to `m - 1`:
   - For `i = 0` to `m - 1 - len`:
     - `j = i + len`.
     - If `len == 2`: `dp[i][j] = pos[j] - pos[i]`, `opt[i][j] = i + 1`.
     - Else search `k` from `opt[i][j - 1]` to `opt[i + 1][j]` minimizing `dp[i][k] + dp[k][j]`, setting `dp[i][j] = (pos[j] - pos[i]) + bestSub` and `opt[i][j] = bestK`.
4. Return `dp[0][m - 1]`.

---

## 4. Dry Run (`L = 7, cuts = [1, 3, 4, 5]`)

`pos = [0, 1, 3, 4, 5, 7]` (`m = 6`).
- Span 2: `[0,2]=3` (`opt=1`), `[1,3]=3` (`opt=2`), `[2,4]=2` (`opt=3`), `[3,5]=4` (`opt=4`).
- Span 3: `[0,3]=4 + min(0+3, 3+0)=7` (`opt=1`), `[1,4]=4 + min(0+2, 3+0)=6` (`opt=2`), `[2,5]=4 + min(0+4, 2+0)=6` (`opt=4`).
- Span 4: `[0,4]=5 + min_{k in [1..2]}(dp[0][k]+dp[k][4])`: `k=1 -> 0+6`, `k=2 -> 3+2=5` $\implies 10$ (`opt=2`). `[1,5]=6 + min_{k in [2..4]}(...)=6+5=11` (`opt=3`).
- Span 5 (`[0,5]`): search `k` in `[2..3]` $\implies k=2$: `3 + 6 = 9` $\implies 7 + 9 = 16$.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N^2)$ with Knuth's Optimization ($\mathcal{O}(N \log N)$ initial sort + $\mathcal{O}(N^2)$ DP).
- **Space Complexity:** $\mathcal{O}(N^2)$ (~80 KB for $N = 100$).

---

## 6. Edge Cases

1. **Unsorted Input Cuts (`[5, 6, 1]`):** Sorting `cuts[]` before adding `0` and `L` ensures contiguous pieces.
2. **Single Cut (`N = 1`):** Cost is always `L`.
3. **Large `L = 10^6` and `N = 100`:** Total cost can reach $10^8$, handled safely in `long`.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public long minCost(int stickLength, int[] cuts) {
        int n = cuts.length;
        int m = n + 2;
        int[] pos = new int[m];
        pos[0] = 0;
        pos[m - 1] = stickLength;
        System.arraycopy(cuts, 0, pos, 1, n);
        Arrays.sort(pos, 1, m - 1);

        long[][] dp = new long[m][m];
        int[][] opt = new int[m][m];

        for (int len = 2; len < m; len++) {
            for (int i = 0; i + len < m; i++) {
                int j = i + len;
                long seg = pos[j] - pos[i];
                if (len == 2) {
                    dp[i][j] = seg;
                    opt[i][j] = i + 1;
                    continue;
                }

                long best = Long.MAX_VALUE;
                int bestK = opt[i][j - 1];
                int loK = opt[i][j - 1];
                int hiK = opt[i + 1][j];
                for (int k = loK; k <= hiK; k++) {
                    long sub = dp[i][k] + dp[k][j];
                    if (sub < best) {
                        best = sub;
                        bestK = k;
                    }
                }
                dp[i][j] = seg + best;
                opt[i][j] = bestK;
            }
        }

        return dp[0][m - 1];
    }
}
```
