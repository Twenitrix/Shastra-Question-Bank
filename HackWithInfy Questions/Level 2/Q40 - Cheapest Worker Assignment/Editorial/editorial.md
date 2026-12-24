# Editorial: Cheapest Worker Assignment

## Difficulty

Hard

## Prerequisites
- Bitmask Dynamic Programming
- Assignment Problem

## Problem Statement

Given an `N x N` cost matrix (`1 <= N <= 16`), choose one cell per row and one cell per column to minimize the total cost.

## Explanation & Approach

### Step 1: Canonical Worker Order
Because every worker must be assigned exactly one job, assign workers in fixed order `0, 1, ..., N - 1`. At any state where `mask` represents the subset of jobs already taken, the number of set bits `worker = Integer.bitCount(mask)` uniquely determines which worker is being assigned next!

### Step 2: Bitmask DP Transitions
Let `dp[mask]` be the minimum cost to assign the first `bitCount(mask)` workers to the jobs in `mask`.
- Base case: `dp[0] = 0`.
- For every `mask`, try assigning `worker = bitCount(mask)` to each free job `j` (`(mask & (1 << j)) == 0`):
  `dp[mask | (1 << j)] = min(dp[mask | (1 << j)], dp[mask] + cost[worker][j])`
- Answer: `dp[(1 << N) - 1]`.

## Example

### Input:
```text
3
9 2 7
6 4 3
5 8 1
```

### Trace:
- Worker 0 picks job 1 (`cost=2`) -> `dp[010] = 2`.
- Worker 1 picks job 0 (`cost=6`) -> `dp[011] = 8`.
- Worker 2 picks job 2 (`cost=1`) -> `dp[111] = 9`.

Output: `9`

## Java Solution

```java
// Cheapest Worker Assignment - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        long[][] cost = new long[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                cost[i][j] = scanner.nextLong();
            }
        }

        int total = 1 << n;
        long[] dp = new long[total];
        long INF = Long.MAX_VALUE / 4;
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int mask = 0; mask < total - 1; mask++) {
            if (dp[mask] == INF) continue;
            int worker = Integer.bitCount(mask);
            for (int job = 0; job < n; job++) {
                if ((mask & (1 << job)) == 0) {
                    int next = mask | (1 << job);
                    long cand = dp[mask] + cost[worker][job];
                    if (cand < dp[next]) {
                        dp[next] = cand;
                    }
                }
            }
        }

        System.out.println(dp[total - 1]);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \cdot 2^N)$, at most $16 \times 65,536 \approx 10^6$ operations.

### Space Complexity:
$O(2^N)$ for the DP array.
