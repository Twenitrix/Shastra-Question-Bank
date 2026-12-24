# Editorial: Count Palindromic Substrings

## Difficulty
Medium

## Prerequisites
- Strings & Palindromes
- Expand Around Center / Manacher's Algorithm

---

## Problem Summary
Given a string $S$ of length $N$ ($1 \le N \le 5000$), count all pairs $(l, r)$ with $0 \le l \le r < N$ such that the substring $S[l \dots r]$ is a palindrome.

---

## Brute-Force vs. Optimal Approaches

### 1. Brute-Force ($O(N^3)$)
Enumerate all $O(N^2)$ pairs $(l, r)$ and check if $S[l \dots r]$ is a palindrome in $O(r - l + 1)$ time.
- At $N = 5000$, this performs $\approx \frac{5000^3}{6} \approx 2 \times 10^{10}$ character comparisons — far too slow (TLE).

### 2. Expand Around Center ($O(N^2)$ time, $O(1)$ space)
Every palindrome expands symmetrically from a center:
- **Odd-length palindromes:** centered at each character $i$ ($0 \le i < N$).
- **Even-length palindromes:** centered between characters $i$ and $i + 1$ ($0 \le i < N - 1$).

For each of the $2N - 1$ centers, expand outward while $S[L] == S[R]$, incrementing the count on each match.
- Worst-case operations (e.g., `"aaaa...a"`): $\approx \frac{N^2}{2} = 1.25 \times 10^7$, which passes comfortably for $N \le 5000$.

### 3. Optimal Approach: Manacher's Algorithm ($O(N)$ time, $O(N)$ space)
Can we solve this in **linear time** $O(N)$ regardless of string size? **Yes — using Manacher's Algorithm!**

#### Step 1: Unify Odd and Even Centers
Transform $S$ of length $N$ into a padded array $T$ of length $M = 2N + 1$ by inserting a sentinel character `'#'` before, between, and after every character of $S$:
$$S = \text{"aba"} \implies T = \text{"\#a\#b\#a\#"}$$
Now **every** palindrome in $S$ (odd or even length) corresponds to an odd-length palindrome centered at some index $i$ in $T$.

Let `p[i]` be the **palindrome radius** around $i$ in $T$: the maximum integer $r \ge 0$ such that $T[i - r \dots i + r]$ is a palindrome.

#### Step 2: How Many Palindromes in $S$ Does Center $i$ Contribute?
- If $i$ is odd (`T[i]` is a letter of $S$): valid radii matching real characters correspond to `r = 1, 3, ..., p[i]` (where `T[i - r .. i + r]` starts and ends at `'#'`), giving `(p[i] + 1) / 2` palindromic substrings of odd length.
- If $i$ is even (`T[i] == '#'`): valid radii matching real characters correspond to `r = 2, 4, ..., p[i]`, giving `p[i] / 2 = (p[i] + 1) / 2` palindromic substrings of even length (since `p[i]` is always even when `T[i] == '#'`).

In **both** cases, center $i$ contributes exactly:
$$\left\lfloor \frac{p[i] + 1}{2} \right\rfloor$$
palindromic substrings to the total answer!

#### Step 3: Linear-Time Mirror Reuse
Maintain the rightmost palindrome discovered so far, with center `center` and right boundary `right = center + p[center]`.
When processing index `i`:
- If `i < right`, its mirror index across `center` is `mirror = 2 * center - i`.
- By symmetry inside `[center - p[center], right]`, we can immediately initialize:
  $$p[i] = \min(\text{right} - i,\; p[\text{mirror}])$$
- Attempt to expand `p[i]` further while `T[i - p[i] - 1] == T[i + p[i] + 1]`.
- Whenever `i + p[i] > right`, update `center = i` and `right = i + p[i]`.

Because `right` only increases monotonically from $0$ to $M - 1$, the total number of character comparisons across all expansions is $O(N)$.

---

## Edge Cases
1. **Single character (`|S| = 1`, e.g. `"a"`):** `T = "#a#"`, `p = [0, 1, 0]`, answer = `1`.
2. **All identical characters (e.g. `"aaa...a"` of length $N$):** Maximum answer $\frac{N(N + 1)}{2} = 12{,}502{,}500$ for $N = 5000$.
3. **All distinct characters (e.g. `"abc"`):** Minimum answer $= N$.
4. **Even-length palindromes (e.g. `"abba"`):** Handled uniformly by `'#'` centers without a separate pass.

---

## Dry Run on Sample 1
Input: `S = "aaa"` $\implies T = \text{"\#a\#a\#a\#"}$ ($M = 7$)

| `i` | `T[i]` | `p[i]` | `(p[i] + 1) / 2` | Palindromes in $S$ |
|---:|:---:|---:|---:|:---|
| 0 | `#` | 0 | 0 | — |
| 1 | `a` | 1 | 1 | `"a"` (0) |
| 2 | `#` | 2 | 1 | `"aa"` (0..1) |
| 3 | `a` | 3 | 2 | `"a"` (1), `"aaa"` (0..2) |
| 4 | `#` | 2 | 1 | `"aa"` (1..2) |
| 5 | `a` | 1 | 1 | `"a"` (2) |
| 6 | `#` | 0 | 0 | — |

Sum = $0 + 1 + 1 + 2 + 1 + 1 + 0 = \mathbf{6}$.

---

## Complexity Analysis
- **Time Complexity:** $O(|S|)$ — each character expansion advances `right` by $1$, and `right` never decreases.
- **Space Complexity:** $O(|S|)$ — arrays `t` and `p` of size $2|S| + 1$.

---

## Code Walk-Through (`Solution.java`)
1. Read `s` using `FastScanner.nextToken()` (dynamically sized `StringBuilder`).
2. Construct `char[] t` of length `2 * n + 1` alternating `'#'` and `s.charAt(i)`.
3. Run Manacher's loop with `center`, `right`, and `int[] p`.
4. Accumulate `ans += (p[i] + 1) / 2` into a `long` and print `ans`.
