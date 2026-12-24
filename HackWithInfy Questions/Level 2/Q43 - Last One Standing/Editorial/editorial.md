# Editorial: Last One Standing

## Difficulty

Hard

## Prerequisites
- Josephus Problem Recurrence
- Mathematical Step Skipping

## Problem Statement

Compute the 1-indexed Josephus survivor `J(N, K)` for $N \le 10^{18}$ and $K \le 10^5$.

## Explanation & Approach

### Step 1: Classic Recurrence
In 0-based indexing:
$$f(1) = 0, \quad f(i) = (f(i - 1) + K) \bmod i$$
For $N \le 10^{18}$, iterating `i = 2..N` one step at a time is impossible.

### Step 2: Batch-Skipping When No Modulo Wrap Occurs
First handle `K == 1` directly: people `1, 2, ..., N - 1` are removed in order, leaving `N`.

For `K >= 2`, whenever `ans + K < i`, the modulo operation `% i` is a no-op (`ans` increases by `K` and `i` increases by `1`). We can advance `s` steps at once as long as:
$$ans + s \cdot K < i + s - 1 \iff s \cdot (K - 1) \le i - ans - 2$$
Taking `s = min(n - i + 1, (i - ans - 2) / (K - 1))` skips all non-wrapping steps in $O(1)$. Each wrap multiplies `i` by roughly $\frac{K}{K - 1}$, reducing total loop iterations to $O(K \log N)$.

## Example

### Input:
```text
7 3
```

### Trace:
- `i=2`: `(0+3)%2 = 1`
- `i=3`: `(1+3)%3 = 1`
- `i=4`: `(1+3)%4 = 0`
- `i=5`: `0+3 < 5` -> jumps to `ans = 3, i = 6`
- `i=6`: `(3+3)%6 = 0`
- `i=7`: `0+3 < 7` -> `ans = 3, i = 8`
- 1-indexed output: `3 + 1 = 4`.

Output: `4`

## Java Solution

```java
// Last One Standing - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLong()) return;
        long n = scanner.nextLong();
        long k = scanner.nextLong();

        if (k == 1) {
            System.out.println(n);
            return;
        }

        long ans = 0; // 0-indexed survivor
        long i = 2;
        while (i <= n) {
            if (ans + k < i) {
                long steps = (i - ans - 2) / (k - 1);
                if (steps < 1) steps = 1;
                if (i + steps - 1 > n) steps = n - i + 1;
                ans += steps * k;
                i += steps;
            } else {
                ans = (ans + k) % i;
                i++;
            }
        }

        System.out.println(ans + 1);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(K \log N)$ — at most a few million operations even at $N = 10^{18}, K = 10^5$.

### Space Complexity:
$O(1)$ extra space.
