# Editorial — Newspaper Headline (CF 91A)

## Problem Restatement

Given two lowercase strings `s1` ($1 \le |s_1| \le 10^4$) and `s2` ($1 \le |s_2| \le 10^6$), find the minimum integer $k \ge 1$ such that `s2` is a subsequence of `s1` repeated $k$ times, or `-1` if no such $k$ exists.

## Intuition

First, `s2` can be formed if and only if **every character occurring in `s2` also occurs at least once in `s1`**. If any character of `s2` is absent from `s1`, the answer is immediately `-1`.

When all characters exist in `s1`, we want to consume as many characters of `s2` as possible from each copy of `s1`. Think of maintaining a cursor `pos` inside the current copy of `s1`. When matching the next character `c` of `s2`, should we pick the *earliest* occurrence of `c` at or after `pos`?

Yes — matching `c` as early as possible keeps `pos` as small as possible, which strictly maximizes the remaining suffix of the current copy available to match subsequent characters of `s2`.

## Brute-Force vs. Optimal Approach

- **Brute Force:** Repeatedly scan forward in `s1` from `pos` for each character of `s2`, wrapping to a new copy when reaching the end. In the worst case (e.g., `s1 = "baaaa...a"`, `s2 = "bbbb...b"` or characters near the end of `s1`), each character of `s2` scans $O(|s_1|)$ positions, yielding $O(|s_1| \cdot |s_2|) \approx 10^{10}$ operations — far too slow.
- **Alternative (Binary Search):** Store sorted index lists `posList[26]` for each letter and use `upper_bound` to jump to the next occurrence. This runs in $O(|s_1| + |s_2| \log |s_1|)$, which passes comfortably.
- **Optimal (Next-Occurrence Automaton):** Precompute a table `next[i][c]` giving the smallest index $j \ge i$ such that `s1[j] == c`, or `-1` if no such $j$ exists.
  - Row `n1` is initialized to all `-1`.
  - Filling backwards for `i = n1 - 1` down to `0`: copy row `i + 1` into row `i`, then set `next[i][s1[i] - 'a'] = i`.
  - Each character of `s2` is then matched in **$O(1)$ time** with a single table lookup!

## Step-by-Step Proof (Greedy Exchange Argument)

Suppose an optimal matching uses `k*` copies of `s1` and matches `s2[0..m-1]` at global indices $p_0 < p_1 < \dots < p_{m-1}$ in `s1` repeated `k*` times. Let the greedy algorithm match them at global indices $g_0 < g_1 < \dots < g_{m-1}$.

We prove by induction that $g_i \le p_i$ for all $0 \le i < m$:
- **Base case ($i = 0$):** $g_0$ is the very first occurrence of `s2[0]` in the infinite repetition of `s1`, so $g_0 \le p_0$.
- **Inductive step:** Assume $g_{i-1} \le p_{i-1}$. Since $p_i > p_{i-1} \ge g_{i-1}$, index $p_i$ is a valid occurrence of `s2[i]` strictly after $g_{i-1}$. Because the greedy choice picks the *smallest* index strictly after $g_{i-1}$ matching `s2[i]`, we have $g_i \le p_i$.

In particular, $g_{m-1} \le p_{m-1}$, so the copy index used by greedy is $\lfloor g_{m-1} / |s_1| \rfloor + 1 \le \lfloor p_{m-1} / |s_1| \rfloor + 1 = k^*$. Thus greedy is optimal.

## Dry Run

`s1 = "abcd"` ($n_1 = 4$), `s2 = "dabc"`:

Table `next[i]` for `a, b, c, d`:
- `next[4]` = `{-1, -1, -1, -1}`
- `next[3]` = `{-1, -1, -1,  3}`
- `next[2]` = `{-1, -1,  2,  3}`
- `next[1]` = `{-1,  1,  2,  3}`
- `next[0]` = `{ 0,  1,  2,  3}`

Scan `s2`:
- Start: `copies = 1`, `pos = 0`.
- `c = 'd'`: `next[0]['d'] = 3 != -1` → `pos = 4`.
- `c = 'a'`: `next[4]['a'] == -1` → `copies = 2`, `pos = 0`; then `next[0]['a'] = 0` → `pos = 1`.
- `c = 'b'`: `next[1]['b'] = 1 != -1` → `pos = 2`.
- `c = 'c'`: `next[2]['c'] = 2 != -1` → `pos = 3`.

Final answer: `2`.

## Edge Cases

1. **Single character match:** `s1 = "a"`, `s2 = "a"` → `1`.
2. **Repeated single character:** `s1 = "a"`, `s2 = "aaaaa"` → `5`.
3. **Impossible character at start, middle, or end of `s2`:** Checking `next[0][c] == -1` catches it immediately and prints `-1`.
4. **Exact end boundary:** When `pos` becomes `n1` after matching the last character of `s2`, the loop terminates without incrementing `copies`. If another character follows, `next[n1][c] == -1` properly starts a new copy.
5. **Worst-case maximum answer:** `|s1| = 10^4`, `|s2| = 10^6` where consecutive characters in `s2` appear in strictly reverse order in `s1` forces a new copy on every single character, giving answer `1000000`.
6. **Large I/O:** Reading `s2` up to $10^6$ characters must avoid slow string concatenation; our `FastScanner` reads raw bytes directly into a `byte[]` buffer.

## Complexity Analysis

- **Time Complexity:** $O(\Sigma \cdot |s_1| + |s_2|)$, where $\Sigma = 26$. At worst $26 \cdot 10^4 + 10^6 \approx 1.26 \times 10^6$ operations.
- **Space Complexity:** $O(\Sigma \cdot |s_1| + |s_2|)$ for the `next` table ($\approx 1$ MB) and input byte arrays ($\approx 1$ MB).

## Code Walk-Through

1. Read `s1` and `s2` as `byte[]` tokens using a buffered `FastScanner`.
2. Build `int[][] next = new int[n1 + 1][26]` from `n1` down to `0` using `Arrays.fill` and `System.arraycopy`.
3. Validate that every byte `b` in `s2` has `next[0][b - 'a'] != -1`; otherwise output `-1` and exit.
4. Simulate greedily with `copies = 1` and `pos = 0`, wrapping to a new copy whenever `next[pos][c] == -1`, then advancing `pos = next[pos][c] + 1`.
5. Print `copies`.
