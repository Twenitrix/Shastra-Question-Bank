# Editorial — Movie Critics (Codeforces 250C)

## Key Intuition

Consecutive movies of the same genre contribute `0` stress between them. So we can first **compress consecutive identical genres** into a block sequence `b[0..m-1]` where `b[i] != b[i + 1]` for every `i`.

In the compressed array `b`:
- Initial stress is exactly `m - 1` (every adjacent pair differs).
- Removing a genre `x` deletes every block `b[i] == x`.
- Because `b` has no adjacent duplicates, deleting `b[i]` affects **only** its immediate left and right neighbors `b[i - 1]` and `b[i + 1]`:
  - At an **endpoint** (`i = 0` or `i = m - 1`): one boundary disappears, so stress decreases by **`1`**.
  - In the **interior** (`1 <= i <= m - 2`): the two boundaries `(b[i-1], b[i])` and `(b[i], b[i+1])` vanish, and a new boundary `(b[i-1], b[i+1])` forms.
    - If `b[i - 1] == b[i + 1]`, the two outer blocks merge into one (`0` new stress), so stress decreases by **`2`**.
    - If `b[i - 1] != b[i + 1]`, the new boundary adds `1` stress, so net stress decreases by **`1`**.

*Important check:* Can two blocks of the same genre `x` ever be adjacent in `b`? **No**, because we already compressed consecutive duplicates! Therefore, every occurrence of `x` in `b` is strictly isolated, and its stress reductions simply **add up independently**.

## Brute-Force vs. Optimal Approach

- **Brute force:** For each genre $x \in \{1, \dots, k\}$, scan the entire array filtering out $x$ and recount adjacent differences → $O(nk)$ (up to $10^{10}$ operations for $n = k = 10^5$, TLE).
- **Optimal linear pass ($O(n + k)$):** Compress `a` into `b[0..m-1]`, accumulate `gain[x]` in a single pass over `b`, and return the smallest `x` with maximum `gain[x]`.

## Step-by-Step Algorithm

1. Read `a[0..n-1]` and build compressed array `b[0..m-1]` on the fly (`if (m == 0 || b[m - 1] != x) b[m++] = x`).
2. Create `int[] gain = new int[k + 1]`.
3. If `m > 1`:
   - `gain[b[0]]++`
   - `gain[b[m - 1]]++`
   - For `i = 1..m-2`:
     `gain[b[i]] += (b[i - 1] == b[i + 1]) ? 2 : 1`
4. Find the smallest `g` in `1..k` maximizing `gain[g]` (strict `>` comparison preserves ties for the smaller index).

## Dry Run (`n = 10, k = 3, a = [1, 1, 2, 3, 2, 3, 3, 1, 1, 3]`)

Compressed sequence: `b = [1, 2, 3, 2, 3, 1, 3]` (`m = 7`).

| Index `i` | `b[i]` | Neighbors | Contribution |
|---|---|---|---|
| 0 | `1` | endpoint | `gain[1] += 1` |
| 1 | `2` | `1, 3` (diff) | `gain[2] += 1` |
| 2 | `3` | `2, 2` (same) | `gain[3] += 2` |
| 3 | `2` | `3, 3` (same) | `gain[2] += 2` |
| 4 | `3` | `2, 1` (diff) | `gain[3] += 1` |
| 5 | `1` | `3, 3` (same) | `gain[1] += 2` |
| 6 | `3` | endpoint | `gain[3] += 1` |

Totals: `gain[1] = 3`, `gain[2] = 3`, `gain[3] = 4`. Best genre: **`3`**.

## Edge Cases

- `n = 1, k = 1` → `m = 1`, `gain` stays 0, initialized `best = 1` returns `1`.
- `k = 1` (all elements equal) → `m = 1`, returns `1`.
- `k = n` (all elements distinct) → endpoints have gain `1`, middle elements have gain `1` (since all neighbors are distinct), tie-breaking returns `1`.
- Alternating `1 2 1 2...` → both genres tie (or nearly tie); strictly checking `gain[g] > gain[best]` picks the smallest ID.
- Genre appearing only at endpoints (e.g., `[4, 1, 2, 1, 3, 4]`) gets `+1` from each endpoint (`gain[4] = 2`).
- Large merges at `n = 100000` with `k = 2, 3, 50000, 100000`.

## Complexity Analysis

- **Time Complexity:** $O(n + k)$.
- **Space Complexity:** $O(n + k)$.

## Code Walkthrough

1. Compress consecutive equal values into `b[0..m-1]`.
2. Guard endpoint increments with `if (m > 1)` so `m == 1` doesn't falsely double-count `b[0]`.
3. Add `2` for matching neighbors (`b[i - 1] == b[i + 1]`) and `1` otherwise.
4. Scan `g = 2..k`, updating `best` only when `gain[g] > gain[best]`.
5. Output `best`.
