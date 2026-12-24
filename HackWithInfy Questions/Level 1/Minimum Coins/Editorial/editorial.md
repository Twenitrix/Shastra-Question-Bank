# Editorial: Minimum Coins

## Problem Summary

Given $N$ coin denominations $C_1, \dots, C_N$ (each usable arbitrarily many times) and a target sum $T$, determine the minimum number of coins whose sum equals $T$, or `-1` if $T$ cannot be formed.

## Brute-Force vs Optimal Approach

### Why Greedy and Naive Recursion Fail

- **Greedy fails**: Picking the largest coin $\le$ remaining sum is not always optimal. For example, with coins `[1, 3, 4]` and `T = 6`, greedy chooses `4 + 1 + 1` (`3` coins), whereas `3 + 3` uses only `2` coins.
- **Naive recursion fails**: Branching on all $N$ coins for each remaining sum explores up to $O(N^T)$ states, causing exponential blowup.

### Optimal Approach: Bottom-Up 1D Dynamic Programming (Unbounded Knapsack)

Define `dp[x]` as the minimum number of coins needed to form exact sum `x` (for $0 \le x \le T$).

- **Base case:** `dp[0] = 0` (zero coins are needed to form sum `0`).
- **Initialization:** Set `dp[x] = INF` for all $1 \le x \le T$, where `INF = T + 1` (since every coin has value $\ge 1$, any valid combination uses at most $T$ coins, so `T + 1` safely represents infinity without overflowing `int`).
- **Transition:** For each coin denomination $c \in \{C_1, \dots, C_N\}$, iterate `x` forward from `c` up to `T`:
  $$\text{dp}[x] = \min(\text{dp}[x],\; \text{dp}[x - c] + 1)$$
  Iterating `x` **forward** (`c -> T`) allows each coin denomination $c$ to be reused multiple times (unbounded supply), because `dp[x - c]` may already include coin $c$.

After processing all coins:
- If `dp[T] > T` (still `INF`), output `-1`.
- Otherwise, output `dp[T]`.

## Edge Cases

- **$T = 0$**: Immediately returns `0` (regardless of coin values, even if all $C_i > T$).
- **All coins larger than $T$ ($C_i > T$)**: When $T > 0$, the inner loop `for (x = c; x <= T; x++)` does not run for any coin, leaving `dp[T] = INF`, and outputs `-1`.
- **Parity / GCD impossibility**: When $\gcd(C_1, \dots, C_N) \nmid T$, `dp[T]` remains `INF` and returns `-1` (e.g., Sample 2: `{2, 4}` cannot form `3`).
- **Greedy trap inputs**: E.g., `{1, 3, 4}` for `T = 6` or `{1, 9, 10}` for `T = 18` — DP checks every subproblem and always finds the true global optimum.
- **Maximum constraints ($N = 100, T = 10^5$)**: Executes at most $10^7$ simple array updates, completing in a few milliseconds.

## Complexity Analysis

- **Time Complexity:** $O(N \cdot T)$. For each of the $N$ coins, the inner loop runs at most $T$ iterations in $O(1)$ per step.
- **Space Complexity:** $O(T)$ for the 1D `dp[0..T]` array (about $400\text{ KB}$ at $T = 10^5$).

## Dry Run on Sample 1

Input: `N = 3, T = 11`, `C = [1, 2, 5]`

Initialize `dp = [0, 12, 12, ..., 12]` (`INF = 12`).

1. **Coin `1`** (`x = 1..11`):
   `dp = [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11]`
2. **Coin `2`** (`x = 2..11`):
   `dp = [0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6]`
3. **Coin `5`** (`x = 5..11`):
   - `dp[5] = min(3, dp[0] + 1) = 1`
   - `dp[6] = min(3, dp[1] + 1) = 2`
   - `dp[7] = min(4, dp[2] + 1) = 2`
   - `dp[8] = min(4, dp[3] + 1) = 3`
   - `dp[9] = min(5, dp[4] + 1) = 3`
   - `dp[10] = min(5, dp[5] + 1) = 2`
   - `dp[11] = min(6, dp[6] + 1) = 3`

Final value `dp[11] = 3` ($\le 11$). Output: `3`.

## Code Walk-Through

1. `FastScanner` reads `n`, `t`, and the `int[n]` coin denominations array.
2. If `t == 0`, returns `0` immediately.
3. Allocates `int[] dp = new int[t + 1]`, fills `1..t` with `inf = t + 1`, and sets `dp[0] = 0`.
4. Iterates over each coin `c`: for `x = c .. t`, updates `dp[x] = Math.min(dp[x], dp[x - c] + 1)`.
5. Prints `(dp[t] > t) ? -1 : dp[t]` via `PrintWriter`.
