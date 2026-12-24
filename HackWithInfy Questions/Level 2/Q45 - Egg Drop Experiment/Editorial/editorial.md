# Editorial: Egg Drop Experiment

## Difficulty

Hard

## Prerequisites
- Dynamic Programming (State Inversion)

## Problem Statement

Given `K` eggs (`1 <= K <= 100`) and `N` floors (`1 <= N <= 10^9`), determine the minimum number of drops needed in the worst case to guarantee finding the critical floor `F`.

## Explanation & Approach

### Step 1: Invert the DP Question
Instead of asking *"min drops for `(k, n)`"*, ask:
> *"With `m` drops and `k` eggs, what is the **maximum number of floors** `dp[k]` we can resolve with certainty?"*

On the first drop at some floor `x`:
- If the egg breaks: we have `m - 1` drops and `k - 1` eggs left, covering up to `prev_dp[k - 1]` floors below `x`.
- If the egg survives: we have `m - 1` drops and `k` eggs left, covering up to `prev_dp[k]` floors above `x`.
- Including floor `x` itself:
  $$dp_{new}[k] = dp_{old}[k] + dp_{old}[k - 1] + 1$$

### Step 2: Handle `K = 1` Safely
If `K = 1`, we must drop linearly floor by floor, taking `N` drops (`N <= 10^9`). Handling `K == 1` in $O(1)$ avoids looping $10^9$ times. For `K >= 2`, `moves` is at most $\lceil \sqrt{2 \cdot 10^9} \rceil \approx 44,721$, which finishes instantaneously!

## Example

### Input:
```text
3 14
```

### Trace:
- `moves = 1`: `dp = [0, 1, 1, 1]`
- `moves = 2`: `dp = [0, 2, 3, 3]`
- `moves = 3`: `dp = [0, 3, 6, 7]`
- `moves = 4`: `dp = [0, 4, 10, 14]` -> `dp[3] = 14 >= 14`, stop!

Output: `4`

## Java Solution

```java
// Egg Drop Experiment - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int k = scanner.nextInt();
        long n = scanner.nextLong();

        if (k == 1) {
            System.out.println(n);
            return;
        }

        long[] dp = new long[k + 1];
        long moves = 0;
        while (dp[k] < n) {
            moves++;
            for (int e = k; e >= 1; e--) {
                dp[e] = dp[e] + dp[e - 1] + 1;
                if (dp[e] > n) dp[e] = n;
            }
        }
        System.out.println(moves);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(1)$ when `K = 1`; $O(K \cdot \text{moves})$ otherwise, at most $\approx 9 \times 10^4$ operations when `K = 2, N = 10^9` and far fewer for larger `K`.

### Space Complexity:
$O(K)$ extra space.
