# Editorial — Get an Even String (CF 1660C)

## Problem Restatement

Given a lowercase string $s$, delete the minimum number of characters so that the remaining subsequence has the form $c_1 c_1 c_2 c_2 \dots c_k c_k$. Equivalently, **maximize** $2k$ (the number of kept characters), and output $|s| - 2k$.

## Intuition

We are choosing the maximum number of **non-overlapping** pairs of identical characters $(l_1, r_1), (l_2, r_2), \dots, (l_k, r_k)$ such that:

$$l_1 < r_1 < l_2 < r_2 < \dots < l_k < r_k \quad \text{and} \quad s[l_j] = s[r_j].$$

Every valid pair can be viewed as a closed interval $[l_j, r_j]$. This is literally the classic **activity selection (interval scheduling maximization)** problem! Picking the interval that **finishes earliest** always leaves the largest possible remaining suffix for future pairs.

## Brute-Force vs. Optimal Approach

- **DP Approach:** Let `dp[i]` be the maximum length of an even subsequence inside prefix `s[0..i-1]`, tracking `last[c]` as the most recent index of character `c`.
  - Either skip `s[i]`: `dp[i+1] = dp[i]`.
  - Or pair `s[i]` with `last[s[i]]`: `dp[i+1] = max(dp[i+1], dp[last[s[i]]] + 2)`.
  - Time: $O(|s|)$, Space: $O(|s| + \Sigma)$.
- **Optimal Greedy Approach:** Scan `s` from left to right maintaining a `boolean[26]` array `seen` of characters encountered since the previous completed pair:
  - If `seen[c]` is already `true`, we have just found the earliest possible closing endpoint `r` of a valid pair `(l, r)` for character `c` (and in fact the earliest closing endpoint of *any* valid pair in the remaining suffix!).
  - We immediately take this pair (`kept += 2`) and reset `seen` to all `false`, because all indices strictly before `r` are forbidden for future disjoint pairs.
  - Otherwise, mark `seen[c] = true`.
  - Answer is `s.length - kept`.

## Step-by-Step Proof (Greedy Exchange)

Let $r_1$ be the smallest index in $s$ such that some character $s[r_1]$ already occurred at some index $l_1 < r_1$. Suppose an optimal set of disjoint equal pairs is $(a_1, b_1), (a_2, b_2), \dots, (a_k, b_k)$ with $b_1 < b_2 < \dots < b_k$.

By the minimality of $r_1$, we must have $r_1 \le b_1 < a_2$. Therefore, replacing $(a_1, b_1)$ with $(l_1, r_1)$ yields a valid set of $k$ disjoint equal pairs that still does not overlap $(a_2, b_2)$. Repeating this argument on the suffix $(r_1, |s|-1]$ proves that the greedy algorithm finds a maximum-size set of pairs.

## Dry Run

`s = "aabbdabdccc"` (length 11):
- `a`: `seen = {a}`
- `a`: already seen! `kept = 2`, reset `seen = {}`
- `b`: `seen = {b}`
- `b`: already seen! `kept = 4`, reset `seen = {}`
- `d`: `seen = {d}`
- `a`: `seen = {d, a}`
- `b`: `seen = {d, a, b}`
- `d`: already seen! `kept = 6`, reset `seen = {}`
- `c`: `seen = {c}`
- `c`: already seen! `kept = 8`, reset `seen = {}`
- `c`: `seen = {c}`

Answer = `11 - 8 = 3`.

## Edge Cases

1. **Single character (`"a"`):** No pair can form → `kept = 0`, answer = `1`.
2. **Length 2 equal (`"aa"`):** `kept = 2`, answer = `0`.
3. **Length 2 distinct (`"ab"`):** `kept = 0`, answer = `2`.
4. **All distinct characters (`"zyx"`):** `kept = 0`, answer = `3`.
5. **All identical characters:** Even length `n` gives `0`; odd length `n` gives `1`.
6. **Nested pairs (`"abccba"`):** Greedy picks `"cc"` at index 3, leaving `"ba"` (no pair), answer = `4` — which is optimal because `"aa"` and `"bb"` cannot be placed consecutively as disjoint adjacent pairs (`"abba"` is a palindrome, NOT an even string!).
7. **Many small test cases:** With $t = 10^4$, allocating/clearing `boolean[26]` is only $26 \cdot 10^4 = 2.6 \times 10^5$ operations total.

## Complexity Analysis

- **Time Complexity:** $O(\sum |s| + \Sigma \cdot \text{pairs}) = O(\sum |s|)$ (since each `Arrays.fill(seen, false)` runs at most $\lfloor |s|/2 \rfloor$ times and costs $\Sigma = 26$; in fact, total work is bounded by $13 \cdot \sum |s|$ — even faster, using a single `int seenMask` bitmask turns every reset into `seenMask = 0` in strict $O(1)$!).
- **Space Complexity:** $O(\Sigma) = O(1)$ auxiliary space beyond input buffering.

## Code Walk-Through

Our `Solution.java` follows the clean `boolean[26]` array approach:
1. Reuse a single `boolean[26] seen` array across all test cases, calling `Arrays.fill(seen, false)` at the start of each test case.
2. For each byte `b` of `s`, compute `c = b - 'a'`.
3. If `seen[c]`, add `2` to `kept` and reset `seen`; else set `seen[c] = true`.
4. Print `s.length - kept`.
