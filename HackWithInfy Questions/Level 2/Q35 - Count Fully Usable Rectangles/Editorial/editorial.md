# Editorial: Count Fully Usable Rectangles

## Difficulty

Hard

## Prerequisites
- Histogram Representation
- Monotonic Stack + DP

## Problem Statement

Count all sub-rectangles containing only `'1'`s in an `N x M` binary grid (`N, M <= 1000`). Note that for a full `1000 x 1000` grid, the count is $\binom{1001}{2}^2 \approx 2.5 \times 10^{11}$, which requires `long`.

## Explanation & Approach

### Step 1: Fix the Bottom-Right Corner `(i, j)`
Maintain column heights `h[j]` (consecutive `'1'`s ending at `(i, j)`). Let `dp[j]` be the number of all-`'1'` rectangles whose bottom-right corner is `(i, j)`.

### Step 2: Monotonic Increasing Stack
Find the nearest column `prev < j` with `h[prev] < h[j]`:
- For left boundaries strictly after `prev` (`prev + 1 .. j`), the minimum height across `[left .. j]` is `h[j]`, giving `h[j] * (j - prev)` rectangles.
- For left boundaries `<= prev`, the rectangles extend those ending at `(i, prev)` — which is already computed in `dp[prev]`!

Therefore:
$$dp[j] = dp[prev] + h[j] \cdot (j - prev)$$
(or `h[j] * (j + 1)` if no smaller bar exists to the left). Accumulate `ans += dp[j]`.

## Example

### Input:
```text
2 2
11
11
```

### Trace:
- Row 0 (`h = [1, 1]`): `dp = [1, 2]`, sum = `3`.
- Row 1 (`h = [2, 2]`): `dp = [2, 4]`, sum = `6`.
- Total = `3 + 6 = 9`.

Output: `9`

## Java Solution

```java
// Count Fully Usable Rectangles - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[] h = new int[m];
        int[] stack = new int[m];
        long[] dp = new long[m];
        long ans = 0;

        for (int i = 0; i < n; i++) {
            String row = scanner.next();
            int top = -1;
            for (int j = 0; j < m; j++) {
                h[j] = (row.charAt(j) == '1') ? h[j] + 1 : 0;
                while (top >= 0 && h[stack[top]] >= h[j]) {
                    top--;
                }
                if (top >= 0) {
                    int prev = stack[top];
                    dp[j] = dp[prev] + (long) h[j] * (j - prev);
                } else {
                    dp[j] = (long) h[j] * (j + 1);
                }
                stack[++top] = j;
                ans += dp[j];
            }
        }
        System.out.println(ans);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \cdot M)$, since each column is pushed and popped at most once per row.

### Space Complexity:
$O(M)$ auxiliary space.
