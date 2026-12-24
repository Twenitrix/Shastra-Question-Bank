# Editorial: Total Set Bits up to N

## Difficulty
Medium

## Prerequisites
- Binary Representation & Bitwise Operations
- Periodicity of Bit Columns
- 64-bit Integer Arithmetic (`long`)

---

## Problem Statement
Given $Q \le 10^5$ queries, each specifying an integer $N$ ($1 \le N \le 10^9$), find the total number of `1`-bits in the binary representations of all integers from $1$ to $N$ inclusive.

---

## Brute-Force vs. Optimal Approach

### 1. Brute Force — $O(Q \cdot N)$ Time
For every query, iterate $x = 1 \dots N$ and add `Integer.bitCount(x)`.
With $Q = 10^5$ and $N = 10^9$, this takes $10^{14}$ operations — completely infeasible. Even precomputing a prefix sum array up to $10^9$ exceeds memory limits ($4 \text{ GB}$).

### 2. Optimal Approach: Column-by-Column Bit Periodicity — $O(Q \log N)$ Time, $O(1)$ Space
Instead of summing row by row (integer by integer), count the `1`-bits **column by column** across bit positions $b = 0, 1, \dots, 30$.

Include $0$ in the range $[0, N]$ (adding $0$ changes nothing because $0$ has zero set bits). Now there are $M = N + 1$ integers: $0, 1, 2, \dots, N$.

Examine bit position $b$ (corresponding to $2^b$):
- As integers count upward from $0$, bit $b$ repeats a strict periodic cycle of length $\text{cycle} = 2^{b+1}$:
  - The first $\text{half} = 2^b$ numbers in each cycle have bit $b$ equal to `0`.
  - The next $\text{half} = 2^b$ numbers in each cycle have bit $b$ equal to `1`.
- Out of $M = N + 1$ numbers:
  - There are $\lfloor M / \text{cycle} \rfloor$ complete cycles, each contributing exactly $\text{half}$ ones.
  - The remaining partial cycle has $r = M \bmod \text{cycle}$ numbers. Since the first $\text{half}$ entries of a cycle are `0`s, the partial cycle contributes $\max(0, r - \text{half})$ ones.

Summing over $b = 0, 1, \dots, 30$ (stopping early once $2^b > N$):
$$\text{total} = \sum_{b=0}^{30} \left( \left\lfloor \frac{N + 1}{2^{b+1}} \right\rfloor \cdot 2^b + \max\left(0, ((N + 1) \bmod 2^{b+1}) - 2^b\right) \right)$$

---

## Why 64-bit `long` Is Mandatory
For $N = 10^9 \approx 2^{29.9}$, roughly half of the ~30 bits are `1` across $10^9$ numbers, giving an answer near $1.48 \times 10^{10}$. This far exceeds the signed 32-bit `int` maximum ($2,147,483,647 \approx 2.14 \times 10^9$). Both `total`, `half`, `cycle`, and `n + 1` **must** use `long`.

Also note `b = 30`: `1L << 31` overflows a 32-bit signed `int`, so shifting `1L << b` and `1L << (b + 1)` with `1L` is critical.

---

## Edge Cases
1. **$N = 1$:** Loop runs for `b = 0` (`half = 1, cycle = 2`), yielding `1`, then stops at `b = 1` (`half = 2 > 1`).
2. **$N = 2^k - 1$ (e.g., $7, 15, 2^{30}-1$):** $M = N + 1 = 2^k$ divides evenly into cycles for every $b < k$, yielding exact $k \cdot 2^{k-1}$.
3. **$N = 2^k$ (e.g., $8$):** Partial cycle has $r = 1$ at bit $k$, contributing $1$ more than $2^k - 1$.
4. **$N = 10^9$:** Answer is $14{,}846{,}928{,}141$, safely within 64-bit `long`.
5. **Large $Q = 10^5$:** Using `FastScanner` and `PrintWriter` keeps I/O under 100 ms.

---

## Complexity Analysis
- **Time Complexity:** $O(Q \log N)$ — at most $30$ iterations per query, i.e. $\le 3 \times 10^6$ simple arithmetic operations total.
- **Space Complexity:** $O(1)$ auxiliary memory.

---

## Dry Run on Sample 1 (`N = 10`)
Here $N = 10$, so $M = N + 1 = 11$.
- `b = 0` (`half = 1, cycle = 2`):
  $\lfloor 11 / 2 \rfloor \times 1 + \max(0, (11 \bmod 2) - 1) = 5 \times 1 + 0 = 5$
- `b = 1` (`half = 2, cycle = 4`):
  $\lfloor 11 / 4 \rfloor \times 2 + \max(0, (11 \bmod 4) - 2) = 2 \times 2 + \max(0, 3 - 2) = 4 + 1 = 5$
- `b = 2` (`half = 4, cycle = 8`):
  $\lfloor 11 / 8 \rfloor \times 4 + \max(0, (11 \bmod 8) - 4) = 1 \times 4 + \max(0, 3 - 4) = 4 + 0 = 4$
- `b = 3` (`half = 8, cycle = 16`):
  $\lfloor 11 / 16 \rfloor \times 8 + \max(0, (11 \bmod 16) - 8) = 0 + \max(0, 11 - 8) = 3$
- `b = 4` (`half = 16 > 10`): stop.

Total = $5 + 5 + 4 + 3 = 17$, matching Sample 1.

---

## Code Walk-Through
- `FastScanner` reads `Q` and each query `N` as `long`.
- `countSetBitsUpTo(long n)` runs the iterative bit-position loop for `b = 0..30`, accumulating into `long total`.
- Results are buffered in a `StringBuilder` / `PrintWriter` and flushed once after all $Q$ queries.
