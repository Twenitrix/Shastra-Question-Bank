# Editorial: The Strange Printer

## 1. Problem Overview

Given a string `S` ($1 \le |S| \le 100$), compute the minimum number of contiguous same-character paint operations needed to produce `S`. Each turn can paint any contiguous segment `[l..r]` with a single character, overwriting previous characters.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (BFS / Search Over Printed States)
- **Idea:** Perform BFS on intermediate string states starting from blank, trying every `(l, r, char)` operation.
- **Why it fails:** Up to $27^N$ states — completely intractable even for $|S| = 15$.

### Approach 2: Run-Length Compression + Interval DP (Optimal)
- **Key Observation 1 (Run Compression):** Consecutive identical characters (like `"aaa"`) can always be printed together in the exact same turn that prints the first `'a'`. Thus shrinking consecutive duplicates into a single character (`"aaabbb"` $\to$ `"ab"`) preserves the exact answer while often reducing `N`.
- **Key Observation 2 (Subinterval Splitting):** Let `dp[i][j]` be the minimum turns required to print substring `U[i..j]`.
  - Clearly `dp[i][i] = 1`.
  - For `i < j`, consider the character `U[i]`. In any optimal strategy, the turn that prints `U[i]` paints some contiguous interval `[i..r]` before any overwrites inside `(i..r]`.
    - Baseline: `U[i]` is only used at `i` (or ends before any match), costing `1 + dp[i + 1][j]`.
    - Merging with a matching character `U[k] == U[i]` (`i < k <= j`): we can extend the stroke that paints `U[i]` across `[i..k]` at **zero extra cost**! Wait: the subproblem `[i..k-1]` already pays for that initial stroke containing `U[i]` (and overwrites inside `[i+1..k-1]`), while `[k+1..j]` is printed independently. Hence:
      $$\text{dp}[i][j] = \min\Big(1 + \text{dp}[i + 1][j],\; \min_{\substack{i < k \le j \\ U[k] == U[i]}} \big(\text{dp}[i][k - 1] + \text{dp}[k + 1][j]\big)\Big)$$
      (taking `dp[k + 1][j] = 0` when `k == j`).

---

## 3. Algorithm

1. Compress consecutive identical characters of `S` into array `char[] u` of length `n`.
2. Allocate `int[][] dp = new int[n][n]` and set `dp[i][i] = 1`.
3. For substring length `len = 2` to `n`:
   - For `i = 0` to `n - len`:
     - `j = i + len - 1`.
     - Initialize `dp[i][j] = 1 + dp[i + 1][j]`.
     - For `k = i + 1` to `j`:
       - If `u[k] == u[i]`:
         - `int cost = dp[i][k - 1] + (k + 1 <= j ? dp[k + 1][j] : 0);`
         - `dp[i][j] = Math.min(dp[i][j], cost);`
4. Return `dp[0][n - 1]`.

---

## 4. Dry Run (`S = "aba"`)

- Compressed `u = "aba"` (`n = 3`).
- `len = 1`: `dp[0][0] = 1, dp[1][1] = 1, dp[2][2] = 1`.
- `len = 2`: `dp[0][1] = 2`, `dp[1][2] = 2`.
- `len = 3` (`i = 0, j = 2`):
  - Baseline: `1 + dp[1][2] = 3`.
  - Match at `k = 2` (`u[2] == u[0] == 'a'`): `dp[0][1] + 0 = 2`.
- Final answer: `dp[0][2] = 2`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N^3)$, where $N \le |S| \le 100$ ($\le 1.7 \times 10^5$ inner checks, executing in $< 1\text{ ms}$).
- **Space Complexity:** $\mathcal{O}(N^2)$ (~40 KB for $N = 100$).

---

## 6. Edge Cases

1. **Single Character / Uniform String (`"aaaa"`):** Compresses to length `1` $\implies$ `1`.
2. **All Distinct Characters (`"abcdef"`):** No matches `u[k] == u[i]`, returns `N`.
3. **Nested Overwrites (`"abacaba"`):** Properly captures reusing outer `'a'` and inner `'b'` strokes without double counting.

---

## 7. Java Implementation

```java
class Solution {
    public int strangePrinter(String s) {
        StringBuilder compressed = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (i == 0 || s.charAt(i) != s.charAt(i - 1)) {
                compressed.append(s.charAt(i));
            }
        }

        int n = compressed.length();
        char[] u = compressed.toString().toCharArray();
        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                int best = 1 + dp[i + 1][j];
                for (int k = i + 1; k <= j; k++) {
                    if (u[k] == u[i]) {
                        int cost = dp[i][k - 1] + (k + 1 <= j ? dp[k + 1][j] : 0);
                        if (cost < best) {
                            best = cost;
                        }
                    }
                }
                dp[i][j] = best;
            }
        }

        return dp[0][n - 1];
    }
}
```
