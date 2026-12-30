# Editorial: Knapsack 2

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- 0-1 Knapsack
- Subset Selection
- 64-bit Integer Arithmetic

## Problem Statement

There are `N` items. Item `i` has weight `w_i` and value `v_i`. Choose a subset of the items, using each item at most once, subject to the total weight being no greater than the knapsack capacity `W`. Determine the largest total value attainable.

## Explanation & Approach

### Step 1: Observe the Important Constraint

The capacity can be as large as one billion, so a DP array indexed by total weight would be too large. On the other hand, each item is worth at most 1000 and there are at most 100 items. The sum of all item values `V` is therefore at most 100000.

Use total value as the state dimension, instead of total weight.

### Step 2: Define the Minimum-Weight State

Let `dp[v]` be the smallest weight of a subset of the items processed so far having total value exactly `v`. Initialize `dp[0] = 0` and all other states to an unreachable sentinel.

If no subset reaches a particular value, its state stays at the sentinel.

### Step 3: Process Each Item Exactly Once

For an item with weight `w` and value `a`, either skip the item, keeping the previous minimum weight, or select it and extend a subset of total value `v-a`.

`dp[v] = min(dp[v], dp[v-a] + w)` for `v >= a` when the predecessor is reachable.

Consider target values in descending order. Then `dp[v-a]` still refers to a subset of earlier items, so the current item cannot be selected twice. We need only scan values up to the sum of values processed so far.

### Step 4: Use 64-bit Weights

An individual weight may be one billion, and a sum of 100 such weights can reach one hundred billion. Store minimum weights in Java `long`, and use a sufficiently large unreachable sentinel. Do not add weights to unreachable states.

### Step 5: Select the Best Feasible Value

After processing all items, scan possible values from largest to smallest. The first value whose minimum required weight is at most `W` is the maximum achievable value.

The transition is correct because every subset either contains the current item or does not. Keeping the least weight for each exact value cannot remove a better future solution: any heavier subset of the same value is never preferable.

## Example

### Input:

```text
3 8
3 30
4 50
5 60
```

### Trace:

Selecting items 1 and 3 gives total weight `3+5=8` and total value `30+60=90`. Selecting items 1 and 2 gives value 80, while items 2 and 3 exceed the weight capacity. Taking all three also exceeds the capacity. Therefore 90 is optimal.

### Output:

```text
90
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static int maximumValue(int[] weights, int[] values, int capacity) {
        int totalValue = 0;
        for (int v : values) totalValue += v;

        long inf = Long.MAX_VALUE / 4;
        long[] dp = new long[totalValue + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;

        int processedValue = 0;
        for (int i = 0; i < weights.length; i++) {
            int w = weights[i], v = values[i];
            processedValue += v;
            for (int s = processedValue; s >= v; s--) {
                if (dp[s - v] != inf) {
                    dp[s] = Math.min(dp[s], dp[s - v] + w);
                }
            }
        }

        for (int s = totalValue; s >= 0; s--) {
            if (dp[s] <= capacity) return s;
        }
        return 0;
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), capacity = fs.nextInt();
        int[] weights = new int[n], values = new int[n];
        for (int i = 0; i < n; i++) {
            weights[i] = fs.nextInt();
            values[i] = fs.nextInt();
        }
        return maximumValue(weights, values, capacity) + "\n";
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

Let `V` be the sum of all item values, with `V <= 100000`.

- **Time Complexity:** `O(NV)` for the item transitions and final scan.
- **Space Complexity:** `O(V+N)` for the DP array and item data.

## Source

[Knapsack 2](https://atcoder.jp/contests/dp/tasks/dp_e)
