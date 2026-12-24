# Editorial: Best Window Sum

## Difficulty
Easy

## Prerequisites
- Sliding Window Technique
- 64-bit Integer Arithmetic (`long`)

---

## Problem Summary
Given an array $A$ of $N$ integers ($|A_i| \le 10^9$) and an integer $K$ ($1 \le K \le N \le 10^6$), find the maximum sum among all $N - K + 1$ contiguous subarrays of length $K$.

---

## Brute-Force vs. Optimal Approach

### Brute-Force Approach
For every starting index $i$ from $0$ to $N - K$, sum the $K$ elements $A[i \dots i + K - 1]$ and track the maximum.
- **Time Complexity:** $O((N - K + 1) \cdot K)$, which reaches $2.5 \times 10^{11}$ operations when $N = 10^6, K = 5 \times 10^5$ — far too slow.

### Optimal Approach: Fixed-Size Sliding Window with Circular Buffer
Suppose we know the sum $S_i$ of the window ending at index $i - 1$:
$$S_i = A[i - K] + A[i - K + 1] + \dots + A[i - 1]$$
When we slide the window one step to the right to end at index $i$:
- The leftmost element $A[i - K]$ leaves the window.
- The new element $A[i]$ enters the window.

Thus, the new window sum can be updated in **$O(1)$** time:
$$S_{\text{new}} = S_{\text{old}} - A[i - K] + A[i]$$

Moreover, we do **not** even need to keep the entire array $A$ of size $N$ in memory! By maintaining a circular buffer `win` of size $K$:
- Position `i % K` holds the element $A[i - K]$ that is about to exit the window.
- After subtracting `win[i % K]` and adding the newly read value `val`, we overwrite `win[i % K] = val`.

This achieves **$O(N)$ time** and only **$O(K)$ space** (streaming input on the fly).

---

## Key Pitfalls & Edge Cases
1. **Integer Overflow (`int` vs `long`):**
   With $N, K$ up to $10^6$ and $|A_i| \le 10^9$, a window sum can be as large as $+10^{15}$ or as small as $-10^{15}$. Always use a 64-bit `long` for the running sum and the best answer.
2. **Initializing `best` to `0` (Wrong!):**
   If all numbers are negative (as in Sample 2: `-1 -2 -3`), initializing `best = 0` produces `0` instead of `-6`. Always initialize `best` to the sum of the very first window ($A_0 + \dots + A_{K-1}$).
3. **$K = N$:** Only one window exists; the sliding loop executes zero times, and `best` equals the initial window sum.
4. **$K = 1$:** Equivalent to finding the maximum element in the array.

---

## Dry Run on Sample 1
Input: `N = 6, K = 3`, `A = [1, -2, 3, 4, -1, 2]`
1. **First window (`i = 0, 1, 2`):**
   - `win = [1, -2, 3]`
   - `sum = 1 + (-2) + 3 = 2`, `best = 2`.
2. **`i = 3` (`val = 4`):**
   - `idx = 3 % 3 = 0`, exiting `win[0] = 1`.
   - `sum = 2 - 1 + 4 = 5`, `win[0] = 4`, `best = max(2, 5) = 5`.
3. **`i = 4` (`val = -1`):**
   - `idx = 4 % 3 = 1`, exiting `win[1] = -2`.
   - `sum = 5 - (-2) + (-1) = 6`, `win[1] = -1`, `best = max(5, 6) = 6`.
4. **`i = 5` (`val = 2`):**
   - `idx = 5 % 3 = 2`, exiting `win[2] = 3`.
   - `sum = 6 - 3 + 2 = 5`, `win[2] = 2`, `best = max(6, 5) = 6`.

Output: `6`.

---

## Complexity Analysis
- **Time Complexity:** $O(N)$ — each of the $N$ elements is read once and processed in $O(1)$ time.
- **Space Complexity:** $O(K)$ — a single `long[K]` circular buffer stores only the active window.

---

## Code Walk-Through (`Solution.java`)
1. Read `n` and `k` using `FastScanner`.
2. Allocate `long[] win = new long[k]`.
3. Read the first `k` values into `win[0..k-1]` while accumulating `sum`. Set `best = sum`.
4. For `i = k` to `n - 1`: compute `idx = i % k`, read `val`, update `sum += val - win[idx]`, set `win[idx] = val`, and update `best = Math.max(best, sum)`.
5. Print `best`.
