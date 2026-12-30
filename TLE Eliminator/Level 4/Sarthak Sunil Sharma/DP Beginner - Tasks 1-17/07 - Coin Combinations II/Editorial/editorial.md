# Editorial: Coin Combinations II

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Unbounded Knapsack
- Counting Combinations
- Modular Arithmetic

## Problem Statement

Given distinct positive coin denominations and a target `x`, count the different multisets of coins having total value `x`. Each denomination can be used as many times as necessary. Changing the order of the same coins does not create a new combination. Report the count modulo `10^9 + 7`.

## Explanation & Approach

### Step 1: Define the State

Let `dp[s]` represent the number of combinations of the denominations processed so far that produce sum `s`. Initially no denominations are available, so only the empty combination is possible: `dp[0] = 1`, and all positive sums have count zero.

### Step 2: Process One Coin Denomination

When introducing a coin with value `c`, a combination either contains no copies of this coin or contains at least one copy. Combinations with no copies were already counted before this denomination was introduced.

Removing one copy of `c` from a combination containing it leaves a combination of sum `s-c`, possibly containing further copies of `c`. Therefore add the current `dp[s-c]` to the previous count `dp[s]`.

### Step 3: Choose the Correct Loop Ordering

Loop over denominations first. For each coin, loop over sums from `c` up to `x` in increasing order:

`dp[s] = (dp[s] + dp[s-c]) mod MOD`.

Ascending sums allow unlimited copies of the denomination. Processing coins in the outer loop ensures that each multiset is represented by its denomination counts rather than its arrangement. Unlike Coin Combinations I, permutations are not counted separately.

### Step 4: Use Modular Arithmetic

All counts are kept below `10^9+7`. The sum of two reduced counts fits in Java's signed `int`, so subtract the modulus once when needed.

### Step 5: Return the Target

After processing all denominations, `dp[x]` counts every valid multiset exactly once. It is zero when the target cannot be formed.

## Example

### Input:

```text
3 9
2 3 5
```

### Trace:

There are three distinct multisets: `{2,2,5}`, `{3,3,3}` and `{2,2,2,3}`. Rearranging the coins within a multiset does not change the combination, so the answer is 3.

### Output:

```text
3
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final int MOD = 1000000007;

    static int count(int[] coins, int target) {
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int c : coins) {
            for (int s = c; s <= target; s++) {
                int ways = dp[s] + dp[s - c];
                if (ways >= MOD) ways -= MOD;
                dp[s] = ways;
            }
        }
        return dp[target];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), x = fs.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) coins[i] = fs.nextInt();
        return count(coins, x) + "\n";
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
        String next() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing token");
            } while (c <= ' ');
            StringBuilder s = new StringBuilder();
            while (c > ' ') {
                s.append((char)c);
                c = read();
            }
            return s.toString();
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

- **Time Complexity:** `O(nx)`, with at most `x` updates per denomination.
- **Space Complexity:** `O(x+n)` for the DP table and input coins.

## Source

[Coin Combinations II](https://cses.fi/problemset/task/1636)
