# Editorial: Smallest Team Covering All Skills

## Difficulty

Hard

## Prerequisites
- Bitmask Representation
- 0/1 Knapsack-style Bitmask DP

## Problem Statement

Given `S` required skills (`S <= 16`) and `N` candidates (`N <= 60`), each knowing a subset of skills, find the minimum number of candidates needed so their union covers all `S` skills, or `-1` if impossible.

## Explanation & Approach

### Step 1: Encode Each Candidate as a Bitmask
Represent each candidate's skill list as a `S`-bit integer `cmask`, where bit `k - 1` is `1` if the candidate knows skill `k`. Empty masks (`0`) and duplicate masks do not improve any team, so deduplicate with a `HashSet`.

### Step 2: Bitmask DP
Let `dp[mask]` be the minimum number of candidates required to cover the set of skills `mask`. Initialize `dp[0] = 0` and all other entries to `INF`.
For each candidate bitmask `cmask`, update:
`dp[mask | cmask] = min(dp[mask | cmask], dp[mask] + 1)`
Iterating `mask` from `(1 << S) - 1` down to `0` ensures each candidate is used at most once per transition (0/1 knapsack order, though even multiple uses cannot help here).

Finally, if `dp[(1 << S) - 1] >= INF`, return `-1`; otherwise return `dp[(1 << S) - 1]`.

## Example

### Input:
```text
4 4
2 1 2
2 2 3
2 3 4
2 4 1
```

### Trace:
- Masks: `0011 (3)`, `0110 (6)`, `1100 (12)`, `1001 (9)`.
- `dp[0011] = 1`, `dp[0011 | 1100] = dp[1111] = 2`.

Output: `2`

## Java Solution

```java
// Smallest Team Covering All Skills - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int s = scanner.nextInt();
        int n = scanner.nextInt();

        Set<Integer> uniqueMasks = new HashSet<>();
        for (int i = 0; i < n; i++) {
            int m = scanner.nextInt();
            int mask = 0;
            for (int j = 0; j < m; j++) {
                int skill = scanner.nextInt();
                mask |= (1 << (skill - 1));
            }
            if (mask != 0) uniqueMasks.add(mask);
        }

        int full = (1 << s) - 1;
        int[] dp = new int[1 << s];
        int INF = 1_000_000;
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int cmask : uniqueMasks) {
            for (int mask = full; mask >= 0; mask--) {
                if (dp[mask] == INF) continue;
                int next = mask | cmask;
                if (dp[mask] + 1 < dp[next]) {
                    dp[next] = dp[mask] + 1;
                }
            }
        }

        System.out.println(dp[full] >= INF ? -1 : dp[full]);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \cdot 2^S)$, at most $60 \times 65,536 \approx 3.9 \times 10^6$ operations.

### Space Complexity:
$O(2^S)$ for the DP array.
