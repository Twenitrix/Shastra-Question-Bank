# Editorial: Staircase with 1, 2 or 3 Steps

## Difficulty
Easy-Medium

## Prerequisites
- Linear Dynamic Programming (Tribonacci Sequence)
- Offline Query Precomputation
- Modular Arithmetic

---

## Problem Statement
Given $Q \le 10^5$ queries each with $N \le 10^6$, determine the number of ordered step sequences using step sizes $\{1, 2, 3\}$ that sum to $N$, modulo $10^9 + 7$.

---

## Intuition & Recurrence Relation
Let $\text{dp}[i]$ denote the number of distinct ways to reach step $i$ starting from step $0$.

To arrive at step $i$ ($i \ge 3$), the robot's very last move must have been:
- A 1-step jump from step $i - 1$,
- A 2-step jump from step $i - 2$, or
- A 3-step jump from step $i - 3$.

Since these three cases partition all valid sequences by their final move, we obtain:
$$\text{dp}[i] = (\text{dp}[i - 1] + \text{dp}[i - 2] + \text{dp}[i - 3]) \bmod (10^9 + 7)$$

**Base Cases:**
- $\text{dp}[0] = 1$ (one empty sequence to stay at step 0)
- $\text{dp}[1] = 1$ (`[1]`)
- $\text{dp}[2] = 2$ (`[1, 1]`, `[2]`)

---

## Brute-Force vs. Optimal Approach

### 1. Recursive Brute Force — $O(3^N)$ per Query
Exploring all branching choices recursively without memoization explodes exponentially and causes Time Limit Exceeded / StackOverflowError even for $N \approx 40$.

### 2. Recomputing DP per Query — $O(Q \cdot N)$ Time
Running an iterative DP loop from $0$ to $N$ independently for each query takes up to $10^{11}$ operations when $Q = 10^5$ and $N = 10^6$, which times out.

### 3. Optimal Offline DP Precomputation — $O(\max N + Q)$ Time, $O(\max N + Q)$ Space
Because every query asks for a value from the exact same recurrence:
1. Read all $Q$ queries into `int[] queries` and record `maxN = max(queries)`.
2. Allocate one array `int[] dp = new int[Math.max(3, maxN + 1)]`.
3. Fill `dp[0..maxN]` iteratively in a single bottom-up pass using `long` addition before taking `% 1000000007` (preventing 32-bit overflow since adding three numbers $< 10^9 + 7$ can reach $3 \times 10^9 + 18 > 2^{31} - 1$).
4. Answer every query `queries[i]` in $O(1)$ by printing `dp[queries[i]]`.

---

## Edge Cases
1. **Small $N$ ($N = 1, 2, 3$):** Ensure the `dp` array has length at least `3` (`Math.max(3, maxN + 1)`) so initializing `dp[2]` never throws `ArrayIndexOutOfBoundsException` when `maxN == 1`.
2. **32-bit `int` overflow during summation:** $\text{dp}[i-1] + \text{dp}[i-2] + \text{dp}[i-3]$ can exceed `Integer.MAX_VALUE` once values surpass $\sim 7.15 \times 10^8$. Cast the first term to `long` before adding.
3. **Stack safety:** Iterative bottom-up DP uses $O(1)$ call stack depth, avoiding `StackOverflowError` for $N = 10^6$.
4. **High query throughput ($Q = 10^5$):** Buffered `FastScanner` and `PrintWriter` handle $10^5$ lines effortlessly.

---

## Complexity Analysis
- **Time Complexity:** $O(\max N + Q)$ — at most $10^6$ DP transitions plus $10^5$ $O(1)$ lookups.
- **Space Complexity:** $O(\max N + Q)$ — two `int[]` arrays of size at most $10^6$ and $10^5$ ($\approx 4.4\text{ MB}$ total).

---

## Dry Run on Sample 1
Input: `Q = 3`, queries `[1, 4, 10]` $\implies$ `maxN = 10`.

Precomputed `dp`:
- `dp[0] = 1`
- `dp[1] = 1`
- `dp[2] = 2`
- `dp[3] = 2 + 1 + 1 = 4`
- `dp[4] = 4 + 2 + 1 = 7`
- `dp[5] = 7 + 4 + 2 = 13`
- `dp[6] = 13 + 7 + 4 = 24`
- `dp[7] = 24 + 13 + 7 = 44`
- `dp[8] = 44 + 24 + 13 = 81`
- `dp[9] = 81 + 44 + 24 = 149`
- `dp[10] = 149 + 81 + 44 = 274`

Answering queries:
- `dp[1] = 1`
- `dp[4] = 7`
- `dp[10] = 274`

---

## Code Walk-Through
- `FastScanner` reads `q` and all `q` values into `queries[]`, computing `maxN`.
- `buildDp(maxN)` iteratively populates `dp[0..maxN]` modulo `1_000_000_007`.
- A buffered `StringBuilder` collects outputs and flushes through `PrintWriter`.
