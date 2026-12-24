# Editorial: Longest Streak Character

## 1. Conceptual Overview

We want to find the longest contiguous run of identical characters in a string $S$, breaking ties in favor of the run that appears earliest (lowest starting index) in $S$.

Because we only ever need to compare adjacent characters $S[i]$ and $S[i - 1]$ to extend or reset the current run, the problem can be solved in a single left-to-right pass using constant extra memory.

---

## 2. Brute-Force vs. Optimal Approach

### Brute-Force Approach
For every starting index $i \in [0, |S| - 1]$, advance an inner pointer $j$ while $S[j] = S[i]$ to measure the streak starting at $i$. Track the maximum length found so far, updating only on strictly greater length (`len > bestLen`).
- **Time Complexity:** $O(|S|^2)$ in the worst case (for example, when $S$ consists of $10^6$ identical characters, the inner loop runs $\approx 5 \times 10^{11}$ times), causing **Time Limit Exceeded (TLE)**.
- **Space Complexity:** $O(1)$ auxiliary space.

### Optimal Approach (Single Linear Scan)
Maintain:
- `bestChar` and `bestLen` initialized from $S[0]$ (`bestChar = S[0]`, `bestLen = 1`).
- `curChar` and `curLen` representing the active streak ending at the current index (`curChar = S[0]`, `curLen = 1`).

For each index $i = 1, 2, \dots, |S| - 1$:
- If $S[i] = \text{curChar}$, increment `curLen`.
- Otherwise, reset `curChar = S[i]` and `curLen = 1`.
- If `curLen > bestLen`, update `bestLen = curLen` and `bestChar = curChar`.

Because we scan strictly from left to right and only replace `bestChar` when `curLen > bestLen` (strict inequality `>`), any tie in maximum length automatically preserves the earliest-starting streak.

- **Time Complexity:** $O(|S|)$ — every character is inspected once.
- **Space Complexity:** $O(1)$ extra space (aside from holding the input string).

---

## 3. Step-by-Step Intuition

1. Every maximal contiguous run in $S$ is visited contiguously when scanning left to right.
2. During a run of identical characters, `curLen` grows by `1` at every step until it reaches the full length of that run.
3. The first time `curLen` achieves a new global maximum, `curLen > bestLen` triggers and records both the length and character of that run.
4. Any subsequent run of equal length reaches `curLen == bestLen`, which fails `curLen > bestLen`, guaranteeing the earliest-start tie-break rule without storing starting indices.

---

## 4. Edge Cases

1. **Single-character string (`|S| = 1`):** Loop from `i = 1` does not execute; initializes to `S[0]` and `1`, outputting `S[0] 1`.
2. **All distinct characters (`abc...`):** `curLen` stays `1`; `bestLen` remains `1` with `bestChar = S[0]`.
3. **All identical characters (`aaaa...a`):** `curLen` reaches `|S|`; outputs `S[0] |S|`.
4. **Multiple streaks of equal maximum length:** Strict `>` keeps the first occurrence (`zzzzzzaaaaaa` -> `z 6`, not `a 6`).
5. **Large input (`|S| = 10^6`):** Buffered `FastScanner` reads the full string quickly without hitting scanner/regex overhead.

---

## 5. Dry Run on Sample 1

Input: `S = "aabbbcc"` (indices `0..6`)

Initialize: `bestChar = 'a'`, `bestLen = 1`, `curChar = 'a'`, `curLen = 1`

- `i = 1` (`'a'`): matches `'a'` -> `curLen = 2`. `2 > 1` -> `bestLen = 2, bestChar = 'a'`.
- `i = 2` (`'b'`): new char -> `curChar = 'b'`, `curLen = 1`. `1 > 2` false.
- `i = 3` (`'b'`): matches `'b'` -> `curLen = 2`. `2 > 2` false.
- `i = 4` (`'b'`): matches `'b'` -> `curLen = 3`. `3 > 2` -> `bestLen = 3, bestChar = 'b'`.
- `i = 5` (`'c'`): new char -> `curChar = 'c'`, `curLen = 1`. `1 > 3` false.
- `i = 6` (`'c'`): matches `'c'` -> `curLen = 2`. `2 > 3` false.

Final Output: `b 3`.

---

## 6. Code Walk-Through

1. `FastScanner.nextToken()` reads the single string token `s` using a `64 KB` byte buffer.
2. `bestChar` and `curChar` start at `s.charAt(0)`, with `bestLen = 1` and `curLen = 1`.
3. A single `for` loop iterates `i` from `1` to `s.length() - 1`, updating `curLen` and conditionally updating `bestLen` and `bestChar`.
4. `PrintWriter` outputs `bestChar + " " + bestLen` and flushes once.
