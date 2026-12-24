# Editorial: Dungeon Rescue

## 1. Problem Overview

Given an $N \times M$ grid ($1 \le N, M \le 1000$, $|\text{grid}[r][c]| \le 1000$), move from `(0, 0)` to `(N - 1, M - 1)` using only right and down moves while keeping health $\ge 1$ after entering every room (including start and end). Find the minimum initial health required.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Enumerate Paths)
- **Idea:** Explore all $\binom{N+M-2}{N-1}$ paths from `(0,0)` to `(N-1,M-1)` and find the minimum initial health needed along each.
- **Why it fails:** Exponential number of paths for $N, M = 1000$.

### Approach 2: Better — Binary Search on Initial Health ($\mathcal{O}(N M \log(\max H))$)
- **Idea:** Notice monotonicity: if initial health `H` allows reaching `(N-1,M-1)` alive, any `H' > H` also works. We can binary search `H` in `[1, (N + M) * 1000 + 1]`, running an $\mathcal{O}(NM)$ forward DP tracking `maxHealth[r][c]` reachable along valid states.
- **Tradeoff:** Adds a $\log((N+M)\cdot 1000) \approx 21\times$ factor ($\sim 2.1 \times 10^7$ ops).

### Approach 3: Reverse Dynamic Programming (Optimal: $\mathcal{O}(N \cdot M)$ Time, $\mathcal{O}(M)$ Space)
- **Why Forward DP Fails Directly:** Going forward from `(0, 0)`, knowing *maximum current health* alone is insufficient if a path with lower current health had a smaller initial minimum dip, because future decisions depend on future rooms.
- **Key Observation (Go Backwards!):** Reverse the perspective: let `dp[r][c]` be the **minimum health needed right before entering `(r, c)`** so the knight can survive to `(N - 1, M - 1)`.
  - At the princess `(N - 1, M - 1)`, the knight needs at least `1` health after taking `grid[N-1][M-1]`, so before entering: `dp[N-1][M-1] = max(1, 1 - grid[N-1][M-1])`.
  - From `(r, c)`, the knight moves either down (`dp[r+1][c]`) or right (`dp[r][c+1]`), wanting the smaller future requirement `needNext = min(down, right)`. Before applying `grid[r][c]`, he needs `needNext - grid[r][c]`, clamped from below by `1` (he must enter alive!):
    $$\text{dp}[r][c] = \max(1,\; \text{needNext} - \text{grid}[r][c])$$
- Using a single 1D rolling array `dp[0..M-1]` updated bottom-to-top, right-to-left gives $\mathcal{O}(M)$ auxiliary space!

---

## 3. Algorithm

1. Allocate `int[] dp = new int[m]` initialized with `Integer.MAX_VALUE`.
2. Set `dp[m - 1] = 1` (needed *after* finishing `(N - 1, M - 1)`).
3. Loop `r` from `n - 1` down to `0`:
   - Loop `c` from `m - 1` down to `0`:
     - `needNext = dp[c]` (down) or `Math.min(dp[c], dp[c + 1])` if `c + 1 < m`.
     - `dp[c] = Math.max(1, needNext - grid[r][c])`.
4. Return `dp[0]`.

*(Wait carefully on base step: when `r = n - 1, c = m - 1`, `dp[m - 1]` initially holds `1` and `c + 1 == m`, so `needNext = 1`, setting `dp[m - 1] = max(1, 1 - grid[n-1][m-1])`. On every earlier row `r < n - 1`, `dp[m - 1]` holds the row below's value, so `needNext = dp[m - 1]`! Clean and exact!)*

---

## 4. Dry Run (`Example 1`)

Grid:
```text
-2  -3   3
-5 -10   1
10  30  -5
```
- Row 2 (`10, 30, -5`):
  - `c=2 (-5)`: `max(1, 1 - (-5)) = 6`
  - `c=1 (30)`: `max(1, 6 - 30) = 1`
  - `c=0 (10)`: `max(1, 1 - 10) = 1`
- Row 1 (`-5, -10, 1`):
  - `c=2 (1)`: `max(1, 6 - 1) = 5`
  - `c=1 (-10)`: `max(1, min(1, 5) - (-10)) = 11`
  - `c=0 (-5)`: `max(1, min(1, 11) - (-5)) = 6`
- Row 0 (`-2, -3, 3`):
  - `c=2 (3)`: `max(1, 5 - 3) = 2`
  - `c=1 (-3)`: `max(1, min(11, 2) - (-3)) = 5`
  - `c=0 (-2)`: `max(1, min(6, 5) - (-2)) = 7`
- Answer: `dp[0] = 7`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N \cdot M)$ — visits each cell once.
- **Space Complexity:** $\mathcal{O}(M)$ rolling array space (beyond storing the input grid; or $\mathcal{O}(1)$ extra if overwriting the last row of the input matrix in-place).

---

## 6. Edge Cases

1. **All Positive / Zero Dungeon:** Minimum health is always `1` because entering a room requires at least `1` health.
2. **All Negative Line (`1 x 3: [-1, -1, -1]`):** Returns `4`.
3. **`1000 x 1000` Worst-Case Damage:** All `-1000` rooms across a `1999`-cell path requires $1999 \times 1000 + 1 = 1{,}999{,}001$, fitting well inside 32-bit `int`.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public int calculateMinimumHP(int[][] dungeon) {
        int n = dungeon.length;
        int m = dungeon[0].length;
        int[] dp = new int[m];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[m - 1] = 1;

        for (int r = n - 1; r >= 0; r--) {
            for (int c = m - 1; c >= 0; c--) {
                int needNext = dp[c];
                if (c + 1 < m && dp[c + 1] < needNext) {
                    needNext = dp[c + 1];
                }
                dp[c] = Math.max(1, needNext - dungeon[r][c]);
            }
        }

        return dp[0];
    }
}
```
