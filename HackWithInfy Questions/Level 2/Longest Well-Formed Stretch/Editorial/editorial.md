# Editorial: Longest Well-Formed Stretch

## 1. Problem Overview

Given a string `S` of length $N$ ($1 \le N \le 3 \times 10^6$) consisting solely of `'('` and `')'`, return the length of the longest contiguous substring that forms a valid (well-formed) parentheses sequence, or `0` if none exists.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Enumerate Substrings)
- **Idea:** For each starting index `l`, sweep `r` rightward tracking balance (`+1` for `'('`, `-1` for `')'`), breaking when `balance < 0` and updating max length whenever `balance == 0`.
- **Why it fails:** $\mathcal{O}(N^2)$ time ($\sim 4.5 \times 10^{12}$ steps at $N = 3 \times 10^6$) gets TLE.

### Approach 2: Better — Index Stack ($\mathcal{O}(N)$ Time, $\mathcal{O}(N)$ Space)
- **Idea:** Maintain a stack storing indices of unmatched characters initialized with `-1`. On `'('`, push `i`; on `')'`, pop the top: if the stack is empty, push `i` as the new unmatched left boundary; otherwise `i - stack.peek()` is the longest valid stretch ending at `i`.
- **Tradeoff:** Linear time, but uses $\mathcal{O}(N)$ auxiliary stack memory ($\sim 12\text{ MB}$ for $N = 3 \times 10^6$).

### Approach 3: Two-Pass Greedy Counters (Optimal: $\mathcal{O}(N)$ Time, $\mathcal{O}(1)$ Space)
- **Key Observation:** Scan left-to-right maintaining `left` (count of `'('`) and `right` (count of `')'`):
  - Whenever `left == right`, the current stretch `[start..i]` is balanced and valid $\implies$ update `maxLen = max(maxLen, 2 * right)`.
  - Whenever `right > left`, there is an unmatched `')'` that no future character can fix $\implies$ reset `left = right = 0`.
- **Why One Pass Isn't Enough:** If an excess `'('` precedes a valid stretch (e.g., `"(()"`), `left` stays strictly greater than `right` so the forward pass never triggers `left == right`.
- **Symmetry Fix:** Running a second pass **right-to-left** (resetting whenever `left > right`) mirrors the logic and catches all valid stretches blocked by extra opening brackets!

---

## 3. Algorithm

1. Initialize `maxLen = 0`.
2. **Left-to-right pass (`0 .. N - 1`):**
   - Increment `left` on `'('`, `right` on `')'`.
   - If `left == right`, `maxLen = Math.max(maxLen, 2 * right)`.
   - Else if `right > left`, reset `left = right = 0`.
3. **Right-to-left pass (`N - 1 .. 0`):**
   - Reset `left = right = 0` before starting.
   - Increment `left` on `'('`, `right` on `')'`.
   - If `left == right`, `maxLen = Math.max(maxLen, 2 * left)`.
   - Else if `left > right`, reset `left = right = 0`.
4. Return `maxLen`.

---

## 4. Dry Run (`S = "(()"`)

- **Forward pass:** `'('` `(1,0)`, `'('` `(2,0)`, `')'` `(2,1)` $\implies$ `maxLen = 0`.
- **Backward pass:** `')'` `(0,1)`, `'('` `(1,1)` $\implies$ `left == right` $\implies$ `maxLen = 2`; `'('` `(2,1)` $\implies$ `left > right` $\implies$ reset `(0,0)`.
- Answer: `2`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N)$ — two simple linear passes over `S`.
- **Space Complexity:** $\mathcal{O}(1)$ auxiliary space.

---

## 6. Edge Cases

1. **Single Character (`"("` or `")"`):** Returns `0`.
2. **Monotone Brackets (`"(((("` or `"))))"`):** Never balances $\implies$ returns `0`.
3. **Broken Islands (`")()())"`):** Forward pass catches `"()()"` (length `4`) before resetting on the trailing `')'`.
4. **Full Valid String (`N = 3 * 10^6`):** Handled in $\mathcal{O}(1)$ extra memory with zero stack allocation.

---

## 7. Java Implementation

```java
class Solution {
    public int longestValidParentheses(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        int n = s.length();
        int maxLen = 0;

        // Left-to-right pass
        int left = 0, right = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }

            if (left == right) {
                maxLen = Math.max(maxLen, 2 * right);
            } else if (right > left) {
                left = 0;
                right = 0;
            }
        }

        // Right-to-left pass
        left = 0;
        right = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '(') {
                left++;
            } else {
                right++;
            }

            if (left == right) {
                maxLen = Math.max(maxLen, 2 * left);
            } else if (left > right) {
                left = 0;
                right = 0;
            }
        }

        return maxLen;
    }
}
```
