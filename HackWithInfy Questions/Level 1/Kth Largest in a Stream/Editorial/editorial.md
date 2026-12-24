# Editorial: Kth Largest in a Stream

## Problem Overview

Given an integer $K$ and a stream of $N$ integers $A_1, \dots, A_N$, after each prefix $A[1..i]$, output `-1` if $i < K$, or the $K$-th largest element (counting duplicates separately) otherwise.

---

## Approaches

### 1. Brute-Force Sorting per Arrival ($O(N^2 \log N)$)

Maintain a growing list of arrived scores; after each arrival, sort the list in descending order and read index $K - 1$.
- **Complexity:** $O(N^2 \log N)$ time (or $O(N^2)$ with insertion sort), which is far too slow for $N = 2 \times 10^5$.

### 2. Optimal Approach: Fixed-Size Min-Heap of Capacity $K$ ($O(N \log K)$)

Observe that to know the $K$-th largest element at any moment, we only ever need to keep track of the **$K$ largest elements seen so far**—any element smaller than the $K$-th largest can never become one of the top $K$ elements in the future because new elements can only push scores down, never up.

Maintain a **min-heap** of capacity at most $K$ storing the top $K$ largest elements seen so far:
- Its root (`heap[1]`) is the **smallest** of those $K$ largest elements—which is, by definition, the **$K$-th largest overall**!

For each arriving score $x$:
1. If `size < K`: insert $x$ directly into the min-heap (`heap[++size] = x; siftUp(size)`).
2. Else (`size == K`):
   - If $x > \text{heap}[1]$, then $x$ belongs in the top $K$ and the old minimum `heap[1]` drops out. Replace `heap[1] = x` and call `siftDown(1)`.
   - If $x \le \text{heap}[1]$, $x$ cannot enter the top $K$; ignore it in $O(1)$ time!
3. Output `-1` if `size < K`, else `heap[1]`.

Using a primitive `long[]` array of size $K + 1$ (1-indexed binary heap) eliminates `Long` boxing overhead, keeps memory strictly $O(K)$, and runs completely iteratively.

---

## Edge Cases

1. **$K = 1$:** Output is the running maximum from the very first element (`heap[1]` is the only element in the heap).
2. **$K = N$:** The first $N - 1$ outputs are `-1`, and the $N$-th output is the overall minimum.
3. **Duplicate elements:** Equal scores are inserted into the heap separately while `size < K`, and when `x == heap[1]` (`size == K`) we do not even need to modify the heap because the $K$-th largest remains `heap[1]`.
4. **Negative scores (including `-1`):** After $K$ elements have arrived, `-1` may legitimately appear as a $K$-th largest score if the input contains negative numbers.
5. **64-bit scores:** Scores up to $\pm 10^{15}$ require `long` rather than `int`.

---

## Complexity Analysis

- **Time Complexity:** $O(N \log K)$. Each of the $N$ elements performs at most one heap insertion or root replacement, each taking $O(\log K)$ swaps.
- **Space Complexity:** $O(K)$ for the primitive `long[K + 1]` heap.

---

## Dry Run on Sample 1

Input: `N = 6, K = 3`, `A = [4, 5, 8, 2, 9, 1]`.

| Arrival | Action on Min-Heap (capacity 3) | Heap Contents (sorted view) | Output |
|---|---|---|---|
| `4` | `size < 3`: push `4` | `[4]` | `-1` |
| `5` | `size < 3`: push `5` | `[4, 5]` | `-1` |
| `8` | `size < 3`: push `8` | `[4, 5, 8]` | `4` |
| `2` | `2 <= 4`: ignore | `[4, 5, 8]` | `4` |
| `9` | `9 > 4`: replace `4` with `9`, sift down | `[5, 8, 9]` | `5` |
| `1` | `1 <= 5`: ignore | `[5, 8, 9]` | `5` |

Final output: `-1 -1 4 4 5 5`.

---

## Code Walk-Through

1. `FastScanner` reads `n` and `k`.
2. Allocate `long[] heap = new long[k + 1]` and `int size = 0`.
3. For each of the `n` arriving `long x` values:
   - If `size < k`, append at `++size` and sift up (`while (idx > 1)`).
   - Else if `x > heap[1]`, assign `heap[1] = x` and sift down (`while ((idx << 1) <= size)`).
   - Append `(size < k) ? -1L : heap[1]` to `PrintWriter` separated by spaces.
4. Print newline and flush.
