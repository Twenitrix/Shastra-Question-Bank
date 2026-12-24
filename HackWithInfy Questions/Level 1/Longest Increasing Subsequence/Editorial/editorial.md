# Editorial: Longest Increasing Subsequence

## Problem Summary

Given an integer array $A$ of length $N$ ($1 \le N \le 10^5$, $|A_i| \le 10^9$), compute the length of the longest **strictly** increasing subsequence.

## Brute-Force vs Optimal Approach

### Brute-Force and $O(N^2)$ Dynamic Programming

A recursive brute-force search tries including or excluding each element, taking $O(2^N)$ time.

Standard dynamic programming defines `dp[i]` as the length of the LIS ending at index `i`:
$$\text{dp}[i] = 1 + \max_{\substack{0 \le j < i \\ A_j < A_i}} \text{dp}[j]$$
This takes $O(N^2)$ time. With $N = 10^5$, $N^2 = 10^{10}$ operations is too slow and will exceed the time limit.

### Optimal Approach: Patience Sorting with Binary Search ($O(N \log N)$)

Maintain an array `tails` of current length `len`, where:
> `tails[k]` is the **minimum possible ending value** of any strictly increasing subsequence of length `k + 1` seen so far.

Two crucial properties hold after processing any prefix of $A$:
1. **`tails[0..len-1]` is strictly increasing**: An increasing subsequence of length `k + 1` ends with some value $v$, and removing its last element leaves an increasing subsequence of length `k` ending at some $u < v$. Hence the minimum possible tail for length `k` must be strictly less than the minimum possible tail for length `k + 1`.
2. **Updating with a new element `x`**:
   - We want the largest length `k` such that `tails[k - 1] < x`, so we can extend that subsequence to length `k + 1` with tail `x`.
   - Equivalently, find the **first index `pos` in `[0, len)` where `tails[pos] >= x`** (standard `lower_bound`).
   - If `pos == len`, `x` is strictly greater than all existing tails, so we append `x` (`tails[len++] = x`).
   - Otherwise, we replace `tails[pos] = x`, lowering the minimum tail for length `pos + 1` without changing `len`.

Because `tails` only stores optimal ending values (not the subsequence itself), replacing `tails[pos]` might overwrite an element that belonged to a valid earlier subsequence, so `tails` is *not* necessarily the LIS itself—yet its length `len` is always the exact LIS length.

## Edge Cases

- **All equal elements (`[5, 5, 5, 5]`)**: Using `lower_bound` (`tails[pos] >= x`) ensures `pos = 0` every time, keeping `len = 1` (strictly increasing, not non-decreasing).
- **Strictly decreasing sequence**: Every new element replaces `tails[0]`, returning `1`.
- **Strictly increasing sequence**: Every element appends at `pos == len`, returning `N`.
- **Negative and extreme values (`-10^9` to `+10^9`)**: All comparisons use 32-bit `int` (`tails[mid] < x`), with no addition/subtraction that could overflow `int`.
- **$N = 1$**: Immediately yields `1`.

## Complexity Analysis

- **Time Complexity:** $O(N \log N)$. For each of the $N$ elements, binary search over at most `len <= N` elements takes $O(\log N)$ time.
- **Space Complexity:** $O(N)$ for the `tails` array (we do not even need to store the input array `A` separately if we stream it element by element).

## Dry Run on Sample 1

Input: `N = 8`, `A = [10, 9, 2, 5, 3, 7, 101, 18]`

| Step | `x` | `pos` (`lower_bound`) | `tails[0..len-1]` after update | `len` |
|---|---|---|---|---|
| 1 | `10` | `0` | `[10]` | `1` |
| 2 | `9` | `0` | `[9]` | `1` |
| 3 | `2` | `0` | `[2]` | `1` |
| 4 | `5` | `1` | `[2, 5]` | `2` |
| 5 | `3` | `1` | `[2, 3]` | `2` |
| 6 | `7` | `2` | `[2, 3, 7]` | `3` |
| 7 | `101` | `3` | `[2, 3, 7, 101]` | `4` |
| 8 | `18` | `3` | `[2, 3, 7, 18]` | `4` |

Final answer: `len = 4`.

## Code Walk-Through

1. `FastScanner` reads `n` and allocates `int[] tails = new int[n]`.
2. Loops `i = 0 .. n - 1`, reading each `x = fs.nextInt()`.
3. Runs iterative binary search on `[0, len)` to find `lo`, the smallest index with `tails[lo] >= x`.
4. Writes `tails[lo] = x` and increments `len` if `lo == len`.
5. Prints `len` via `PrintWriter`.
