# Editorial: Number Reduction (Codeforces 1765N)

## Intuition

Every valid result has the **exact same number of digits**: $L = |x| - k$. For positive integers of the same length (with no leading zeros), minimizing the **numeric value** is 100% identical to minimizing the **lexicographic order**.

There is only one twist compared to the classic "Remove $k$ Digits" problem: the **first digit cannot be `'0'`**. Every subsequent digit (positions $1$ through $L - 1$) **is** allowed to be `'0'`.

This suggests a clean two-phase greedy algorithm:
1. **Phase 1 (Lock the first digit):** Choose the smallest **non-zero** digit achievable as the first character (i.e. within indices `[0, k]`), breaking ties by picking the **leftmost** occurrence. Delete everything before it.
2. **Phase 2 (Standard monotonic stack):** With the first digit locked so it can never be popped, greedily remove up to `remK` digits from the remaining suffix using an increasing monotonic stack, where `'0'` is completely allowed!

---

## Brute-Force vs Optimal Approach

- **Brute Force:**
  - Choosing the minimum digit in a sliding window for each output position takes $O(n \cdot k)$ naively, or $O(n \log n)$ with a segment tree / RMQ / 10 queues.
  - That works, or we can do it cleanly in **$O(n)$** with zero extra data structures!
- **Optimal Approach ($O(|x|)$):**
  1. Scan `i` from `0` to `k`. Track `bestPos` with the minimum digit `x[i]` such that `x[i] != '0'` (strict `<` keeps the leftmost tie).
  2. Set `remK = k - bestPos`, initialize `stack[0] = x[bestPos]`, `top = 1`.
  3. For each `i` from `bestPos + 1` to `n - 1`:
     - While `top > 1 && remK > 0 && stack[top - 1] > x[i]`, pop (`top--; remK--;`).
     - Push `stack[top++] = x[i]`.
  4. Output the first `n - k` characters of `stack`.

---

## Step-by-Step Proof

1. **Optimality of Phase 1:**
   - Any digit at index `i > k` cannot become the first digit because bringing it to position 0 requires deleting `i > k` preceding digits.
   - Any `'0'` in `[0, k]` cannot become the first digit because leading zeros are forbidden.
   - Since `x` has no leading zeros, `x[0] != '0'`, so at least one valid candidate always exists in `[0, k]`.
   - Minimizing the most significant digit strictly beats any choice with a larger first digit regardless of all remaining digits.
   - **Why tie-break leftmost?** Suppose `x[p] == x[q]` is the minimum non-zero digit in `[0, k]` with `p < q <= k`. Any valid subsequence starting at `q` is also a valid subsequence starting at `p` (we can simply skip indices `p+1..q` using the exact same total deletion budget). Therefore starting at `p` gives a superset of valid suffixes, so its optimum is at least as good.

2. **Optimality of Phase 2:**
   - Once `stack[0] = x[bestPos]` is fixed (and never popped because of `top > 1`), the remaining task is: delete **exactly** `remK = k - bestPos` digits from `x[bestPos+1..n-1]` to produce the lexicographically smallest string of length `n - k - 1`.
   - `'0'` is now freely allowed at every position in the remaining suffix.
   - Standard exchange argument for the monotonic stack: whenever `stack[top - 1] > x[i]` and we still have deletion budget `remK > 0`, deleting `stack[top - 1]` puts a strictly smaller character `x[i]` in an earlier position, strictly reducing the lexicographic value.
   - If the loop finishes with `remK > 0`, then `stack[1..top-1]` is already non-decreasing, so deleting the last `remK` characters (equivalently outputting only `stack[0..n-k-1]`) is optimal.

---

## Dry-Run Example

Test case: `x = "7808652", k = 3` (`n = 7`, target length `n - k = 4`).
- **Phase 1:** Inspect indices `[0, 3]` = `7, 8, 0, 8`.
  - Ignore `'0'` at index 2.
  - Smallest non-zero is `'7'` at `bestPos = 0`.
  - `remK = 3 - 0 = 3`, `stack = ['7']`, `top = 1`.
- **Phase 2:** Process `i = 1..6`:
  - `i=1 ('8')`: push $\implies$ `['7', '8']`, `remK=3`.
  - `i=2 ('0')`: pop `'8'` (`remK=2`), stop since `top == 1`! Push `'0'` $\implies$ `['7', '0']`.
  - `i=3 ('8')`: push $\implies$ `['7', '0', '8']`.
  - `i=4 ('6')`: pop `'8'` (`remK=1`), stop since `'0' <= '6'`. Push `'6'` $\implies$ `['7', '0', '6']`.
  - `i=5 ('5')`: pop `'6'` (`remK=0`). Push `'5'` $\implies$ `['7', '0', '5']`.
  - `i=6 ('2')`: `remK == 0`, push `'2'` $\implies$ `['7', '0', '5', '2']`.
- Output first `4` characters: `"7052"`.

---

## Edge-Case Analysis

1. **Leading zero trap (`10002, k = 1`):** Phase 1 picks `'1'` at index 0 (`'0'` skipped). Phase 2 sees `0,0,0,2`, never pops, then trims to length `4` $\implies$ `"1000"`.
2. **Skipping zeros to reach a smaller non-zero digit (`5012, k = 2`):** Phase 1 inspects `[0, 2]` (`5, 0, 1`) and picks `'1'` at index 2 (`remK = 0`) $\implies$ `"12"`.
3. **Cannot reach past zeros (`50012, k = 2`):** Phase 1 inspects `[0, 2]` (`5, 0, 0`) and picks `'5'` at index 0 (`remK = 2`) $\implies$ `"500"`.
4. **`k = 0`:** Phase 1 picks index 0, `remK = 0`, returns `x` unchanged.
5. **`k = |x| - 1`:** Returns the smallest single non-zero digit in `x`.
6. **Large `t` ($t = 10^5$):** Reusing a single `char[] stack = new char[500005]` avoids allocating a new 500KB array on every test case! (Allocating `new char[n]` per test case is fine here since $\sum |x| \le 5 \cdot 10^5$, and reusing `stack` is even faster and uses minimal GC.)

---

## Complexity Analysis

- **Time Complexity:** $O(|x|)$ per test case (every character is pushed onto `stack` once and popped at most once). Overall $O(\sum |x|)$.
- **Space Complexity:** $O(\max |x|)$ reusable stack buffer.

---

## Code Walk-Through

In `Solution.java`:
- Fast byte-buffered input reads `t`, then each `(x, k)` pair.
- Phase 1 scans `[0..k]` for the leftmost smallest non-zero character `bestDigit` at `bestPos`.
- `stack[0]` is initialized with `bestDigit` and protected by `top > 1` in the `while` condition.
- Phase 2 runs the monotonic stack loop over `bestPos + 1 .. n - 1`.
- `output.append(stack, 0, n - k).append('\n')` trims any leftover non-decreasing tail in $O(n - k)$ without extra string copying.
