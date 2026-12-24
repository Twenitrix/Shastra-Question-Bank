# Editorial: Lucky Digit Sums

## Difficulty

Hard

## Prerequisites
- Digit Dynamic Programming
- Modular Arithmetic

## Problem Statement

Count integers in `[1, N]` ($N \le 10^{18}$) whose decimal digit sum is divisible by `K` ($1 \le K \le 100$).

## Explanation & Approach

### Step 1: Iterative Digit DP
Read `N` as a decimal string of length `L <= 19`. Scan digits left to right while maintaining two state arrays of size `K`:
- `dpTight[r]`: count of prefixes matching `N` exactly so far with digit sum $\equiv r \pmod K$.
- `dpLoose[r]`: count of prefixes strictly smaller than `N`'s prefix so far with digit sum $\equiv r \pmod K$.

At each position with digit `limit`:
- Loose states transition with any digit `0..9` to `nextLoose`.
- Tight states transition with `0 .. limit - 1` to `nextLoose`, and with `limit` to `nextTight`.

### Step 2: Exclude 0
Both tight and loose paths count numbers in `[0, N]`. Since `0` has digit sum `0 % K == 0`, subtracting `1` yields the count for `[1, N]`.

## Example

### Input:
```text
20 3
```

### Trace:
- After `'2'`: `dpTight[2]=1`, `dpLoose[0]=1, dpLoose[1]=1`.
- After `'0'`: `dpTight[2]=1`, `dpLoose[0] = 4 (0,3,6,9,12,15,18 -> 7 total with 0)`.
- Subtracting `0`: `7 - 1 = 6`.

Output: `6`

## Java Solution

```java
// Lucky Digit Sums - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNext()) return;
        String s = scanner.next();
        int k = scanner.nextInt();

        long[] dpTight = new long[k];
        long[] dpLoose = new long[k];
        dpTight[0] = 1;

        for (int i = 0; i < s.length(); i++) {
            int limit = s.charAt(i) - '0';
            long[] nextTight = new long[k];
            long[] nextLoose = new long[k];

            for (int r = 0; r < k; r++) {
                if (dpLoose[r] > 0) {
                    long ways = dpLoose[r];
                    for (int d = 0; d <= 9; d++) {
                        nextLoose[(r + d) % k] += ways;
                    }
                }
                if (dpTight[r] > 0) {
                    long ways = dpTight[r];
                    for (int d = 0; d < limit; d++) {
                        nextLoose[(r + d) % k] += ways;
                    }
                    nextTight[(r + limit) % k] += ways;
                }
            }
            dpTight = nextTight;
            dpLoose = nextLoose;
        }

        // Subtract 1 to exclude ticket number 0 (whose digit sum is 0)
        System.out.println(dpTight[0] + dpLoose[0] - 1);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(\log_{10}(N) \cdot K \cdot 10) \le 19 \times 100 \times 10 = 19,000$ operations.

### Space Complexity:
$O(K)$ auxiliary space.
