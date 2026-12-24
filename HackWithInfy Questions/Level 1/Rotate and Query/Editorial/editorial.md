# Editorial: Rotate and Query

## 1. Conceptual Overview

Rotating an array of length $N$ to the right by $K$ positions shifts each element cyclically forward by $K$ slots. Because rotating by $N$ positions returns every cabin to its original position, rotating by $K$ places is completely identical to rotating by:
$$k = K \bmod N$$

Even better: we do not need to physically construct the rotated array (though doing so also takes $O(N)$). Each query $P$ can be answered directly in $O(1)$ using index arithmetic!

---

## 2. Brute-Force vs. Optimal Approach

### Brute-Force Approach
Perform $K$ separate single-step right rotations on the array of size $N$, and then answer each query in $O(1)$.
- **Time Complexity:** $O(N \cdot K + Q)$. Since $K \le 10^{18}$, simulating $K$ steps is astronomically slow and causes **Time Limit Exceeded (TLE)**.
- **Space Complexity:** $O(N)$.

### Optimal Approach (Modular Index Mapping)
Let the array `A` be 0-indexed (`0` to `N - 1`).
1. Read `K` as a 64-bit integer (`long`) and reduce it modulo `N`:
   $$k = \text{int}(K \bmod N)$$
2. After a right rotation by $k$, the cabin originally at 0-based index $j$ moves to $(j + k) \bmod N$.
3. Inverting this mapping for a 1-based query position $P$ (whose 0-based index is $p_0 = P - 1$):
   $$j = ((p_0 - k) \bmod N + N) \bmod N$$
   Because $0 \le p_0 < N$ and $0 \le k < N$, $p_0 - k \in [-(N-1), N-1]$, so simply computing `(p0 - k + N) % N` avoids any negative modulo issue and maps to $[0, N - 1]$ directly.

- **Time Complexity:** $O(N + Q)$ — reading `A` takes $O(N)$ and each of the $Q$ queries is answered in $O(1)$.
- **Space Complexity:** $O(N)$ to store `A`.

---

## 3. Step-by-Step Intuition

1. Suppose $N = 5$ and $K = 2$. The rotated sequence starts with the last $2$ elements (`A[3], A[4]`), followed by `A[0], A[1], A[2]`.
2. Looking at rotated index `0` ($P = 1$): we walked $2$ steps backward from index `0` wrapping around length $5$: `0 - 2 + 5 = 3` (`A[3]`).
3. Looking at rotated index `4` ($P = 5$): `4 - 2 = 2` (`A[2]`).
4. Since $K$ can be up to $10^{18}$, `K` must be read as `long` (`int64`) before taking `K % N`. Reducing `K % N` immediately brings $k$ into $[0, N - 1]$, so all subsequent arithmetic fits cleanly in 32-bit `int`.

---

## 4. Edge Cases

1. **$K = 0$ or $K$ is a multiple of $N$:** `k = 0`, so `(p0 - 0 + N) % N = p0` (identity mapping).
2. **Huge $K$ ($K = 10^{18}$):** Overflows 32-bit `int` ($2.14 \times 10^9$); reading `K` with `nextLong()` is mandatory.
3. **$N = 1$:** Regardless of $K \in [0, 10^{18}]$, `k = K % 1 = 0` and the single valid query `P = 1` maps to `A[0]`.
4. **Repeated queries / unordered queries:** Each query is independent and answered in $O(1)$, so duplicates or unsorted `P` values work naturally.
5. **Large output ($Q = 10^5$):** Using `StringBuilder` + `PrintWriter(BufferedOutputStream)` prints all $10^5$ integers quickly.

---

## 5. Dry Run on Sample 1

Input:
```text
N = 5, K = 2, Q = 3
A = [1, 2, 3, 4, 5]  (0-indexed: A[0]=1, A[1]=2, A[2]=3, A[3]=4, A[4]=5)
Queries: P = 1, 2, 5
```

Step 1: `k = (int)(2 % 5) = 2`.

Step 2: Answer each query:
- `P = 1` -> `p0 = 0` -> `idx = (0 - 2 + 5) % 5 = 3` -> `A[3] = 4`
- `P = 2` -> `p0 = 1` -> `idx = (1 - 2 + 5) % 5 = 4` -> `A[4] = 5`
- `P = 5` -> `p0 = 4` -> `idx = (4 - 2 + 5) % 5 = 2` -> `A[2] = 3`

Final Output: `4 5 3`.

---

## 6. Code Walk-Through

1. `FastScanner` reads `n` (`int`), `K` (`long`), and `q` (`int`).
2. Read the `n` cabin counts into `int[] a = new int[n]`.
3. Compute `int k = (int) (bigK % n);`.
4. Loop `q` times: read 1-based `p`, compute `int origIdx = ((p - 1 - k) % n + n) % n;`, and append `a[origIdx]` to `StringBuilder`.
5. Print the line via `PrintWriter` and flush once.
