# Editorial: Distinct in Every Window

## Difficulty
Easy-Medium

## Prerequisites
- Sliding Window Technique
- Frequency Arrays & Coordinate Compression (or Hash Maps)

---

## Problem Summary
Given an array $A$ of $N$ integers ($1 \le A_i \le 10^9$) and a window size $K$ ($1 \le K \le N \le 2 \times 10^5$), output the number of distinct elements in each of the $N - K + 1$ contiguous subarrays of size $K$.

---

## Brute-Force vs. Optimal Approach

### Brute-Force Approach
For each starting position $i \in [0, N - K]$, insert the $K$ elements $A[i \dots i + K - 1]$ into a `HashSet` and output its size.
- **Time Complexity:** $O((N - K + 1) \cdot K)$, which reaches $\sim 10^{10}$ operations when $N = 2 \times 10^5, K = 10^5$ — resulting in TLE.

### Optimal Approach: Sliding Window + Coordinate Compression
Instead of rebuilding a set for every window, maintain the frequency of each value currently inside the window and a counter `distinct`:
- When an element `x` **enters** the window: if `freq[x]` changes from `0` to `1`, increment `distinct++`.
- When an element `y` **leaves** the window: decrement `freq[y]`; if `freq[y]` drops to `0`, decrement `distinct--`.

Because $A_i \le 10^9$, we cannot directly index an `int[10^9]` array. We have two choices:
1. **`HashMap<Integer, Integer>`:** Works in $O(N)$ expected time, but boxes every `int` into an `Integer` object, creating GC overhead.
2. **Coordinate Compression + `int[] freq`:**
   - Copy $A$, sort the copy (after a quick deterministic shuffle to prevent adversarial quicksort inputs), and remove duplicates to get $M \le N$ unique sorted values.
   - Replace each $A[i]$ with its rank $0 \le \text{id}[i] < M$ via binary search.
   - Now use a plain primitive array `int[] freq = new int[M]`!

This eliminates all boxing/hash overhead and gives rock-solid deterministic performance.

---

## Edge Cases
1. **$K = 1$:** Every window has size $1$, so all $N$ outputs are `1`.
2. **$K = N$:** Only $1$ window exists (the entire array).
3. **All elements identical:** Every window outputs `1`.
4. **All elements distinct:** Every window outputs `K`.
5. **Large values ($A_i = 10^9$):** Handled seamlessly by coordinate compression without memory blowup.

---

## Dry Run on Sample 1
Input: `N = 7, K = 3`, `A = [1, 2, 1, 3, 4, 2, 3]`

Coordinate compression maps `{1 -> 0, 2 -> 1, 3 -> 2, 4 -> 3}`:
Compressed `A = [0, 1, 0, 2, 3, 1, 2]`.

1. **Initial window `[0, 1, 0]`:**
   - `freq = [2, 1, 0, 0]`, `distinct = 2` $\rightarrow$ output `2`.
2. **Slide (`out = 0`, `in = 2`):**
   - `freq[0]` becomes `1` (> 0, `distinct` stays `2`).
   - `freq[2]` becomes `1` (was 0, `distinct` becomes `3`) $\rightarrow$ output `3`.
3. **Slide (`out = 1`, `in = 3`):**
   - `freq[1]` becomes `0` (`distinct` becomes `2`).
   - `freq[3]` becomes `1` (`distinct` becomes `3`) $\rightarrow$ output `3`.
4. **Slide (`out = 0`, `in = 1`):**
   - `freq[0]` becomes `0` (`distinct` becomes `2`).
   - `freq[1]` becomes `1` (`distinct` becomes `3`) $\rightarrow$ output `3`.
5. **Slide (`out = 2`, `in = 2`):**
   - `freq[2]` drops to `0` (`distinct` = `2`), then rises to `1` (`distinct` = `3`) $\rightarrow$ output `3`.

Final output: `2 3 3 3 3`.

---

## Complexity Analysis
- **Time Complexity:** $O(N \log N)$ for sorting and binary-searching during coordinate compression, plus $O(N)$ for the sliding window pass.
- **Space Complexity:** $O(N)$ for storing the array, compressed values, and frequency array `freq[M]`.

---

## Code Walk-Through (`Solution.java`)
1. Read `n`, `k`, and `a[0..n-1]`.
2. Clone `a` into `sorted`, shuffle deterministically with SplitMix64, call `Arrays.sort(sorted)`, and deduplicate in-place to find `m` unique values.
3. Replace each `a[i]` with its compressed index using `Arrays.binarySearch(sorted, 0, m, a[i])`.
4. Maintain `int[] freq = new int[m]` and `distinct`. Populate the first window `0..k-1`, record `distinct`, then slide `i = k..n-1` updating exiting `a[i - k]` and entering `a[i]`.
5. Print all $N - K + 1$ results separated by spaces using a buffered `PrintWriter`.
