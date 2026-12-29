# Editorial — Powered Addition (CF 1338A)

## Problem Restatement

Given an array $a_1, \dots, a_n$, find the smallest integer $T \ge 0$ such that we can add an arbitrary integer $d_i \in [0, 2^T - 1]$ to each $a_i$ independently to make the resulting array $b_i = a_i + d_i$ non-decreasing ($b_1 \le b_2 \le \dots \le b_n$).

## Intuition

Over seconds $x = 1, 2, \dots, T$, we can independently decide for each index $i$ whether to add $2^{x-1}$ to $a_i$. Since every integer $d_i \in \{0, 1, \dots, 2^T - 1\}$ has a unique $T$-bit binary representation, **choosing subsets across $T$ seconds is completely equivalent to choosing any integer $d_i \in [0, 2^T - 1]$ independently for each index $i$.**

Now, to minimize the maximum required addition $\max_i d_i$, we should make each final value $b_i$ **as small as possible** while keeping $b_i \ge a_i$ and $b_i \ge b_{i-1}$. That gives the unique minimum valid target array:

$$b_i = \max(a_1, a_2, \dots, a_i) = \text{prefixMax}[i].$$

## Brute-Force vs. Optimal Approach

- **Binary Search on $T$:** For each candidate $T \in [0, 31]$, verify whether $\max_i (\text{prefixMax}[i] - a_i) \le 2^T - 1$. Works in $O(n \log V)$.
- **Optimal Single-Pass Approach:**
  1. Compute `maxDiff` $= \max_{1 \le i \le n} (\text{prefixMax}[i] - a_i)$ in one pass using `long` arithmetic.
  2. If `maxDiff == 0`, return `0`.
  3. Otherwise, return the smallest $T$ such that $2^T - 1 \ge \text{maxDiff}$, i.e., $2^T > \text{maxDiff}$, which is precisely the bit-length of `maxDiff`:
     $$T = 64 - \text{Long.numberOfLeadingZeros}(\text{maxDiff}).$$

## Step-by-Step Proof

Let $D = \max_{1 \le i \le n} (\text{prefixMax}[i] - a_i)$.

- **Sufficiency:** Set $b_i = \text{prefixMax}[i]$. Clearly $b$ is non-decreasing, and for every $i$, $d_i = b_i - a_i \in [0, D]$. With $T$ equal to the bit-length of $D$ (or $0$ if $D = 0$), we have $2^T - 1 \ge D \ge d_i$, so every $d_i$ can be formed in seconds $1 \dots T$.
- **Necessity:** Let $j$ be an index achieving $D = \text{prefixMax}[j] - a_j$, and let $k \le j$ be an index with $a_k = \text{prefixMax}[j]$. In any valid non-decreasing final array $b$:
  $$b_j \ge b_k \ge a_k = \text{prefixMax}[j],$$
  so $d_j = b_j - a_j \ge \text{prefixMax}[j] - a_j = D$. Since $d_j \le 2^T - 1$, we must have $2^T - 1 \ge D$. Thus no smaller $T$ works.

## Dry Run

`a = [1, 7, 6, 5]`:
- Start: `maxVal = 1`, `maxDiff = 0`.
- `i = 1`, `a[1] = 7`: `7 >= 1` → `maxVal = 7`.
- `i = 2`, `a[2] = 6`: `6 < 7` → `maxDiff = max(0, 7 - 6) = 1`.
- `i = 3`, `a[3] = 5`: `5 < 7` → `maxDiff = max(1, 7 - 5) = 2`.
- `maxDiff = 2` (binary `10`, bit-length `2`) → `64 - Long.numberOfLeadingZeros(2L) = 2`.

## Edge Cases

1. **`n = 1`:** Always `0`.
2. **Already non-decreasing / all equal:** `maxDiff = 0` → `0`.
3. **Maximum negative-to-positive drop:** `a = [10^9, -10^9]` gives `maxDiff = 2 * 10^9`. Since $2^{30} = 1{,}073{,}741{,}824 \le 2 \cdot 10^9 < 2^{31}$, answer is `31`.
4. **Exact power-of-2 boundaries:**
   - `maxDiff = 1` → `1` ($2^1 - 1 = 1$)
   - `maxDiff = 2` → `2` ($2^1 - 1 = 1 < 2 \le 3$)
   - `maxDiff = 3` → `2` ($2^2 - 1 = 3$)
   - `maxDiff = 4` → `3` ($2^2 - 1 = 3 < 4 \le 7$)
   - `maxDiff = 7` → `3`
   - `maxDiff = 8` → `4`
   - `maxDiff = 2^30 - 1` → `30`
   - `maxDiff = 2^30` → `31`
5. **Signed overflow safety:** Using `long` for `maxVal` and `maxDiff` guarantees `maxVal - a[i]` never overflows even for extreme differences.

## Complexity Analysis

- **Time Complexity:** $O(\sum n)$.
- **Space Complexity:** $O(1)$ auxiliary space beyond input buffering.

## Code Walk-Through

1. Read `t`, then for each test case read `n` and the first element `maxVal = fs.nextLong()`.
2. Initialize `maxDiff = 0L`.
3. For the remaining `n - 1` elements `val`:
   - If `val < maxVal`, update `maxDiff = Math.max(maxDiff, maxVal - val)`.
   - Else update `maxVal = val`.
4. Output `maxDiff == 0L ? 0 : 64 - Long.numberOfLeadingZeros(maxDiff)`.
