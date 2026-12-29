# Editorial: Easy Assembly (Codeforces 1773E)

## Intuition

All block sizes across all towers are **distinct**, so the final target tower is completely unique: it is simply all blocks sorted in strictly ascending order from top to bottom.

Let us assign each block its **sorted rank** `0, 1, ..., N - 1`, where $N = \sum_{i=1}^{n} k_i$.

In the final tower, block `u` is immediately above block `v` if and only if:
$$\text{rank}(v) = \text{rank}(u) + 1$$

Now look at any adjacent pair `(u, v)` currently in the same input tower (with `u` immediately above `v`):
- If `rank(v) == rank(u) + 1`, we **never need to split** between `u` and `v` — they already form a valid contiguous piece of the target tower!
- If `rank(v) != rank(u) + 1`, we **must split** between `u` and `v` — otherwise `u` and `v` would remain permanently adjacent with the wrong neighbor between them, making the final sorted tower unreachable.

---

## Brute-Force vs Optimal Approach

- **Brute Force:** Simulating splits and combines or repeatedly searching for the next block in $O(N^2)$ works for small $N$ but is messy and slow.
- **Optimal Approach:**
  1. Collect all $N$ block sizes into an array `sorted[]`, shuffle, and sort ascending.
  2. For each tower and each adjacent pair `(tower[j], tower[j + 1])`:
     - Look up their ranks `r1` and `r2` via binary search on `sorted[]`.
     - If `r2 != r1 + 1`, increment `splits`.
  3. After performing these `splits` cuts, we have exactly `n + splits` maximal valid contiguous segments. Combining them into `1` single tower takes `combines = n + splits - 1`.

---

## Step-by-Step Proof

1. **Lower bound on splits:** Call an adjacent pair `(u, v)` inside an initial tower *bad* if `rank(v) != rank(u) + 1`. Neither a combine nor a split elsewhere can ever separate `u` and `v`. In the final sorted tower, no bad pair exists, so every bad pair must be split at least once. Thus `splits >= #bad`.
2. **Achievability:** Splitting at **every** bad pair breaks the $n$ towers into $n + \#\text{bad}$ maximal chains, each of the form `[r, r+1, ..., r+len-1]` in rank space. Because every block appears once, these chains form an exact partition of $\{0, 1, \dots, N - 1\}$. Sorting the chains by their starting rank and combining them consecutively produces the target tower with zero extra splits.
3. **Number of combines:** Each split increases the total number of towers by $+1$. Each combine decreases the total number of towers by $-1$. Starting with $n$ towers, making $s$ splits, and ending with $1$ tower implies:
   $$n + s - c = 1 \implies c = n + s - 1$$
   Notice this identity holds regardless of the order in which combines are executed!

---

## Dry-Run Example

Sample 1:
- Tower 0: `[1, 2, 5]`
- Tower 1: `[3, 4]`
- Tower 2: `[6]`

Sorted ranks: `1->0, 2->1, 3->2, 4->3, 5->4, 6->5`.
- Tower 0: `(1, 2)` has ranks `(0, 1)` (OK); `(2, 5)` has ranks `(1, 4)` (BAD $\implies$ `splits = 1`).
- Tower 1: `(3, 4)` has ranks `(2, 3)` (OK).
- Tower 2: length 1 (no adjacent pairs).

Total `splits = 1`, `combines = 3 + 1 - 1 = 3`. Output: `1 3`.

---

## Edge-Case Analysis

1. **Single block ($n = 1, k_1 = 1$):** No adjacent pairs $\implies$ `splits = 0`, `combines = 1 + 0 - 1 = 0`.
2. **Already sorted single tower:** Every adjacent pair satisfies `r2 == r1 + 1` $\implies$ `0 0`.
3. **All towers have size 1 ($n = 10^4$):** No adjacent pairs $\implies$ `splits = 0`, `combines = 9999`.
4. **Consecutive values with a missing value in between:** e.g. tower `[1, 2, 5]` when `3, 4` exist elsewhere — checking `b[j+1] == b[j] + 1` is **WRONG**! You must compare **sorted ranks**, not raw values. (For instance, if all blocks are `{10, 20, 30}`, a tower `[10, 20, 30]` needs **0** splits!)
5. **Large block sizes ($10^9$):** Using `Arrays.binarySearch` on `int[]` handles values up to $10^9$ with zero boxing overhead and zero `HashMap` collision risk.

---

## Complexity Analysis

- **Time Complexity:** $O(N \log N)$, where $N = \sum k_i \le 10^4$, for sorting and binary searching every adjacent pair.
- **Space Complexity:** $O(N)$ to store the towers and the sorted array.

---

## Code Walk-Through

In `Solution.java`:
- Reads `n` and all `n` towers into a jagged `int[][] towers`, accumulating total block count `total`.
- Copies all block values into `int[] sorted`, applies a deterministic Fisher-Yates shuffle, and calls `Arrays.sort(sorted)`.
- Scans each tower's adjacent pairs and checks `Arrays.binarySearch(sorted, tower[j + 1]) != Arrays.binarySearch(sorted, tower[j]) + 1`.
- Computes `combines = n + splits - 1` and prints `splits + " " + combines`.
