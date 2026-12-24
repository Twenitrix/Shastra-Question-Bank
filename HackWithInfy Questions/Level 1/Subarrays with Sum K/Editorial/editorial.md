# Editorial: Subarrays with Sum K

## Problem Overview

Given an integer array $A$ of length $N$ (with possibly negative, zero, and positive elements) and a target $K$, count the number of pairs $(l, r)$ with $1 \le l \le r \le N$ such that:
$$\sum_{i=l}^{r} A_i = K$$

---

## Approaches

### 1. Brute-Force Approach ($O(N^2)$ / $O(N^3)$)

- **Naive:** Enumerate every $(l, r)$ and loop $i$ from $l$ to $r$ to compute the sum. Time: $O(N^3)$.
- **Running Sum:** Fix the left endpoint $l$, iterate $r$ from $l$ to $N$ while maintaining a running sum, and increment the counter whenever `sum == K`. Time: $O(N^2)$, Space: $O(1)$.
- **Why it fails:** For $N = 2 \times 10^5$, $N^2 \approx 4 \times 10^{10}$ operations, far exceeding a 1–2 second time limit.
- **Why Sliding Window also fails:** Because $A_i$ can be negative or zero, expanding the window does not monotonically increase the sum, and shrinking does not monotonically decrease it.

### 2. Optimal Approach: Prefix Sums + Frequency Hash Table ($O(N)$)

Define the prefix sum array $P$ by:
$$P_0 = 0, \qquad P_r = \sum_{i=1}^{r} A_i \quad (1 \le r \le N)$$

Then the sum of any contiguous subarray $A[l..r]$ is:
$$\sum_{i=l}^{r} A_i = P_r - P_{l-1}$$

We want $P_r - P_{l-1} = K$, which rearranges to:
$$P_{l-1} = P_r - K$$

So as we scan $r$ from $1$ to $N$:
1. Update the running prefix sum `pref += A[r]` (so `pref` $= P_r$).
2. Look up how many earlier indices $j \in \{0, 1, \dots, r-1\}$ satisfied $P_j = \text{pref} - K$, and add that count to `ans`.
3. Record `pref` in the frequency table (incrementing its count by $1$).

Initializing the frequency table with `{0: 1}` accounts for $P_0 = 0$ (subarrays starting at index $1$).

---

## Crucial Implementation Details & Edge Cases

1. **64-bit Arithmetic Everywhere (`long`):**
   - **Prefix sum overflow:** $|A_i| \le 10^9$ and $N \le 2 \times 10^5$, so $|P_r|$ can reach $2 \times 10^{14}$, which overflows 32-bit `int`. Use `long` for `pref`, `K`, and hash table keys.
   - **Answer overflow:** When $A = [0, 0, \dots, 0]$ and $K = 0$, every subarray matches, giving $\frac{N(N+1)}{2} \approx 2 \times 10^{10} > 2^{31}-1$. Use `long` for `ans`.
2. **Negative values and `K = 0`:**
   - Look up `pref - K` **before** inserting `pref` into the frequency map! If $K = 0$ and you insert `pref` first, you would incorrectly count the empty subarray $[r+1..r]$ of length $0$.
3. **Anti-Hash-Collision Safety:**
   - Using a custom open-addressing hash table over primitive `long[]` keys with SplitMix64 mixing avoids `Long` autoboxing overhead and prevents adversarial hash-collision $O(N^2)$ blowups.

---

## Complexity Analysis

- **Time Complexity:** $O(N)$ expected (amortized $O(1)$ per prefix lookup and insertion).
- **Space Complexity:** $O(N)$ for storing at most $N + 1$ distinct prefix sums in the hash table.

---

## Dry Run on Sample 1

Input: `N = 5, K = 7`, `A = [3, 4, 7, 2, -3]`.
Initialize `freq = {0: 1}`, `pref = 0`, `ans = 0`.

| Step ($r$) | $A_r$ | `pref` ($P_r$) | Target `pref - K` | `freq[target]` | `ans` | Updated `freq` |
|---|---|---|---|---|---|---|
| init | — | 0 | — | — | 0 | `{0:1}` |
| 1 | 3 | 3 | $3 - 7 = -4$ | 0 | 0 | `{0:1, 3:1}` |
| 2 | 4 | 7 | $7 - 7 = 0$ | 1 | 1 | `{0:1, 3:1, 7:1}` |
| 3 | 7 | 14 | $14 - 7 = 7$ | 1 | 2 | `{0:1, 3:1, 7:1, 14:1}` |
| 4 | 2 | 16 | $16 - 7 = 9$ | 0 | 2 | `{0:1, 3:1, 7:1, 14:1, 16:1}` |
| 5 | -3 | 13 | $13 - 7 = 6$ | 0 | 2 | `{0:1, 3:1, 7:1, 14:1, 16:1, 13:1}` |

Final output: `2`.

---

## Code Walk-Through

1. `FastScanner` reads `N` and `K` (`long`) using a `64 KB` byte buffer.
2. We allocate a power-of-two open-addressing hash table (`LongIntMap`) sized to at least $4(N+1)$ (load factor $\le 0.25$) with primitive arrays `keys`, `counts`, and `used` so any `long` value—including `0` and `Long.MIN_VALUE`—is valid as a key.
3. Insert `0L` with count `1`.
4. Loop $i = 0 \dots N-1$: add `A[i]` to `pref`, add `map.get(pref - K)` to `ans`, and call `map.increment(pref)`.
5. Print `ans` using `PrintWriter`.
