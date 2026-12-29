# Editorial — Alarm Clock (Codeforces 898D)

## Key Intuition

Every window of $m$ consecutive minutes $[t - m + 1, t]$ must contain at most $k - 1$ active alarms.

As we sweep time $t$ from left to right, suppose the current window $[t - m + 1, t]$ reaches $k$ active alarms for the first time. We **must** turn off at least one alarm inside $[t - m + 1, t]$. Which alarm should we disable?

**Always disable the latest alarm (at minute $t$).** Any earlier alarm inside $[t - m + 1, t]$ will expire out of the sliding window *sooner* than an alarm at $t$. Therefore, keeping earlier alarms and removing the rightmost one strictly maximizes future freedom.

## Brute-Force vs. Optimal Approach

- **Brute force:** Choosing subsets of alarms to turn off takes $O(2^n)$ time; checking every window naively adds further cost.
- **Sorting + sliding queue:** $O(n \log n)$ time and $O(n)$ space.
- **Optimal counting + sliding window ($O(n + \max a_i)$):** Since $a_i \le 10^6$, we can avoid sorting altogether by placing alarm counts in a frequency array `cnt[1..maxA]` and maintaining an `active[1..maxA]` array with a running window sum `sum`.

## Step-by-Step Algorithm & Proof

1. Record `cnt[a[i]]++` for every alarm and track `maxA = max(a[i])`.
2. Initialize `active = new int[maxA + 1]`, `sum = 0`, `removed = 0`.
3. For each minute `t = 1..maxA`:
   - If `t - m >= 1`, minute `t - m` leaves the window `[t - m + 1, t]`, so execute `sum -= active[t - m]`.
   - Activate alarms ringing at minute `t`: `active[t] = cnt[t]; sum += active[t];`.
   - If `sum >= k`, drop `drop = sum - (k - 1)` alarms from minute `t`:
     ```java
     active[t] -= drop;
     sum -= drop;
     removed += drop;
     ```
4. Print `removed`.

*(Note: Because all $a_i$ are distinct, `cnt[t]` is always `0` or `1`, so `drop` is at most `1`. Writing `drop = sum - (k - 1)` also remains exact if duplicates were ever allowed.)*

**Exchange argument:** Consider an optimal solution $OPT$ that disagrees with our greedy algorithm at the earliest minute $t$ where a window $[t - m + 1, t]$ hits $k$ alarms: our greedy removes alarm $t$, while $OPT$ keeps $t$ and removes some earlier alarm $u < t$. Replacing the removal of $u$ with the removal of $t$ keeps the count in $[t - m + 1, t]$ unchanged, and for every future window starting after $u$ it can only *decrease* the active count (since $t > u$ stays inside future windows at least as long as $u$). Hence the greedy solution is never worse than $OPT$.

## Dry Run (`n = 6, m = 3, k = 2, a = [1, 2, 3, 4, 5, 6]`)

| $t$ | Expired (`t - 3`) | `cnt[t]` | `sum` before cap | `drop` | `active[t]` | `sum` after cap | `removed` |
|---|---|---|---|---|---|---|---|
| 1 | — | 1 | 1 | 0 | 1 | 1 | 0 |
| 2 | — | 1 | 2 | 1 | 0 | 1 | 1 |
| 3 | — | 1 | 2 | 1 | 0 | 1 | 2 |
| 4 | `active[1] = 1` | 1 | 1 | 0 | 1 | 1 | 2 |
| 5 | `active[2] = 0` | 1 | 2 | 1 | 0 | 1 | 3 |
| 6 | `active[3] = 0` | 1 | 2 | 1 | 0 | 1 | 4 |

Kept alarms: `{1, 4}`. Removed alarms: `{2, 3, 5, 6}`. Answer: **`4`** (not `2`!).

## Edge Cases

- `n = 1, m = 1, k = 1` → `1` (must remove the sole alarm).
- `k = 1` → always `n` (no window may contain even 1 alarm).
- `m = 1` with distinct `a_i` → `n` if `k = 1`, `0` if `k >= 2`.
- `m = 10^6` → all alarms fit inside a single window, so answer is `max(0, n - (k - 1))`.
- `a = [1, 2, ..., 9, 1000000], m = 999999, k = 10` → minute `1` expires right at `1000000`, so `sum` only reaches `9 < 10`, answer `0`.
- Unsorted / reverse-sorted input handled naturally by the frequency array.

## Complexity Analysis

- **Time Complexity:** $O(n + \max a_i)$, where $\max a_i \le 10^6$.
- **Space Complexity:** $O(n + \max a_i)$ for `a`, `cnt`, and `active`.

## Code Walkthrough

1. Parse `n`, `m`, `k`, and the array `a`, tracking `maxA`.
2. Populate `cnt[a[i]]++`.
3. Sweep `t = 1..maxA` maintaining the window `[t - m + 1, t]` using `active[]` and `sum`.
4. Whenever `sum >= k`, remove `drop = sum - (k - 1)` from `active[t]`, `sum`, and add to `removed`.
5. Print `removed`.
