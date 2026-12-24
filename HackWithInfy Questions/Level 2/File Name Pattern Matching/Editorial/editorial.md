# Editorial: File Name Pattern Matching

## 1. Problem Overview

Given a file name `S` (lowercase letters) and wildcard pattern `P` (lowercase letters, `'?'`, `'*'`) with $1 \le |S|, |P| \le 5000$, determine whether `P` matches the **entire** string `S` (`YES` or `NO`).

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Recursive Branching)
- **Idea:** Match `S[i..]` and `P[j..]`; whenever `P[j] == '*'`, branch into matching 0 characters `(i, j+1)` or consuming 1 character `(i+1, j)`.
- **Why it fails:** Consecutive or repeated `'*'` patterns cause exponential branching $\mathcal{O}(2^{|S|+|P|})$.

### Approach 2: Better — Dynamic Programming ($\mathcal{O}(|S| \cdot |P|)$ Time & Space)
- **Idea:** Let `dp[i][j]` be whether `S[0..i-1]` matches `P[0..j-1]`:
  - `P[j-1] == '*'`: `dp[i][j] = dp[i][j-1] || dp[i-1][j]` (match empty or consume `S[i-1]`).
  - `P[j-1] == '?' || S[i-1] == P[j-1]`: `dp[i][j] = dp[i-1][j-1]`.
- Rolling 1D arrays reduce space to $\mathcal{O}(|P|)$, still taking $\sim 2.5 \times 10^7$ steps in the worst case.

### Approach 3: Greedy Two Pointers with Last-Star Backtracking (Optimal)
- **Key Observation:** We never need to backtrack to *earlier* `'*'` wildcards once a *later* `'*'` appears! Why? If an earlier `'*'` needed to consume more characters from `S` after reaching the later `'*'`, the later `'*'` could equivalently absorb those extra characters itself while letting the earlier `'*'` keep its shorter match.
- Therefore, tracking **only** `starIdx` (the most recent `'*'` in `P`) and `matchIdx` (where in `S` that star started matching) lets us greedily try matching `0` characters with `'*'` first, and extend `matchIdx++` one character at a time only when a mismatch occurs.

---

## 3. Algorithm

1. Initialize `sIdx = 0, pIdx = 0, starIdx = -1, matchIdx = 0`.
2. While `sIdx < S.length()`:
   - If `pIdx < P.length()` and (`P[pIdx] == '?' || P[pIdx] == S[sIdx]`): advance `sIdx++`, `pIdx++`.
   - Else if `pIdx < P.length() && P[pIdx] == '*'`: set `starIdx = pIdx`, `matchIdx = sIdx`, `pIdx++`.
   - Else if `starIdx != -1`: backtrack `pIdx = starIdx + 1`, `matchIdx++`, `sIdx = matchIdx`.
   - Else: return `false`.
3. Advance `pIdx` past any trailing `'*'` characters in `P`.
4. Return `pIdx == P.length()`.

---

## 4. Dry Run (`S = "adceb"`, `P = "*a*b"`)

- `s=0 ('a'), p=0 ('*')`: record `starIdx = 0, matchIdx = 0, p = 1`.
- `s=0 ('a'), p=1 ('a')`: match $\to$ `s = 1, p = 2`.
- `s=1 ('d'), p=2 ('*')`: record `starIdx = 2, matchIdx = 1, p = 3`.
- `s=1 ('d'), p=3 ('b')`: mismatch, `starIdx = 2` $\implies$ `matchIdx = 2, s = 2, p = 3`.
- Continues backtracking `'c'` and `'e'` into the second `'*'` until `s=4 ('b'), p=3 ('b')` matches $\implies$ `s = 5, p = 4` $\implies$ `YES`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(|S| + |P|)$ on typical inputs; $\mathcal{O}(|S| \cdot |P|)$ worst case (passes effortlessly for $|S|, |P| \le 5000$).
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space.

---

## 6. Edge Cases

1. **Trailing `'*'`s (`"abc"`, `"***"`):** Leftover `'*'`s match empty strings after `S` is exhausted (`YES`).
2. **Short `S` with Required Literals (`"a"`, `"*?*?*"`):** Rejects once `S` runs out and remaining pattern contains `'?'` (`NO`).
3. **Adversarial `*a*a...*b` Pattern:** Single-star backtracking avoids exponential blowup.

---

## 7. Java Implementation

```java
class Solution {
    public boolean isMatch(String s, String p) {
        int sIdx = 0, pIdx = 0;
        int starIdx = -1, matchIdx = 0;
        int n = s.length(), m = p.length();

        while (sIdx < n) {
            if (pIdx < m && (p.charAt(pIdx) == '?' || p.charAt(pIdx) == s.charAt(sIdx))) {
                sIdx++;
                pIdx++;
            } else if (pIdx < m && p.charAt(pIdx) == '*') {
                starIdx = pIdx;
                matchIdx = sIdx;
                pIdx++;
            } else if (starIdx != -1) {
                pIdx = starIdx + 1;
                matchIdx++;
                sIdx = matchIdx;
            } else {
                return false;
            }
        }

        while (pIdx < m && p.charAt(pIdx) == '*') {
            pIdx++;
        }

        return pIdx == m;
    }
}
```
