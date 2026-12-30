# Editorial: Candies

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Bounded Counting
- Sliding Windows
- Modular Arithmetic

## Problem Statement

There are `N` distinguishable children and exactly `K` identical candies to distribute. Child `i` can receive any integer amount from zero through `a_i`. Count all distributions in which every candy is assigned and no child exceeds their limit. Two distributions differ if at least one child receives a different amount. Return the count modulo `10^9 + 7`.

## Explanation & Approach

### Step 1: Define the Counting State

Let `dp[s]` be the number of ways to distribute exactly `s` candies among the children processed so far. Before processing anyone, only zero candies can be distributed, in exactly one way. Initialize `dp[0] = 1`, and all other entries to zero.

### Step 2: Introduce the Next Child

If the next child has limit `a`, assigning them `d` candies leaves `s-d` candies for the earlier children. The valid choices satisfy `0 <= d <= min(a,s)`.

The next row is therefore:

`next[s] = dp[s] + dp[s-1] + ... + dp[max(0,s-a)]`.

Different values of `d` describe disjoint sets of distributions. Every valid distribution has exactly one such assignment for the new child, proving the recurrence.

### Step 3: Replace the Inner Sum with a Sliding Window

Directly summing all predecessor states for every target could take `O(NK^2)` time. Instead, scan `s` from zero to `K` while maintaining a running sum of the previous row's entries from `max(0,s-a)` through `s`.

At each position, add `dp[s]` and, if `s-a-1 >= 0`, subtract `dp[s-a-1]`. The running sum is precisely the required `next[s]`.

After each addition or subtraction, normalize the running sum modulo `10^9+7`. Each update takes constant time.

### Step 4: Reuse Two Rows

The new row must be computed using only the previous row. Keep two arrays of size `K+1`, swapping their roles after every child. All entries of the next row are overwritten on each iteration.

### Step 5: Handle Edge Cases

If `K = 0`, giving zero candies to every child is the unique distribution. A limit of zero makes that child receive no candies. If the total of the limits is smaller than `K`, no valid distribution exists; the DP yields zero.

The final state `dp[K]` is the required count.

## Example

### Input:

```text
3 4
1 2 3
```

### Trace:

The allowed allocation triples are `(0,1,3)`, `(0,2,2)`, `(1,0,3)`, `(1,1,2)` and `(1,2,1)`. Each adds up to four candies and respects the three children's limits, so the answer is five.

### Output:

```text
5
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final int MOD = 1000000007;

    static int count(int[] limits, int k) {
        int[] dp = new int[k + 1];
        int[] next = new int[k + 1];
        dp[0] = 1;

        for (int a : limits) {
            int window = 0;
            for (int s = 0; s <= k; s++) {
                window += dp[s];
                if (window >= MOD) window -= MOD;
                int removed = s - a - 1;
                if (removed >= 0) {
                    window -= dp[removed];
                    if (window < 0) window += MOD;
                }
                next[s] = window;
            }
            int[] temp = dp;
            dp = next;
            next = temp;
        }
        return dp[k];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), k = fs.nextInt();
        int[] limits = new int[n];
        for (int i = 0; i < n; i++) limits[i] = fs.nextInt();
        return count(limits, k) + "\n";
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

- **Time Complexity:** `O(N(K+1))` because the window takes constant time per state.
- **Space Complexity:** `O(K+N)` for two DP rows and the input limits.

## Source

[Candies](https://atcoder.jp/contests/dp/tasks/dp_m)
