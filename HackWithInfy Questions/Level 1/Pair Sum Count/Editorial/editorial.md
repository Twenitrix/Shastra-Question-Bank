# Editorial: Pair Sum Count

## 1. Conceptual Overview

We want to count the number of index pairs $(i, j)$ with $1 \le i < j \le N$ such that $A_i + A_j = K$.

Notice that if we fix the second element $A_j$, the required first element is uniquely determined as:
$$\text{need} = K - A_j$$
So for each position $j$ from left to right, we only need to know **how many elements $A_i$ with $i < j$ equal $K - A_j$**. Maintaining a frequency map of all elements seen strictly before index $j$ gives that count in $O(1)$ expected time per element.

---

## 2. Brute-Force vs. Optimal Approach

### Brute-Force Approach
Check every pair $(i, j)$ with $1 \le i < j \le N$ using two nested loops and increment a counter whenever `A[i] + A[j] == K`.
- **Time Complexity:** $O(N^2)$. For $N = 2 \times 10^5$, this evaluates $\approx 2 \times 10^{10}$ pairs, resulting in **Time Limit Exceeded (TLE)**.
- **Space Complexity:** $O(N)$ (or $O(1)$ if checking online? No, still $O(N)$ to hold the array).

### Optimal Approach (Single-Pass Frequency Map)
Maintain a hash table `freq` mapping each value $v$ seen so far to the count of indices $i < j$ with $A_i = v$.
For each element $x = A_j$ (as $j$ goes from $1$ to $N$):
1. Compute `need = (long) K - x`.
2. If `need >= 1`, add `freq.getOrDefault(need, 0)` to `ans`.
3. Increment `freq[x]` by `1`.

Because we query `freq` **before** inserting `A[j]`, we strictly count only indices $i < j$:
- A coupon is never paired with itself.
- Each valid pair $(i, j)$ with $i < j$ is counted **exactly once**, at the moment index $j$ is processed.
- Duplicate values (such as `[5, 5, 5, 5]` with `K = 10`) naturally contribute `0 + 1 + 2 + 3 = 6 = C(4, 2)` pairs.

- **Time Complexity:** $O(N)$ expected time (using a primitive open-addressing hash table with Murmur/SplitMix key mixing to avoid object boxing and collision degradation). Alternatively, sorting + two pointers runs in $O(N \log N)$ worst-case time.
- **Space Complexity:** $O(N)$ for the frequency table.

---

## 3. Step-by-Step Intuition

Suppose $A = [5, 5, 5, 5]$ and $K = 10$.
- When $j = 1$ ($x = 5$): `freq` is empty -> `0` pairs. Insert `5` (`freq[5] = 1`).
- When $j = 2$ ($x = 5$): `freq[5] = 1` -> add `1` pair `(1, 2)`. Insert `5` (`freq[5] = 2`).
- When $j = 3$ ($x = 5$): `freq[5] = 2` -> add `2` pairs `(1, 3), (2, 3)`. Insert `5` (`freq[5] = 3`).
- When $j = 4$ ($x = 5$): `freq[5] = 3` -> add `3` pairs `(1, 4), (2, 4), (3, 4)`. Insert `5` (`freq[5] = 4`).
Total = $0 + 1 + 2 + 3 = 6$.

Notice that by querying before inserting, the case $A_j = K / 2$ (even $K$) requires no special-case formula $\binom{c}{2}$ — it emerges automatically!

---

## 4. Edge Cases

1. **64-bit Answer Overflow:** If all $N = 2 \times 10^5$ elements equal $K / 2$, the answer is $\frac{2 \times 10^5 \times 199\,999}{2} = 19\,999\,900\,000 \approx 2 \times 10^{10}$, which overflows 32-bit `int`. The accumulator `ans` **must** be `long` (`int64`).
2. **$N = 1$:** No pairs exist with $i < j$; outputs `0`.
3. **$K - A_j \le 0$:** Since $A_i \ge 1$, any target $K - A_j \le 0$ cannot exist in `freq` and can be skipped immediately.
4. **No valid pairs:** Outputs `0`.
5. **Hash Collision / Boxing Overhead:** Using a primitive open-addressing table (`int[] keys`, `int[] counts`) sized to a power of two $\ge 2N$ with bit-mixing avoids `Integer` boxing and guarantees fast $O(N)$ execution within strict time limits.

---

## 5. Dry Run on Sample 1

Input: `N = 5, K = 6`, `A = [1, 5, 3, 3, 2]`

Initialize `ans = 0`, `freq = {}`:
1. `x = 1`: `need = 6 - 1 = 5`. `freq[5] = 0` -> `ans = 0`. Insert `1` -> `{1:1}`.
2. `x = 5`: `need = 6 - 5 = 1`. `freq[1] = 1` -> `ans = 1`. Insert `5` -> `{1:1, 5:1}`.
3. `x = 3`: `need = 6 - 3 = 3`. `freq[3] = 0` -> `ans = 1`. Insert `3` -> `{1:1, 5:1, 3:1}`.
4. `x = 3`: `need = 6 - 3 = 3`. `freq[3] = 1` -> `ans = 2`. Insert `3` -> `{1:1, 5:1, 3:2}`.
5. `x = 2`: `need = 6 - 2 = 4`. `freq[4] = 0` -> `ans = 2`. Insert `2` -> `{1:1, 5:1, 3:2, 2:1}`.

Final Output: `2`.

---

## 6. Code Walk-Through

1. `FastScanner` reads `n` and `k`.
2. Allocate primitive open-addressing arrays `keys` and `counts` of capacity `cap` (smallest power of two $\ge 2n$, minimum `16`). Since $A_i \ge 1$, `0` serves as the empty-slot sentinel.
3. For each of the `n` elements `x`:
   - Compute `long need = (long) k - x`.
   - If `need >= 1 && need <= 1_000_000_000L`, probe `keys` starting at `mix((int) need) & mask` until finding `(int) need` or an empty `0` slot, adding the stored count to `ans`.
   - Insert `x` into `keys` using `mix(x) & mask`, incrementing `counts[slot]`.
4. Print `ans` using `PrintWriter`.
