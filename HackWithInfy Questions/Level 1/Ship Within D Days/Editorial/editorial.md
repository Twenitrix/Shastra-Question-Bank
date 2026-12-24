# Editorial: Ship Within D Days

## Problem Summary

Given an array $W$ of $N$ positive integer weights and an integer $D$ ($1 \le D \le N$), partition $W$ into at most $D$ contiguous subarrays so that the maximum subarray sum is minimized. Return that minimum possible maximum subarray sum (the ship capacity).

## Brute-Force Approach

Any valid capacity $C$ must be at least $L = \max_{1 \le i \le N} W_i$ (otherwise the heaviest package cannot fit on any day) and at most $R = \sum_{i=1}^{N} W_i$ (all packages loaded on Day 1).

A brute-force solution checks every candidate capacity $C = L, L+1, L+2, \dots, R$ in order:
1. Greedily simulate loading packages from left to right: accumulate weights into the current day's load until adding the next package would exceed $C$, then start a new day.
2. Count the total days needed. The first $C$ that uses $\le D$ days is the answer.

Each feasibility check takes $O(N)$ time, and there can be up to $R - L \le 10^9$ candidate capacities, making the brute-force approach $O(N \cdot \sum W_i)$ — far too slow for $N \le 10^5$.

## Optimal Approach: Binary Search on the Answer

### Key Monotonicity Observation

Let `canShip(C)` be `true` if all packages can be delivered within $D$ days using capacity $C$, and `false` otherwise.
- If a capacity $C$ succeeds, then any larger capacity $C' > C$ also succeeds (more weight fits per day, so it takes $\le$ the number of days).
- If a capacity $C$ fails, then any smaller capacity $C' < C$ also fails.

Therefore, `canShip(C)` is monotonic (`false, false, ..., false, true, true, ...`) over the search interval $[L, R]$, where:
$$L = \max_{1 \le i \le N} W_i, \qquad R = \sum_{i=1}^{N} W_i$$

We can use binary search to find the smallest $C \in [L, R]$ such that `canShip(C)` is `true`.

### Greedy Feasibility Check

Why is greedy loading optimal for a fixed capacity $C$?
When packing packages in order, fitting as many consecutive packages as possible into the current day never hurts future days: deferring a package to the next day can only leave the remaining suffix strictly larger (or equal), requiring at least as many days. So the greedy simulation always produces the minimum number of days required for capacity $C$.

Specifically, for a candidate capacity `cap`:
```text
days = 1
currentLoad = 0
for w in W:
    if currentLoad + w > cap:
        days += 1
        currentLoad = w
    else:
        currentLoad += w
return days <= D
```
Note that because `cap >= max(W)`, every single weight `w` satisfies `w <= cap`, so resetting `currentLoad = w` is always valid.

## Edge Cases

- **$D = 1$**: All packages must go on one day; the search naturally converges to $R = \sum W_i$.
- **$D = N$**: Each package can go on its own day; the answer is $L = \max W_i$.
- **All weights equal**: Suppose $W_i = k$; then each day carries at most $\lfloor C / k \rfloor$ packages, and binary search handles this automatically.
- **Large total weight**: With $N = 10^5$ and $W_i = 10^4$, $\sum W_i = 10^9$. Using `long` for `low`, `high`, `mid`, and `currentLoad` completely prevents integer overflow even under larger bounds or `low + high` calculations.

## Complexity Analysis

- **Time Complexity:** $O(N \log(\sum W_i))$. The search range has size at most $10^9$, so binary search executes at most $\lceil \log_2(10^9) \rceil = 30$ iterations, each doing an $O(N)$ linear scan.
- **Space Complexity:** $O(N)$ to store the package weights array.

## Dry Run on Sample 1

Input: `N = 10, D = 5`, `W = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]`

1. Bounds: `low = 10`, `high = 55`.
2. Iteration 1: `mid = 32`. Days needed = `2` (`[1..7]=28`, `[8..10]=27`) $\le 5$ $\implies$ `high = 32`.
3. Iteration 2: `mid = 21`. Days needed = `3` (`[1..6]=21`, `[7,8]=15`, `[9,10]=19`) $\le 5$ $\implies$ `high = 21`.
4. Iteration 3: `mid = 15`. Days needed = `5` (`[1..5]=15`, `[6,7]=13`, `[8]=8`, `[9]=9`, `[10]=10`) $\le 5$ $\implies$ `high = 15`.
5. Iteration 4: `mid = 12`. Days needed = `6` (`[1..4]=10`, `[5,6]=11`, `[7]=7`, `[8]=8`, `[9]=9`, `[10]=10`) $> 5$ $\implies$ `low = 13`.
6. Iteration 5: `mid = 14`. Days needed = `6` $> 5$ $\implies$ `low = 15`.
7. Loop terminates with `low == high == 15`. Output: `15`.

## Code Walk-Through

1. `FastScanner` reads `n`, `d`, and the `int[n]` array `w`, tracking `low = max(w[i])` and `high = sum(w[i])` in `long` variables.
2. Standard lower-bound binary search runs while `low < high`:
   - `long mid = low + ((high - low) >>> 1);`
   - Calls `canShip(w, d, mid)` which counts required days greedily and returns `days <= d` (with an early exit if `days > d`).
   - If feasible, sets `high = mid`; otherwise sets `low = mid + 1`.
3. Prints `low` via buffered `PrintWriter`.
