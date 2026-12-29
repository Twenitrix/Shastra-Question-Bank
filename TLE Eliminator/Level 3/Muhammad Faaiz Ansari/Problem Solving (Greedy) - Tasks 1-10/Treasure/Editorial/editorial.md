# Editorial: Treasure

- **Problem:** [Codeforces 494A — Treasure](https://codeforces.com/problemset/problem/494/A)
- **Difficulty / Topic:** Greedy, Bracket Sequences, Prefix Balance
- **Time Complexity:** `O(|s|)`
- **Space Complexity:** `O(|s|)` (to store input string; `O(1)` auxiliary)

## Intuition

Every `'#'` must be replaced by **at least `1`** closing bracket `')'`.

Notice a key property of valid bracket sequences:
- Replacing a `'#'` with **more** `')'` characters decreases the prefix balance at that position and at every position to its right.
- Therefore, if we have surplus closing brackets to distribute among the `hashes` occurrences of `'#'`, **pushing all extra `')'` onto the very last `'#'`** makes every prefix before `lastHash` as high (and thus as safe from dipping below `0`) as possible!

Also, because the final balance of the entire string must equal `0`, the **sum** of the numbers replacing all `'#'` characters is completely fixed:
```
sum = open - close
```
Putting `1` on each of the first `hashes - 1` occurrences forces the last `'#'` to absorb:
```
lastVal = open - close - (hashes - 1)
```

> **Note:** Codeforces accepts **any** valid replacement sequence. Placing `1` on every `'#'` before `lastHash` and all surplus (`lastVal`) on `lastHash` is guaranteed to succeed whenever *any* valid replacement exists.

## Brute-Force vs. Optimal Approach

- **Brute-Force / DP:** Trying all ways to assign positive integers summing to `open - close` across up to `10^5` `'#'` positions is exponential (or `O(n^2)` DP), far too slow for `|s| <= 10^5`.
- **Optimal Greedy Verification:**
  1. Count `open`, `close`, `hashes`, and record `lastHash` (index of the last `'#'`).
  2. Compute `lastVal = open - close - (hashes - 1)`. If `hashes == 0` or `lastVal < 1`, output `-1`.
  3. Simulate the prefix balance `bal` from left to right:
     - `'('` -> `bal++`
     - `')'` -> `bal--`
     - `'#'` at `i < lastHash` -> `bal--` (replace with `1`)
     - `'#'` at `i == lastHash` -> `bal -= lastVal` (replace with `lastVal`)
     If `bal < 0` at any point, output `-1`.
  4. If the final balance is `!= 0`, output `-1`.
  5. Otherwise print `1` exactly `hashes - 1` times, followed by `lastVal`, one per line.

## Proof of Correctness

Let `x_1, x_2, ..., x_h` be **any** valid replacement (`x_j >= 1` for all `j`), and let `y_1 = y_2 = ... = y_{h-1} = 1`, `y_h = open - close - (h - 1)` be our greedy assignment.

1. Since `sum(x_j) = open - close = sum(y_j)` and `x_j >= 1 = y_j` for all `j < h`, we have:
   - `y_h = x_h + sum_{j=1..h-1} (x_j - 1) >= x_h >= 1`.
   - For every prefix index `i` **strictly before** `lastHash`, the number of `')'` assigned in `y` is at most the number assigned in `x` (since `y_j = 1 <= x_j`). Hence `bal_y(i) >= bal_x(i) >= 0`.
   - For every prefix index `i` **at or after** `lastHash`, all `'#'` characters have already occurred, and `sum(y) = sum(x)`, so `bal_y(i) = bal_x(i) >= 0`.
   - At the end of the string, `bal_y(n - 1) = bal_x(n - 1) = 0`.
2. Therefore, if **any** valid assignment `x` exists, our greedy assignment `y` is also guaranteed to be valid. Conversely, if `y` fails (either `lastVal < 1` or some prefix has `bal_y(i) < 0`), no valid assignment can exist, so `-1` is exact.

## Dry-Run Examples

- **`"(((#)((#"`:** `open = 5`, `close = 1`, `hashes = 2`, `lastHash = 7`. `lastVal = 5 - 1 - 1 = 3`.
  - Trace: `1, 2, 3, 2, 1, 2, 3, 0` — never negative, ends at `0` -> output `1`, `3` (gives `((())(()))`).
- **`"((#)#"`:** `open = 2`, `close = 1`, `hashes = 2`. `lastVal = 2 - 1 - 1 = 0 < 1` -> output `-1`.
- **`"(((#)))#"`:** `open = 3`, `close = 3`, `hashes = 2`. `lastVal = 3 - 3 - 1 = -1 < 1` -> output `-1`.
- **`"(((#)(#)"`:** `open = 4`, `close = 2`, `hashes = 2`. `lastVal = 4 - 2 - 1 = 1`.
  - Trace: `1, 2, 3, 2, 1, 2, 1, 0` — never negative, ends at `0` -> output `1`, `1`.
- **`"((#))("`:** `open = 3`, `close = 2`, `hashes = 1`, `lastHash = 2`. `lastVal = 3 - 2 - 0 = 1`.
  - Trace: `1, 2, 1, 0, -1` -> negative dip after last `'#'` -> output `-1`!

## Edge Cases

- **Single `'#'`:** `"#"` -> `open = 0, close = 0, hashes = 1, lastVal = 0 < 1` -> `-1`.
- **Leading `'#'`:** `"#((#)"` -> balance at index `0` is `-1` -> `-1`.
- **Global deficit:** `"((#)#"` -> `lastVal = 0` -> `-1`.
- **Late negative dip after last `'#'`:** `"((#))("` or `50000 '(' + '#' + 49998 ')' + '('` -> total counts pass, but prefix simulation catches `bal < 0` -> `-1`.
- **All `'#'`:** `100000` copies of `'#'` -> `-1`.
- **Maximum length (`|s| = 10^5`):** Handled cleanly in linear time with a buffered `FastScanner` and `PrintWriter`.

## Complexity Analysis

- **Time Complexity:** `O(|s|)` — two linear scans over `s`, plus printing `hashes <= |s|` lines.
- **Space Complexity:** `O(|s|)` to store the input string.

## Code Walk-Through

1. Read `s` using `FastScanner`.
2. Scan `s` once to compute `open`, `close`, `hashes`, and `lastHash`.
3. Compute `lastVal = open - close - (hashes - 1)`; if `hashes == 0 || lastVal < 1`, print `-1` and exit.
4. Scan `s` a second time tracking `bal`, subtracting `lastVal` at `lastHash` and `1` at every other `'#'`. If `bal < 0` at any index or `bal != 0` at the end, print `-1` and exit.
5. Output `1` (`hashes - 1` times) followed by `lastVal`, one per line, via `PrintWriter`.
