# Editorial: Most Points on a Line

## Difficulty

Hard

## Prerequisites
- Basic Geometry & Slopes
- Greatest Common Divisor (`gcd`)

## Problem Statement

Given `N` distinct integer points (`N <= 3000`, $|X|, |Y| \le 10^4$), find the maximum number of points lying on a single straight line.

## Explanation & Approach

### Step 1: Fix an Anchor Point `i`
A straight line is uniquely determined by an anchor point `P_i` and a normalized direction vector `(dy, dx)`.
For every point `P_j` (`j > i`):
1. Compute `dx = x[j] - x[i]` and `dy = y[j] - y[i]`.
2. Divide both by `g = gcd(|dx|, |dy|)` to reduce to lowest terms without using floating-point arithmetic (avoiding precision errors).
3. Canonicalize sign so `dx > 0` (or if `dx == 0`, `dy > 0`).

### Step 2: Pack & Sort Primitive Slopes
Pack `(dy, dx)` into a single 64-bit `long` key `(((long) dy) << 32) | (dx & 0xFFFFFFFFL)` and sort the primitive array `slopes[0 .. n - i - 2]`. Counting the longest run of identical `long` values plus `1` (for the anchor point itself) gives the largest line through `P_i`.

## Example

### Input:
```text
6
1 1
3 2
5 3
4 1
2 3
1 4
```

### Trace:
- For anchor `(3, 2)`: slopes to `(4, 1)` -> `(-1, 1)`, to `(2, 3)` -> `(-1, 1)`, to `(1, 4)` -> `(-1, 1)`. Run length = `3`, plus anchor = `4`.

Output: `4`

## Java Solution

```java
// Most Points on a Line - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int[] x = new int[n];
        int[] y = new int[n];
        for (int i = 0; i < n; i++) {
            x[i] = scanner.nextInt();
            y[i] = scanner.nextInt();
        }

        if (n <= 2) {
            System.out.println(n);
            return;
        }

        int best = 1;
        long[] slopes = new long[n];

        for (int i = 0; i < n; i++) {
            if (n - i <= best) break;
            int cnt = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = x[j] - x[i];
                int dy = y[j] - y[i];
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }
                slopes[cnt++] = (((long) dy) << 32) | (dx & 0xFFFFFFFFL);
            }
            Arrays.sort(slopes, 0, cnt);
            int run = 1;
            for (int k = 1; k < cnt; k++) {
                if (slopes[k] == slopes[k - 1]) {
                    run++;
                } else {
                    if (run + 1 > best) best = run + 1;
                    run = 1;
                }
            }
            if (run + 1 > best) best = run + 1;
        }

        System.out.println(best);
    }

    static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N^2 \log N)$, sorting primitive arrays with zero `HashMap` boxing overhead.

### Space Complexity:
$O(N)$ auxiliary space.
