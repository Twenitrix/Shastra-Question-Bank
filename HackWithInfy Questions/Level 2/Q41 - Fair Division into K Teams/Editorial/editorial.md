# Editorial: Fair Division into K Teams

## Difficulty

Hard

## Prerequisites
- Bitmask Dynamic Programming
- Subset Partitioning

## Problem Statement

Determine whether `N` positive integers (`1 <= K <= N <= 16`) can be partitioned into `K` non-empty subsets of equal sum.

## Explanation & Approach

### Step 1: Necessary Checks
Let `total = sum(A)`.
- If `total % K != 0`, equal division is impossible (`NO`).
- Let `target = total / K`. If any player has `A[i] > target`, no team can contain that player without exceeding `target` (`NO`).

### Step 2: Bitmask DP Modulo `target`
Fill teams sequentially one after another. Let `dp[mask]` be the current partial sum inside the active team modulo `target` (in `[0, target - 1]`) if the subset `mask` can be validly built, or `-1` if unreachable.
- Whenever `dp[mask] + A[i] <= target`, adding player `i` either continues the active team or completes it cleanly (wrapping `(dp[mask] + A[i]) % target` back to `0`).
- Because all `A[i] >= 1`, `dp[(1 << N) - 1] == 0` guarantees all `K` teams are non-empty and sum to `target`.

## Example

### Input:
```text
7 4
4 3 2 3 5 2 1
```

### Trace:
- `total = 20`, `target = 5`.
- Every element `<= 5`.
- Bitmask transitions build teams `(5)`, `(4+1)`, `(3+2)`, `(3+2)` reaching `dp[127] = 0`.

Output: `YES`

## Java Solution

```java
// Fair Division into K Teams - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] a = new int[n];
        int total = 0, maxVal = 0;
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
            total += a[i];
            if (a[i] > maxVal) maxVal = a[i];
        }

        if (total % k != 0) {
            System.out.println("NO");
            return;
        }
        int target = total / k;
        if (maxVal > target) {
            System.out.println("NO");
            return;
        }

        int full = 1 << n;
        int[] dp = new int[full];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < full; mask++) {
            if (dp[mask] == -1) continue;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && dp[mask] + a[i] <= target) {
                    int next = mask | (1 << i);
                    dp[next] = (dp[mask] + a[i]) % target;
                }
            }
        }

        System.out.println(dp[full - 1] == 0 ? "YES" : "NO");
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \cdot 2^N)$, at most $16 \times 65,536 \approx 10^6$ operations.

### Space Complexity:
$O(2^N)$ for the DP table.
