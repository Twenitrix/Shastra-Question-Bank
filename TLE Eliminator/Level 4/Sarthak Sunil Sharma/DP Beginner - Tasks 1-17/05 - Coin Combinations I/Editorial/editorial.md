# Editorial: Coin Combinations I

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Recurrence Relations
- Modular Arithmetic
- Unbounded Coin Selection

## Problem Statement

Given distinct positive coin denominations and a target `x`, count the ordered sequences of coins that sum to `x`. A denomination can be used any number of times. Different orders are counted separately. Output the count modulo `10^9 + 7`.

## Explanation & Approach

### Step 1: Define the State

Let `dp[s]` represent the number of ordered coin sequences with total `s`. The empty sequence gives `dp[0] = 1`. All other states are computed in increasing order of sum.

### Step 2: Choose the Last Coin

Each non-empty sequence has a unique last denomination `c`. Removing that coin gives a sequence whose total is `s-c`. Conversely, appending `c` to any such sequence creates one valid sequence of total `s`.

Thus:
`dp[s] = sum(dp[s-c])` over all denominations `c <= s`.

The choices of last coin partition the answer, so the recurrence neither misses nor double-counts any ordered sequence.

### Step 3: Use the Correct Loop Ordering

Process sums in the outer loop and denominations in the inner loop. This makes `[2,3]` and `[3,2]` distinct. Iterating denominations in the outer loop would instead count unordered multisets, which is a different problem.

### Step 4: Apply the Modulus Safely

Sort the denominations and stop the inner loop as soon as a coin exceeds the current sum. Each predecessor has been reduced modulo `10^9+7`. Accumulate at most 100 such values in a Java `long` before taking the modulus once for the current state. An `int` accumulator could overflow, but the long accumulator is safe under these constraints.

### Step 5: Return the Target State

The final answer is `dp[x]`. If the target is impossible, no transition contributes to its state and the result is naturally zero.

## Example

### Input:

```text
3 9
2 3 5
```

### Trace:

For target 9, there are three permutations of the multiset containing 2, 2 and 5; one sequence containing three 3s; and four permutations of the multiset containing 2, 2, 2 and 3. That gives `3 + 1 + 4 = 8` ordered sequences.

### Output:

```text
8
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final int MOD = 1000000007;

    static int count(int[] coins, int target) {
        Arrays.sort(coins);
        int[] dp = new int[target + 1];
        dp[0] = 1;
        for (int s = 1; s <= target; s++) {
            long ways = 0;
            for (int c : coins) {
                if (c > s) break;
                ways += dp[s - c];
            }
            dp[s] = (int)(ways % MOD);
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

- **Time Complexity:** `O(n log n + nx)` for sorting and processing at most `n` coins per sum.
- **Space Complexity:** `O(x+n)` for the DP array and sorted denominations.

## Source

[Coin Combinations I](https://cses.fi/problemset/task/1635)
