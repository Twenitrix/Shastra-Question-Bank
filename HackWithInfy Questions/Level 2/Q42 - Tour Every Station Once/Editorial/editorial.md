# Editorial: Tour Every Station Once

## Difficulty

Hard

## Prerequisites
- Bitmask Dynamic Programming
- Hamiltonian Path Counting

## Problem Statement

Count the number of Hamiltonian paths in a directed graph with `N` vertices (`1 <= N <= 16`) modulo $10^9 + 7$.

## Explanation & Approach

### Step 1: Bitmask State Definition
Let `dp[mask][u]` be the number of directed paths that visit the exact set of stations represented by `mask` and end at station `u` (`(mask >> u) & 1 == 1`).

### Step 2: Transitions via Bitwise Adjacency
Store outgoing edges from `u` as a bitmask `adjMask[u]`.
- Base cases: `dp[1 << u][u] = 1` for every station `u`.
- For each `mask` from `1` to `(1 << N) - 1`, and each `u` with `dp[mask][u] > 0`, valid unvisited next stations are `avail = adjMask[u] & ~mask`. Iterate set bits of `avail` (`avail & -avail`) to update `dp[mask | (1 << v)][v]`.

Finally, sum `dp[(1 << N) - 1][u]` over all ending stations `u`.

## Example

### Input:
```text
3 4
1 2
2 3
3 1
1 3
```

### Trace:
- Paths of length 3 visiting `{1, 2, 3}`:
  - `1 -> 2 -> 3`
  - `2 -> 3 -> 1`
  - `3 -> 1 -> 2`
- Total = `3`.

Output: `3`

## Java Solution

```java
// Tour Every Station Once - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[] adjMask = new int[n];
        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt() - 1;
            int v = scanner.nextInt() - 1;
            if (u != v) {
                adjMask[u] |= (1 << v);
            }
        }

        int full = 1 << n;
        long[][] dp = new long[full][n];
        for (int u = 0; u < n; u++) {
            dp[1 << u][u] = 1;
        }

        for (int mask = 1; mask < full; mask++) {
            for (int u = 0; u < n; u++) {
                long ways = dp[mask][u];
                if (ways == 0) continue;
                int avail = adjMask[u] & ~mask;
                while (avail != 0) {
                    int bit = avail & -avail;
                    int v = Integer.numberOfTrailingZeros(bit);
                    dp[mask | bit][v] = (dp[mask | bit][v] + ways) % MOD;
                    avail ^= bit;
                }
            }
        }

        long ans = 0;
        for (int u = 0; u < n; u++) {
            ans = (ans + dp[full - 1][u]) % MOD;
        }
        System.out.println(ans);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N^2 \cdot 2^N)$ worst case, and very fast in practice due to bitwise iteration over `avail`.

### Space Complexity:
$O(N \cdot 2^N)$ for the `dp` table.
