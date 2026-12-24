# Editorial: Largest Solar Panel Area

## Difficulty

Hard

## Prerequisites
- Largest Rectangle in Histogram
- Monotonic Stack

## Problem Statement

Given an `N x M` binary grid (`N, M <= 1000`), find the maximum area of an axis-aligned sub-rectangle consisting entirely of `'1'`s.

## Explanation & Approach

### Step 1: Reduce 2D Grid to Row Histograms
Treat each row `i` as the base of a histogram: maintain `h[j]`, the number of consecutive `'1'`s directly above and including `(i, j)`.
- If cell `(i, j)` is `'1'`, `h[j] += 1`.
- Otherwise, `h[j] = 0`.

### Step 2: Largest Rectangle in Histogram via Monotonic Stack
For each row, find the maximum rectangular area in histogram `h[0..M-1]` in $O(M)$ time using an increasing stack of column indices (with a sentinel `curH = 0` at `j = M` to flush all remaining bars). When bar `stack[top]` is popped, its maximal left boundary is `stack[top - 1]` (or `-1`) and its right boundary is `j`, giving width `j - stack[top - 1] - 1`.

## Example

### Input:
```text
4 5
10100
10111
11111
10010
```

### Trace:
- Row 0 heights: `[1, 0, 1, 0, 0]` -> best area `1`
- Row 1 heights: `[2, 0, 2, 1, 1]` -> best area `3` (`1 x 3`)
- Row 2 heights: `[3, 1, 3, 2, 2]` -> best area `6` (`2 x 3` at cols 2..4)
- Row 3 heights: `[4, 0, 0, 3, 0]` -> best area `4`

Output: `6`

## Java Solution

```java
// Largest Solar Panel Area - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int[] h = new int[m];
        int[] stack = new int[m + 1];
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            String row = scanner.next();
            for (int j = 0; j < m; j++) {
                h[j] = (row.charAt(j) == '1') ? h[j] + 1 : 0;
            }
            int top = -1;
            for (int j = 0; j <= m; j++) {
                int curH = (j == m) ? 0 : h[j];
                while (top >= 0 && h[stack[top]] >= curH) {
                    int height = h[stack[top--]];
                    int width = (top >= 0) ? (j - stack[top] - 1) : j;
                    int area = height * width;
                    if (area > maxArea) maxArea = area;
                }
                stack[++top] = j;
            }
        }
        System.out.println(maxArea);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \cdot M)$, since each column is pushed and popped at most once per row.

### Space Complexity:
$O(M)$ for height and stack arrays.
