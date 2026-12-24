# Editorial: Range Increment Queries

## 1. Conceptual Overview

We are given an array $A$ of length $N$ and $Q$ range update queries $(L, R, X)$, where each query adds $X$ to all elements $A_L, A_{L+1}, \dots, A_R$. Importantly, **no intermediate queries ask for element values** — we only need the final array after all $Q$ updates are completed.

Whenever updates are applied offline (all updates first, final array queried at the end), a **Difference Array** lets us record each range update in $O(1)$ time and reconstruct the final array in a single $O(N)$ prefix-sum pass.

---

## 2. Brute-Force vs. Optimal Approach

### Brute-Force Approach
For each of the $Q$ queries $(L, R, X)$, loop from $i = L$ to $R$ and perform `A[i] += X`.
- **Time Complexity:** $O(N \cdot Q)$. For $N = Q = 2 \times 10^5$, this performs up to $4 \times 10^{10}$ operations, resulting in **Time Limit Exceeded (TLE)**.
- **Space Complexity:** $O(N)$.

### Optimal Approach (Difference Array + Prefix Sum)
Maintain an auxiliary array `diff` of size $N + 2$ initialized to `0`.
To add $X$ to every index in $[L, R]$:
1. `diff[L] += X` (starts adding $X$ from index $L$ onward).
2. `diff[R + 1] -= X` (cancels the $+X$ effect from index $R + 1$ onward).

After processing all $Q$ queries, compute the running prefix sum `cur += diff[i]` for $i = 1 \dots N$. The value `cur` at position $i$ equals the exact sum of all adjustments covering shelf $i$, so the final value is `A[i] + cur`.

- **Time Complexity:** $O(N + Q)$ — reading input takes $O(N + Q)$, each query updates two indices in $O(1)$, and the final sweep takes $O(N)$.
- **Space Complexity:** $O(N)$ — storing `A` and `diff` of size $O(N)$.

---

## 3. Step-by-Step Intuition

Consider what happens to a prefix sum array when we modify just two positions in `diff`:
- Adding $+X$ at `diff[L]` increases every prefix sum $S_i = \sum_{k=1}^{i} \text{diff}[k]$ for $i \ge L$ by $+X$.
- Adding $-X$ at `diff[R + 1]` decreases every prefix sum $S_i$ for $i \ge R + 1$ by $-X$.
- Combining both effects:
  - For $i < L$: change is $0$.
  - For $L \le i \le R$: change is $+X$.
  - For $i > R$: change is $+X - X = 0$.

Because addition is linear and commutative, multiple overlapping updates simply accumulate into `diff` independently before a single prefix sum recovers all net changes simultaneously.

---

## 4. Edge Cases

1. **64-bit Integer Overflow:** Since $Q \le 2 \times 10^5$ and $|X| \le 10^9$, a single shelf can accumulate up to $\pm 2 \times 10^{14}$, which far exceeds 32-bit signed `int` ($\approx 2.14 \times 10^9$). Both `A[]`, `diff[]`, and the running prefix sum must use `long` (`int64`).
2. **Negative Values:** Counts can drop below $0$; do not clamp values to $0$.
3. **Boundary Range $R = N$:** Updating `diff[R + 1]` accesses index $N + 1$, so `diff` must be allocated with size at least $N + 2$ (for 1-based indexing $1 \dots N$).
4. **Single Element ($N = 1$):** Works seamlessly with `diff` of size $3$ (`diff[1]`, `diff[2]`).

---

## 5. Dry Run on Sample 1

Input:
```text
N = 5, Q = 2
A = [1, 2, 3, 4, 5]  (1-indexed)
Query 1: L = 1, R = 3, X = 10
Query 2: L = 2, R = 5, X = -1
```

Initialize `diff[1..6] = [0, 0, 0, 0, 0, 0]`:
- After Query 1 (`1 3 10`): `diff[1] += 10`, `diff[4] -= 10` -> `diff[1..6] = [10, 0, 0, -10, 0, 0]`.
- After Query 2 (`2 5 -1`): `diff[2] += -1`, `diff[6] -= -1` -> `diff[1..6] = [10, -1, 0, -10, 0, 1]`.

Final prefix-sum sweep (`cur = 0`):
- `i = 1`: `cur = 0 + 10 = 10`, output `A[1] + 10 = 1 + 10 = 11`
- `i = 2`: `cur = 10 + (-1) = 9`, output `A[2] + 9 = 2 + 9 = 11`
- `i = 3`: `cur = 9 + 0 = 9`, output `A[3] + 9 = 3 + 9 = 12`
- `i = 4`: `cur = 9 + (-10) = -1`, output `A[4] + (-1) = 4 - 1 = 3`
- `i = 5`: `cur = -1 + 0 = -1`, output `A[5] + (-1) = 5 - 1 = 4`

Final Output: `11 11 12 3 4`.

---

## 6. Code Walk-Through

1. `FastScanner` reads `n` and `q`, then populates `long[] a` (indices `1..n`) using a `64 KB` byte buffer for fast I/O.
2. `long[] diff = new long[n + 2]` stores difference increments.
3. Each of the `q` queries reads `l`, `r`, `x` and executes `diff[l] += x; diff[r + 1] -= x;`.
4. A single loop from `1` to `n` maintains `runningDelta += diff[i]` and writes `a[i] + runningDelta` into `PrintWriter` backed by `BufferedOutputStream`, flushing once at the end.
