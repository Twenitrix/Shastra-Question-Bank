# Editorial: Minimizing Coins

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Unbounded Knapsack
- Greatest Common Divisor

## Problem Statement

You have an unlimited supply of coins of each of `n` different denominations. Find the smallest number of coins whose values add up to the target `x`. If the target cannot be reached exactly, report `-1`.

## Explanation & Approach

### Step 1: Avoid a Greedy Choice

Always taking the largest available coin can fail. For coins 1, 3 and 4 with target 6, greedy uses 4+1+1, but 3+3 needs only two coins. We use dynamic programming instead.

### Step 2: Reduce by the Common Divisor

Every possible sum is a multiple of the greatest common divisor (GCD) of the denominations. If the target is not divisible by this GCD, return -1 immediately. Otherwise divide the target and all denominations by the GCD. Scaling preserves both which combinations reach the target and how many coins they contain.

### Step 3: Define the Minimum-Coin State

Let `dp[s]` be the minimum number of coins needed to form sum `s`. Initialize `dp[0] = 0`; other states start at an unreachable sentinel `x+1`, since a reachable sum of `x` needs at most `x` positive coins.

### Step 4: Try Every Possible Last Coin

For every sum in increasing order, examine each coin `c <= s`. If `s-c` is reachable, the candidate answer is `dp[s-c] + 1`. Take the minimum.

`dp[s] = min(dp[s-c]+1)` over all coins `c <= s` with reachable predecessor states.

Because coins are positive, all predecessor states have already been solved. Every optimal multiset has a last coin, and each proposed transition forms a valid sum. This proves optimality by induction on `s`.

### Step 5: Return the Result

Sort the scaled coins to stop checking once a coin exceeds the current sum. If `dp[x]` still equals the sentinel, the target is unreachable; otherwise return the stored minimum.

## Example

### Input:

```text
3 11
1 5 7
```

### Trace:

The best choice is two coins of value 5 and one coin of value 1, giving a total of 11 with three coins. No single coin equals 11 and no pair of the available denominations sums to 11, so three is optimal.

### Output:

```text
3
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    static int minimum(int[] coins, int target) {
        int g = 0;
        for (int c : coins) g = gcd(g, c);
        if (target % g != 0) return -1;

        target /= g;
        for (int i = 0; i < coins.length; i++) coins[i] /= g;
        Arrays.sort(coins);

        int inf = target + 1;
        int[] dp = new int[target + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;
        for (int s = 1; s <= target; s++) {
            int best = inf;
            for (int c : coins) {
                if (c > s) break;
                if (dp[s - c] < inf) best = Math.min(best, dp[s - c] + 1);
            }
            dp[s] = best;
        }
        return dp[target] == inf ? -1 : dp[target];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), x = fs.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) coins[i] = fs.nextInt();
        return minimum(coins, x) + "\n";
    }

    public static void main(String[] args) throws Exception {
        System.out.print(solve(new FastScanner(System.in)));
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        FastScanner(InputStream in) { this.in = in; }
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }
        int nextInt() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing integer");
            } while (c <= ' ');
            int n = 0;
            while (c >= '0' && c <= '9') {
                n = n * 10 + c - '0';
                c = read();
            }
            return n;
        }
    }
}
```

## Complexity Analysis

Let `X` be the scaled target after the optional GCD reduction and `C` the largest denomination.

- **Time Complexity:** `O(n log C + n log n + nX)` for the GCD calculations, sorting and dynamic programming.
- **Space Complexity:** `O(X+n)` for the DP array and denominations.

## Source

[Minimizing Coins](https://cses.fi/problemset/task/1634)
