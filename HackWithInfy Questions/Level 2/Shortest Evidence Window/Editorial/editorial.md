# Editorial: Shortest Evidence Window

## 1. Problem Overview

Given a log string `S` and an evidence string `T` ($1 \le |S|, |T| \le 10^6$, case-sensitive English letters), find the shortest contiguous substring of `S` containing every character of `T` with at least its multiplicity in `T`. Break ties by the **earliest starting index**, or output `-1` if none exists.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Enumerate All Substrings)
- **Idea:** Check every starting index `l` and ending index `r >= l`, count character frequencies in `S[l..r]`, and verify whether every character `c` meets `have[c] >= need[c]`.
- **Why it fails:** Checking $\mathcal{O}(|S|^2)$ substrings takes $\sim 10^{12}$ operations when $|S| = 10^6$, causing Time Limit Exceeded (TLE).

### Approach 2: Sliding Window / Two Pointers (Optimal)
- **Key Observation:** Once a window `S[left..right]` satisfies all required character counts from `T`, expanding `right` further can never produce a *shorter* window starting at `left`. Instead, we can greedily advance `left` to shrink the window as tightly as possible while keeping it valid. Conversely, once removing `S[left]` breaks validity, advancing `left` further while holding `right` fixed can never restore validity — so we must advance `right` next.
- **Data Structure:** Since both strings only contain English ASCII letters, two `int[128]` frequency arrays (`need` and `window`) replace hash maps with $\mathcal{O}(1)$ array indexing.
- **Tie-Breaking:** By processing `right` strictly left-to-right and updating `bestStart` only when `currLen < bestLen` (strict `<`), any equal-length window encountered later starts at a strictly larger `left` and is automatically skipped.

---

## 3. Algorithm

1. If `S.length() < T.length()`, immediately return `"-1"`.
2. Populate `need[128]` from `T`, counting `required` distinct characters with `need[c] > 0`.
3. Initialize `window[128]`, `left = 0`, `formed = 0`, `bestLen = Integer.MAX_VALUE`, `bestStart = 0`.
4. Loop `right` from `0` to `S.length() - 1`:
   - Increment `window[S[right]]`.
   - If `need[S[right]] > 0 && window[S[right]] == need[S[right]]`, increment `formed`.
   - While `formed == required`:
     - If `right - left + 1 < bestLen`, update `bestLen` and `bestStart = left`.
     - Decrement `window[S[left]]`; if `need[S[left]] > 0 && window[S[left]] < need[S[left]]`, decrement `formed`.
     - Increment `left`.
5. Return `"-1"` if `bestLen == Integer.MAX_VALUE`, otherwise `S.substring(bestStart, bestStart + bestLen)`.

---

## 4. Dry Run (`S = "ADOBECODEBANC"`, `T = "ABC"`)

- `need`: `A:1, B:1, C:1`, `required = 3`.
- Expand `right` to `5` (`'C'`): `[0..5]` = `"ADOBEC"` is valid (`len = 6`, `bestStart = 0`). Dropping `'A'` makes `left = 1, formed = 2`.
- Expand `right` to `10` (`'A'`): `[1..10]` = `"DOBECODEBA"` is valid. Shrink `left` past `'D','O','B','E','C'` $\to$ `[5..10]` = `"CODEBA"` (`len = 6`, not `< 6`). Dropping `'C'` makes `left = 6, formed = 2`.
- Expand `right` to `12` (`'C'`): `[6..12]` = `"ODEBANC"` is valid. Shrink `left` past `'O','D','E'` $\to$ `[9..12]` = `"BANC"` (`len = 4 < 6` $\implies$ `bestLen = 4, bestStart = 9`).
- Final answer: `"BANC"`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(|S| + |T|)$ — each pointer (`left` and `right`) traverses `S` at most once.
- **Space Complexity:** $\mathcal{O}(\Sigma) = \mathcal{O}(1)$ auxiliary space ($\Sigma = 128$).

---

## 6. Edge Cases

1. **`|S| < |T|`:** Impossible $\implies$ returns `"-1"`.
2. **Case Sensitivity:** `'A'` and `'a'` occupy distinct ASCII indices (`65` vs `97`).
3. **Duplicates in `T`:** `formed` only increments once `window[c] == need[c]` meets the full multiplicity.
4. **Equal-Length Ties:** Strict `<` preserves the earliest valid window.

---

## 7. Java Implementation

```java
class Solution {
    public String shortestEvidenceWindow(String s, String t) {
        if (s == null || t == null || s.isEmpty() || t.isEmpty() || s.length() < t.length()) {
            return "-1";
        }

        int[] need = new int[128];
        int required = 0;
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (need[c] == 0) required++;
            need[c]++;
        }

        int[] window = new int[128];
        int formed = 0;
        int left = 0;
        int bestLen = Integer.MAX_VALUE;
        int bestStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window[c]++;
            if (need[c] > 0 && window[c] == need[c]) {
                formed++;
            }

            while (formed == required) {
                int currLen = right - left + 1;
                if (currLen < bestLen) {
                    bestLen = currLen;
                    bestStart = left;
                }

                char lc = s.charAt(left);
                window[lc]--;
                if (need[lc] > 0 && window[lc] < need[lc]) {
                    formed--;
                }
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "-1" : s.substring(bestStart, bestStart + bestLen);
    }
}
```
