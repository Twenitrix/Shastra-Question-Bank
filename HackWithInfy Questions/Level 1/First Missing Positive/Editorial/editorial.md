# Editorial: First Missing Positive

## Difficulty
Medium

## Prerequisites
- Array Indexing & In-Place Swapping (Cyclic Placement)
- Pigeonhole Principle

---

## Problem Statement
Given an integer array $A$ of length $N$ (which may contain duplicates, zero, and negative numbers), find the smallest positive integer ($\ge 1$) that does not appear in $A$.

---

## Intuition & Key Observation

By the **Pigeonhole Principle**, in an array of size $N$, the answer must lie in the range $[1, N + 1]$:
- If every integer in $\{1, 2, \dots, N\}$ appears in $A$, then there is no room for any other value, and the smallest missing positive integer is $N + 1$.
- Otherwise, at least one integer in $\{1, 2, \dots, N\}$ is missing from $A$, and the smallest such integer is the answer.

Any value $x \le 0$ or $x > N$ can **never** be the answer, nor does it occupy any slot in $\{1, \dots, N\}$.

---

## Brute-Force vs. Optimal Approach

### 1. Brute Force — $O(N^2)$ Time, $O(1)$ Space
For each candidate $k = 1, 2, \dots, N + 1$, linearly scan the array $A$ to check whether $k$ exists. The first $k$ not found is returned.
- With $N \le 10^6$, $O(N^2)$ performs up to $10^{12}$ operations, timing out immediately.

### 2. Sorting / HashSet — $O(N \log N)$ or $O(N)$ Extra Space
- **Sorting:** Sort $A$ and scan from $1$ upward. Takes $O(N \log N)$ time.
- **HashSet / Boolean Array:** Store all elements in `[1, N]` in a `boolean[N + 1]` array or `HashSet`, then scan `1..N` for the first false entry. Takes $O(N)$ time and $O(N)$ auxiliary space.

### 3. Optimal Approach: In-Place Cyclic Placement — $O(N)$ Time, $O(1)$ Auxiliary Space
We can use the input array $A$ itself as our presence table:
- Every value $v \in [1, N]$ belongs at index $v - 1$ (0-indexed).
- Iterate `i` from `0` to `N - 1`:
  While `A[i]` is in `[1, N]` **and** `A[i]` is not already placed at its target index (i.e. `A[A[i] - 1] != A[i]`):
  swap `A[i]` with `A[A[i] - 1]`.
- After this pass, every distinct value $v \in [1, N]$ present in $A$ sits at `A[v - 1] == v`.
- Finally, scan `i` from `0` to `N - 1`. The first index where `A[i] != i + 1` gives the answer `i + 1`. If all positions match (`A[i] == i + 1` for all `i`), return `N + 1`.

---

## Why Is the Nested Loop $O(N)$?
Although there is a `while` loop inside the `for` loop, each swap moves `A[i]` directly into its final home `A[A[i] - 1]` where `A[target] == target + 1` becomes permanently true. Once a position `target` holds `target + 1`, it is never swapped out again. Because there are only $N$ indices, at most $N$ swaps can occur across the entire execution. Thus, total time complexity is strictly $O(N)$.

---

## Edge Cases
1. **All elements $\le 0$ or $> N$** (e.g., `[-5, 0, 10^9]`): No swaps occur; `A[0] != 1` immediately returns `1`.
2. **Exact permutation $1 \dots N$** (e.g., `[3, 1, 2]`): All indices satisfy `A[i] == i + 1`, so the loop finishes and returns `N + 1 = 4`.
3. **Duplicates of valid numbers** (e.g., `[1, 1, 2, 2]`): The check `A[A[i] - 1] != A[i]` is crucial! Without it, swapping duplicate `1`s or `2`s would cause an infinite loop.
4. **Extreme 32-bit values** (`-10^9`, `10^9`): Guarding `A[i] >= 1 && A[i] <= N` before computing `A[i] - 1` prevents `ArrayIndexOutOfBoundsException` and integer overflow.
5. **$N = 1$**: Works seamlessly for `[1]` $\to 2$ and `[5]` $\to 1$.

---

## Complexity Analysis
- **Time Complexity:** $O(N)$ — at most $N$ swaps plus two linear scans.
- **Space Complexity:** $O(1)$ auxiliary space beyond the input array $A$ of size $N$ ($O(N)$ total storage).

---

## Dry Run on Sample 1
Input: `N = 5`, `A = [3, 4, -1, 1, 7]`

1. **Placement Pass:**
   - `i = 0`: `A[0] = 3` (in `[1, 5]`), target index `2` (`A[2] = -1 != 3`). Swap `A[0]` and `A[2]` $\to$ `[-1, 4, 3, 1, 7]`.
     Now `A[0] = -1` (out of range), stop inner loop.
   - `i = 1`: `A[1] = 4` (in `[1, 5]`), target index `3` (`A[3] = 1 != 4`). Swap `A[1]` and `A[3]` $\to$ `[-1, 1, 3, 4, 7]`.
     Now `A[1] = 1` (in `[1, 5]`), target index `0` (`A[0] = -1 != 1`). Swap `A[1]` and `A[0]` $\to$ `[1, -1, 3, 4, 7]`.
     Now `A[1] = -1` (out of range), stop inner loop.
   - `i = 2`: `A[2] = 3`, `A[2] == 3` (already in place), skip.
   - `i = 3`: `A[3] = 4`, `A[3] == 4` (already in place), skip.
   - `i = 4`: `A[4] = 7 > 5`, skip.

2. **Scan Pass:**
   - `i = 0`: `A[0] == 1` (OK)
   - `i = 1`: `A[1] == -1 != 2` $\implies$ Return `2`.

---

## Code Walk-Through
- `FastScanner` reads `N` and populates `int[] a` using a `1 << 16` byte buffer for $O(N)$ I/O up to $N = 10^6$.
- `solve(int[] a)` performs cyclic placement iteratively (no recursion, completely stack-safe), scans for the first mismatch, and returns `ans`.
- `PrintWriter` buffered over `BufferedOutputStream` prints the result cleanly.
