# Editorial: Minimal string (Codeforces 797C)

## Intuition

At any moment, the next character appended to the output string `u` must come from one of two places:
1. The **top of the stack `t`**, by popping immediately.
2. Some character **still remaining in the unread suffix of `s`**, by pushing characters from `s` onto `t` until that character is pushed and then popping it.

When should we pop the top character `c = t.peek()` immediately instead of waiting for something in the unread suffix of `s`?

Look at the minimum character remaining in `s`: call it `minRem`.
- If `c <= minRem`, then **no** character remaining in `s` can give a strictly smaller next character than `c`! Waiting can only push characters `>= c` on top of `c` (blocking `c` or tying with `c` while losing the opportunity to keep the smaller suffix character closer to the future). So popping `c` immediately is **always optimal**.
- If `c > minRem`, then there **is** a strictly smaller character `minRem` still in `s`. We should **keep pushing** until we reach and pop that smaller character first!

---

## Brute-Force vs Optimal Approach

- **Brute Force:**
  - Computing the minimum of the remaining suffix from scratch on each step takes $O(n^2)$ time, which times out for $n = 10^5$.
  - Backtracking over push/pop sequences is exponential ($C_n$, the $n$-th Catalan number).
- **Optimal Approach:**
  1. Precompute `sufMin[i] = min(s[i..n-1])` in a single right-to-left pass, with sentinel `sufMin[n] = (char)('z' + 1)`.
  2. Maintain a stack `t` (`char[] stack`). For `i = 0` to `n - 1`:
     - Push `s[i]` onto `stack`.
     - While `stack` is non-empty and `stack.peek() <= sufMin[i + 1]`: pop and append to `u`.
  3. Because `sufMin[n] = 'z' + 1` is larger than every lowercase letter `'a'..'z'`, the stack is automatically emptied at the end of the loop.

---

## Step-by-Step Proof

We prove by induction that each character popped to `u` matches the optimal lexicographically minimal string.

At the start of a decision with current stack `t` (top character `topChar`) and remaining unread string `s[i+1..n-1]` (whose minimum character is `sufMin[i+1]`):

- **Case 1: `topChar <= sufMin[i+1]`.**
  - Every character still in `s` is `>= topChar`, and every character deeper in the stack can only be reached by **first popping `topChar`**!
  - Therefore, any valid sequence starting from this state either outputs `topChar` next, or outputs some character `y >= topChar` from `s` next.
  - **Exchange argument:** If an optimal sequence outputs `y = topChar` from `s` instead of popping `topChar` from `t`, note that all characters pushed before reaching `y` remain on top of `topChar`. Popping `topChar` *now* and leaving `y` in `s` gives strictly more freedom (we can pop `topChar` immediately and still access `y` at the same relative point, or earlier/later if beneficial). Wait — verify with `"cab"`? No, `"a"` is in `s` so `topChar > sufMin`. Verify with `"aba"`: push `'a'`, `sufMin[1] = 'a'`, pop `'a'`; push `'b'`, `sufMin[2] = 'a'`, keep; push `'a'`, pop `'a'`, pop `'b'` $\implies$ `"aab"`. If we had kept the first `'a'`, pushed `'b'`, pushed `'a'`, popped `'a'`, popped `'b'`, popped `'a'`, we'd get `"aba"` > `"aab"`!
  - Hence popping `topChar` whenever `topChar <= sufMin[i+1]` is **always** optimal.

- **Case 2: `topChar > sufMin[i+1]`.**
  - Let `m = sufMin[i+1] < topChar` occur at some index `j >= i + 1` in `s`.
  - Pushing `s[i+1..j]` without popping `topChar` lets us immediately output `m` as the very next character of `u`, which is strictly smaller than `topChar`.
  - Since `m < topChar`, any sequence that pops `topChar` before outputting `m` is strictly lexicographically larger at this position. Thus we must **not** pop `topChar` yet.

---

## Dry-Run Example

Input: `s = "acdb"`
- `sufMin`: `['a', 'b', 'b', 'b', '{']` (`'{' = 'z' + 1`).
- `i = 0`: push `'a'`. `sufMin[1] = 'b'`. `'a' <= 'b'` $\implies$ pop `'a'`. `u = "a"`, `stack = []`.
- `i = 1`: push `'c'`. `sufMin[2] = 'b'`. `'c' <= 'b'` false. `stack = ['c']`.
- `i = 2`: push `'d'`. `sufMin[3] = 'b'`. `'d' <= 'b'` false. `stack = ['c', 'd']`.
- `i = 3`: push `'b'`. `sufMin[4] = '{'`.
  - Pop `'b'`, pop `'d'`, pop `'c'`.
  - `u = "abdc"`, `stack = []`.

Output: `"abdc"`.

---

## Edge-Case Analysis

1. **Single character (`"a"`, `"z"`):** Sentinel `'z' + 1` guarantees it pops immediately.
2. **All identical characters (`"aaaaa"`):** Every character pops immediately on push $\implies$ `"aaaaa"`.
3. **Already sorted (`"abcde"`):** Always pops immediately $\implies$ `"abcde"`.
4. **Strictly decreasing (`"edcba"`):** Everything stays on stack until `'a'` is pushed, then drains in reverse $\implies$ `"abcde"`.
5. **Equal tie (`stack.peek() == sufMin[i+1]`):** Must use `<=` (NOT `<`!) — using `<` fails on `"aba"` (would produce `"aba"` instead of `"aab"`).
6. **Sentinel value:** `'z' + 1` (`'{'`) is strictly greater than `'z'`, so all remaining characters drain cleanly at `i = n - 1` without needing a separate trailing `while` loop.

---

## Complexity Analysis

- **Time Complexity:** $O(|s|)$ — precomputing `sufMin` takes $O(n)$, and each character is pushed once and popped once.
- **Space Complexity:** $O(|s|)$ for `sufMin`, `stack`, and the output `StringBuilder`.

---

## Code Walk-Through

In `Solution.java`:
- Reads `s` using the byte-buffered `FastScanner`.
- Builds `char[] sufMin = new char[n + 1]` from right to left with `sufMin[n] = (char)('z' + 1)`.
- Runs the single pass over `i = 0..n-1` with a primitive `char[] stack` (avoiding `Deque<Character>` boxing overhead).
- Prints `res.toString()` using `PrintWriter` over `BufferedOutputStream`.
