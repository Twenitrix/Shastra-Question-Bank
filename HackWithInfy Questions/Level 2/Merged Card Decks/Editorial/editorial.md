# Editorial: Merged Card Decks

## 1. Problem Overview

Given strings `A`, `B` ($1 \le |A|, |B| \le 1000$) and `C` ($1 \le |C| \le 2000$), determine whether `C` is a valid interleaving of `A` and `B` (`YES` or `NO`), meaning `C` uses every character of `A` and `B` while preserving each deck's internal relative order.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Two-Pointer / Recursive Backtracking)
- **Why Naive Two Pointers Fail:** When `A[i] == B[j] == C[i + j]`, advancing `i` greedily might lead to a dead end where only advancing `j` would succeed (e.g., `A="aa"`, `B="ab"`, `C="aaba"`).
- **Recursive Branching:** Trying both choices whenever `A[i] == B[j] == C[i+j]` explores up to $\mathcal{O}(2^{|A|+|B|})$ states on strings full of equal characters.

### Approach 2: Better — 2D Dynamic Programming ($\mathcal{O}(|A| \cdot |B|)$ Time & Space)
- **Idea:** Define `dp[i][j]` as whether prefix `A[0..i-1]` and prefix `B[0..j-1]` can interleave to form `C[0..i+j-1]`:
  - First check `|A| + |B| == |C|`.
  - `dp[0][0] = true`.
  - `dp[i][j] = (i > 0 && dp[i-1][j] && A[i-1] == C[i+j-1]) || (j > 0 && dp[i][j-1] && B[j-1] == C[i+j-1])`.

### Approach 3: Space-Optimized 1D DP (Optimal: $\mathcal{O}(|A| \cdot |B|)$ Time, $\mathcal{O}(\min(|A|, |B|))$ Space)
- **Key Observation:** Row `dp[i][*]` only reads `dp[i - 1][j]` (same column in previous row) and `dp[i][j - 1]` (left neighbor in current row). Updating a single `boolean[] dp` row **left-to-right** keeps `dp[j]` holding row `i - 1`'s value while `dp[j - 1]` already holds row `i`'s updated value!
- Ensuring `B` is the shorter string (`|A| >= |B|`) drops memory to $\mathcal{O}(\min(|A|, |B|)) \le 1\text{ KB}$.

---

## 3. Algorithm

1. If `A.length() + B.length() != C.length()`, return `false`.
2. Swap `A` and `B` if `A.length() < B.length()`.
3. Allocate `boolean[] dp = new boolean[m + 1]`, set `dp[0] = true`, and fill row `0`: `dp[j] = dp[j - 1] && (B[j - 1] == C[j - 1])`.
4. For `i = 1` to `n`:
   - `dp[0] = dp[0] && (A[i - 1] == C[i - 1])`.
   - For `j = 1` to `m`:
     - Let `cc = C[i + j - 1]`.
     - `dp[j] = (dp[j] && A[i - 1] == cc) || (dp[j - 1] && B[j - 1] == cc)`.
5. Return `dp[m]`.

---

## 4. Dry Run (`A = "aabcc"`, `B = "dbbca"`, `C = "aadbbcbcac"`)

- Row `0` (`A` empty): `dp` matches `""`, `"d"`, `"db"` $\implies$ `[T, F, F, F, F, F]` (since `C[0]='a' != 'd'`).
- `i=1` (`'a'`): `dp[0]=T` (`'a'=='a'`). `dp[1..5]` false.
- `i=2` (`'a'`): `dp[0]=T` (`'a'=='a'`), then `dp[1]=T` (`'d'`), `dp[2]=T` (`'b'`), `dp[3]=T` (`'b'`), `dp[4]=T` (`'c'`).
- Continuing through `i=5` propagates `true` via `(i=2,j=4) -> (3,4) -> (4,4) -> (4,5) -> (5,5)`, ending with `dp[5] = true` (`YES`).

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(|A| \cdot |B|)$ — at most $10^6$ simple boolean operations ($\sim 2\text{ ms}$ in Java).
- **Space Complexity:** $\mathcal{O}(\min(|A|, |B|))$ auxiliary space ($\le 1\text{ KB}$).

---

## 6. Edge Cases

1. **Length Mismatch (`|A| + |B| != |C|`):** Immediately returns `NO`.
2. **All Identical Characters (`A = "a"^1000`, `B = "a"^1000`, `C = "a"^2000`):** DP avoids exponential branching and verifies cleanly in $\mathcal{O}(|A||B|)$.
3. **Interleaved Lookalike (`A = "aa", B = "ab", C = "aaba"`):** Correctly branches via DP where greedy left-first matching fails.

---

## 7. Java Implementation

```java
class Solution {
    public boolean isInterleave(String a, String b, String c) {
        if (a.length() + b.length() != c.length()) {
            return false;
        }
        if (a.length() < b.length()) {
            return isInterleave(b, a, c);
        }

        int n = a.length();
        int m = b.length();
        boolean[] dp = new boolean[m + 1];
        dp[0] = true;
        for (int j = 1; j <= m; j++) {
            dp[j] = dp[j - 1] && (b.charAt(j - 1) == c.charAt(j - 1));
        }

        for (int i = 1; i <= n; i++) {
            char ac = a.charAt(i - 1);
            dp[0] = dp[0] && (ac == c.charAt(i - 1));
            for (int j = 1; j <= m; j++) {
                char cc = c.charAt(i + j - 1);
                dp[j] = (dp[j] && ac == cc) || (dp[j - 1] && b.charAt(j - 1) == cc);
            }
        }

        return dp[m];
    }
}
```
