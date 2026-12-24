# Editorial: Merge Intervals

## Problem Overview

Given $N$ closed intervals $[L_i, R_i]$, merge all intervals that overlap or touch at an endpoint ($L_2 \le R_1$ when $L_1 \le L_2$), and print the resulting disjoint intervals sorted by start time.

---

## Approaches

### 1. Brute-Force / Repeated Pairwise Merging ($O(N^2)$)

Repeatedly scan all pairs of intervals; whenever two intervals $[L_1, R_1]$ and $[L_2, R_2]$ overlap ($\max(L_1, L_2) \le \min(R_1, R_2)$), replace them with $[\min(L_1, L_2), \max(R_1, R_2)]$ until no overlapping pair remains, then sort.
- **Complexity:** $O(N^2)$ time in the worst case (e.g., all intervals disjoint or merged one-by-one), which times out for $N = 10^5$.

### 2. Optimal Approach: Sort + Single Linear Sweep ($O(N \log N)$)

Sort all intervals in ascending order of start time $L$ (breaking ties by ascending end time $R$).

Once sorted, suppose the current active merged interval is $[\text{curL}, \text{curR}]$ and the next interval is $[L, R]$ (so $\text{curL} \le L$ is guaranteed):
- **Overlap / Touching (`L <= curR`):** The two intervals share at least one point (their intersection contains $L$). Extend the active interval:
  $$\text{curR} = \max(\text{curR}, R)$$
  Notice why `Math.max` is critical: $[1, 10]$ followed by $[2, 5]$ must remain $[1, 10]$, not shrink to $[1, 5]$.
- **Disjoint (`L > curR`):** Because every subsequent interval also has start time $\ge L > \text{curR}$, no future interval can intersect $[\text{curL}, \text{curR}]$. Finalize $[\text{curL}, \text{curR}]$ and start a new active interval $[L, R]$.

After finishing the loop, finalize the last active interval $[\text{curL}, \text{curR}]$.

#### Zero-Allocation Bit-Packing Optimization

Since $0 \le L_i \le R_i \le 10^9 < 2^{30}$, each interval $(L_i, R_i)$ fits cleanly into a single non-negative 64-bit `long`:
$$\text{packed}_i = (\text{long})L_i \ll 32 \;\mid\; (R_i \mathbin{\&} \text{0xFFFFFFFFL})$$

Because the sign bit is $0$, standard `Arrays.sort(long[])` sorts the array lexicographically by $(L_i, R_i)$ without allocating $N$ interval objects or invoking a `Comparator`. Moreover, merged intervals can be written back in-place into the prefix of `packed[]` during the sweep because the write index `cnt` never exceeds the read index `i`.

---

## Edge Cases

1. **Single interval ($N = 1$):** Outputs `1` followed by that single interval.
2. **Zero-length / point intervals (`L == R`), e.g., `[0, 0]` or `[4, 4]`:** Handled identically; `[0, 0]` stays `[0, 0]`, while `[1, 4]` and `[4, 4]` merge into `[1, 4]`.
3. **Nested intervals (`[1, 10]` and `[2, 5]`):** `curR = Math.max(curR, r)` preserves `10`.
4. **Endpoint touching (`[1, 4]` and `[4, 5]`):** Condition `l <= curR` (not strict `<`) ensures they merge into `[1, 5]`.
5. **All identical intervals:** Collapses into `1` interval.
6. **Maximum coordinates (`0` and `10^9`):** `L <= 10^9` guarantees `(long) L << 32` remains non-negative, so signed `long` comparison matches unsigned `(L, R)` ordering.

---

## Complexity Analysis

- **Time Complexity:** $O(N \log N)$ for sorting, plus $O(N)$ for the linear sweep.
- **Space Complexity:** $O(N)$ for storing the $N$ packed `long` values (in-place sweep uses $O(1)$ extra auxiliary memory).

---

## Dry Run on Sample 1

Input: `[1, 3], [2, 6], [8, 10], [15, 18]`.
Already sorted by $L$:
1. Start with `curL = 1, curR = 3`.
2. Next `[2, 6]`: `2 <= 3` $\implies$ merge: `curR = max(3, 6) = 6`.
3. Next `[8, 10]`: `8 > 6` $\implies$ emit `[1, 6]`, set `curL = 8, curR = 10`.
4. Next `[15, 18]`: `15 > 10` $\implies$ emit `[8, 10]`, set `curL = 15, curR = 18`.
5. End of array $\implies$ emit `[15, 18]`.

Output: `3` followed by `1 6`, `8 10`, `15 18`.

---

## Code Walk-Through

1. `FastScanner` reads `N` and packs each `(L, R)` pair into `packed[i]`.
2. `Arrays.sort(packed)` sorts all packed intervals by `(L, R)`.
3. Initialize `curL`, `curR` from `packed[0]`, and `cnt = 0`.
4. Sweep `i = 1 .. n - 1`: unpack `(l, r)`. If `l <= curR`, update `curR = Math.max(curR, r)`; otherwise store `(curL, curR)` at `packed[cnt++]` and reset `curL = l, curR = r`.
5. Store the final `(curL, curR)` at `packed[cnt++]`, print `cnt`, and print each `packed[0 .. cnt-1]` unpacked.
