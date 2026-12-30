# Editorial: Money Sums

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Subset Sum
- Boolean Arrays
- 0-1 Knapsack

## Problem Statement

You are given `n` coins, each with a positive value. A coin can be used at most once even if several coins have the same value. Determine all distinct positive sums that can be formed by choosing a subset of the coins, and list those sums in increasing order.

## Explanation & Approach

### Step 1: Bound the Possible Sums

Let `S` be the sum of all coin values. No subset can exceed `S`, which is at most 100000. We can represent possible sums using a boolean array indexed from zero to `S`.

### Step 2: Define the Reachability State

Let `possible[s]` be true exactly when some subset of the coins processed so far sums to `s`.

Initialize `possible[0] = true`, representing the empty subset. All positive sums initially remain unreachable.

### Step 3: Process Each Coin Once

When adding a coin of value `c`, any previous reachable sum `s-c` can be extended by that coin to reach sum `s`. A sum that was already reachable also stays reachable, because the new coin can be skipped.

The transition is:

`possible[s] = possible[s] OR possible[s-c]` for `s >= c`.

Update sums from high to low. That way `possible[s-c]` still describes earlier coins, so one physical coin cannot be used multiple times. Equal-valued physical coins are processed separately, as required.

### Step 4: Restrict the Loop to the Current Total

Maintain the total of the coins processed so far. No larger sum can be reached, so it is sufficient to start each descending loop at this current total. This reduces unnecessary work.

### Step 5: Collect the Distinct Positive Sums

Scan the table from 1 through `S`. Every true entry is one distinct attainable sum. Count the entries and print them in this same increasing order. The empty sum zero is deliberately excluded.

## Example

### Input:

```text
4
4 2 5 2
```

### Trace:

Starting at sum zero, adding coin 4 allows sums {0,4}. Adding the first 2 produces {0,2,4,6}. Adding 5 produces {0,2,4,5,6,7,9,11}. Adding the final coin 2 produces {0,2,4,5,6,7,8,9,11,13}. Remove zero (the empty subset) to obtain nine positive sums.

### Output:

```text
9
2 4 5 6 7 8 9 11 13
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static String reachableSums(int[] coins) {
        int total = 0;
        for (int c : coins) total += c;

        boolean[] possible = new boolean[total + 1];
        possible[0] = true;
        int processed = 0;
        for (int c : coins) {
            processed += c;
            for (int s = processed; s >= c; s--) {
                if (possible[s - c]) possible[s] = true;
            }
        }

        int count = 0;
        for (int s = 1; s <= total; s++) {
            if (possible[s]) count++;
        }

        StringBuilder out = new StringBuilder().append(count).append('\n');
        boolean first = true;
        for (int s = 1; s <= total; s++) {
            if (possible[s]) {
                if (!first) out.append(' ');
                out.append(s);
                first = false;
            }
        }
        return out.append('\n').toString();
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        int[] coins = new int[n];
        for (int i = 0; i < n; i++) coins[i] = fs.nextInt();
        return reachableSums(coins);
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

Let `S = sum(x_i)`, with `S <= 100000`.

- **Time Complexity:** `O(nS)` in the worst case, plus `O(S)` to collect the result.
- **Space Complexity:** `O(S+n)` for the boolean table and coins, plus the output buffer.

## Source

[Money Sums](https://cses.fi/problemset/task/1745)
