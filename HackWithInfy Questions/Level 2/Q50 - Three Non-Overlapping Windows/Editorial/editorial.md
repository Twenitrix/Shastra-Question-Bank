# Editorial: Three Non-Overlapping Windows

## Difficulty

Hard

## Prerequisites
- Sliding Window Sums
- Prefix & Suffix Maximums

## Problem Statement

Pick three non-overlapping contiguous subarrays of length `K` in an array of size `N` (`N <= 2 * 10^5`, `3K <= N`) to maximize their combined sum.

## Explanation & Approach

### Step 1: Collapse Windows into an Array `W`
Compute `W[i]` = sum of the length-`K` subarray starting at index `i`, for `0 <= i <= N - K` (`M = N - K + 1` windows total). Choosing three non-overlapping windows at indices `i < mid < j` simply means picking `i <= mid - K` and `j >= mid + K`.

### Step 2: Fix the Middle Window `mid`
Precompute in linear time:
- `leftBest[x] = max_{0 <= i <= x} W[i]`
- `rightBest[x] = max_{x <= j < M} W[j]`

For every valid middle window `mid` from `K` to `M - 1 - K`, the maximum achievable sum with that middle choice is:
`leftBest[mid - K] + W[mid] + rightBest[mid + K]`.

Take the maximum over all `mid`.

## Example

### Input:
```text
8 2
1 2 1 2 6 7 5 1
```

### Trace:
- Window sums `W`: `[3, 3, 3, 8, 13, 12, 6]` (`M = 7`).
- `mid = 2`: `leftBest[0] + W[2] + rightBest[4] = 3 + 3 + 13 = 19`.
- `mid = 3`: `leftBest[1] + W[3] + rightBest[5] = 3 + 8 + 12 = 23`.
- `mid = 4`: `leftBest[2] + W[4] + rightBest[6] = 3 + 13 + 6 = 22`.

Output: `23`

## Java Solution

```java
// Three Non-Overlapping Windows - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        long[] w = new long[n - k + 1];
        long[] a = new long[n];
        long sum = 0;
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextLong();
            sum += a[i];
            if (i >= k) sum -= a[i - k];
            if (i >= k - 1) w[i - k + 1] = sum;
        }

        int m = w.length;
        long[] leftBest = new long[m];
        long[] rightBest = new long[m];

        leftBest[0] = w[0];
        for (int i = 1; i < m; i++) {
            leftBest[i] = Math.max(leftBest[i - 1], w[i]);
        }

        rightBest[m - 1] = w[m - 1];
        for (int i = m - 2; i >= 0; i--) {
            rightBest[i] = Math.max(rightBest[i + 1], w[i]);
        }

        long ans = 0;
        for (int mid = k; mid <= m - 1 - k; mid++) {
            long cand = leftBest[mid - k] + w[mid] + rightBest[mid + k];
            if (cand > ans) ans = cand;
        }
        System.out.println(ans);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N)$ using three simple linear passes.

### Space Complexity:
$O(N)$ for window sums and prefix/suffix arrays.
