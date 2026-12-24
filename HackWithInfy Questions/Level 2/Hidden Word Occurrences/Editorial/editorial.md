# Editorial: Hidden Word Occurrences

## 1. Problem Overview

Given strings `S` and `T` ($1 \le |T| \le |S| \le 5000$), count how many distinct subsequences of `S` equal `T` modulo $10^9 + 7$. Two subsequences differ iff they use different sets of indices from `S`.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Recursive Choice)
- **Idea:** For `(i, j)`, either skip `S[i]` (`f(i+1, j)`), or if `S[i] == T[j]`, also match it (`f(i+1, j+1)`).
- **Why it fails:** Repeated `(i, j)` subproblems branch exponentially in $\mathcal{O}(2^{|S|})$.

### Approach 2: Better — 2D Dynamic Programming ($\mathcal{O}(|S| \cdot |T|)$ Time & Space)
- **Idea:** Define `dp[i][j]` as the number of distinct subsequences of prefix `S[0..i-1]` forming `T[0..j-1]`:
  - Base case: `dp[i][0] = 1` for all `i >= 0` (the empty target matches any prefix in 1 way: delete all characters).
  - Transition:
    $$\text{dp}[i][j] = \big(\text{dp}[i - 1][j] + (\text{S}[i - 1] == \text{T}[j - 1] \;?\; \text{dp}[i - 1][j - 1] : 0)\big) \bmod (10^9 + 7)$$
- **Tradeoff:** Allocates a $5001 \times 5001$ table ($\sim 100\text{ MB}$), which can be compressed completely away.

### Approach 3: Space-Optimized 1D Reverse DP (Optimal: $\mathcal{O}(|S| \cdot |T|)$ Time, $\mathcal{O}(|T|)$ Space)
- **Key Observation:** Row `dp[i][*]` only reads `dp[i - 1][j]` and `dp[i - 1][j - 1]`. By updating a single 1D array `dp[0..|T|]` **backwards** from `j = min(|T|, i + 1)` down to `1`, `dp[j - 1]` still holds its value from row `i - 1` when updating `dp[j]`!
- Furthermore, we can skip updating `j` beyond `min(|T|, i + 1)` (cannot form a length-`j` subsequence from fewer than `j` characters) and start `j` at least `Math.max(1, |T| - (|S| - 1 - i))` if desired.

---

## 3. Algorithm

1. Allocate `int[] dp = new int[m + 1]` and set `dp[0] = 1`.
2. For `i = 0` to `n - 1`:
   - Let `sc = s.charAt(i)`.
   - Loop `j = Math.min(m, i + 1)` down to `1`:
     - If `sc == t.charAt(j - 1)`:
       - `dp[j] += dp[j - 1]`; if `dp[j] >= MOD`, subtract `MOD`.
3. Return `dp[m]`.

---

## 4. Dry Run (`S = "rabbbit"`, `T = "rabbit"`)

- Start: `dp = [1, 0, 0, 0, 0, 0, 0]`.
- `'r'` (`i=0`): `dp[1] = 1`.
- `'a'` (`i=1`): `dp[2] = 1`.
- `'b'` (`i=2`): `dp[3] += dp[2]` $\implies `dp[3] = 1`.
- `'b'` (`i=3`): `j=4` (`t[3]='b'`): `dp[4] += dp[3] = 1`; `j=3` (`t[2]='b'`): `dp[3] += dp[2] = 2`.
- `'b'` (`i=4`): `j=4`: `dp[4] += dp[3] = 1 + 2 = 3`; `j=3`: `dp[3] += dp[2] = 3`.
- `'i'` (`i=5`): `dp[5] += dp[4] = 3`.
- `'t'` (`i=6`): `dp[6] += dp[5] = 3`.
- Final answer: `dp[6] = 3`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(|S| \cdot |T|)$ — at most $\sim 2.5 \times 10^7$ simple integer operations ($\sim 10\text{ ms}$ in Java).
- **Space Complexity:** $\mathcal{O}(|T|)$ auxiliary space (~20 KB for $|T| = 5000$).

---

## 6. Edge Cases

1. **`|S| == |T|`:** Returns `1` iff `S.equals(T)`, else `0`.
2. **Repeated Identical Characters (`"aaaa"`, `"aa"`):** Computes binomial coefficient $\binom{|S|}{|T|} \bmod (10^9 + 7)$, testing large modulo reductions up to $|S|=5000, |T|=2500$.
3. **Missing Target Character (`"abc"`, `"d"`):** Never advances `dp[1]`, returning `0`.

---

## 7. Java Implementation

```java
class Solution {
    private static final int MOD = 1_000_000_007;

    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n < m) {
            return 0;
        }

        int[] dp = new int[m + 1];
        dp[0] = 1;

        for (int i = 0; i < n; i++) {
            char sc = s.charAt(i);
            int maxJ = Math.min(m, i + 1);
            int minJ = Math.max(1, m - (n - 1 - i));
            for (int j = maxJ; j >= minJ; j--) {
                if (sc == t.charAt(j - 1)) {
                    dp[j] += dp[j - 1];
                    if (dp[j] >= MOD) {
                        dp[j] -= MOD;
                    }
                }
            }
        }

        return dp[m];
    }
}
```
