# Editorial: Boredom

## Difficulty

Medium

## Prerequisites
- Frequency Arrays
- Dynamic Programming
- 64-bit Integer Arithmetic

## Problem Statement

Alex has a list of `n` positive integers. Selecting an occurrence with value `v` awards `v` points and removes that occurrence along with all remaining occurrences of values `v-1` and `v+1`. Alex can repeat this operation while elements remain. Find the greatest total score he can obtain.

## Explanation & Approach

### Step 1: Group Equal Values

Once value `v` is chosen, all copies of `v-1` and `v+1` disappear. The other copies of `v` remain available. Because every copy awards positive points, collecting all remaining copies of the chosen value is never worse.

Consequently, a chosen value contributes `gain[v] = v * frequency[v]`. Two neighboring values cannot both be chosen, but non-neighboring values do not conflict.

The order of the original array therefore no longer matters.

### Step 2: Define the Dynamic Programming State

Let `dp[v]` be the maximum score obtainable using only values from 1 through `v`. Set the empty-prefix score to zero.

At value `v`, either skip it and keep the result for `v-1`, or choose it, collect its entire gain, and combine it with the best solution up to `v-2`.

`dp[v] = max(dp[v-1], dp[v-2] + gain[v])`.

This recurrence is equivalent to choosing a maximum-weight set of non-adjacent vertices on a path of integer values. These two choices cover all possibilities.

### Step 3: Compress the DP

Only the two preceding scores are needed. Store them in rolling variables and scan values in increasing order. Values absent from the array have zero gain and are handled naturally.

### Step 4: Avoid Integer Overflow

For example, 100000 occurrences of 100000 produce 10000000000 points, beyond the range of a signed 32-bit integer. Store gains and accumulated scores in Java `long` variables.

The score after processing the largest value present in the input is the required answer.

## Example

### Input:

```text
9
1 2 1 3 2 2 2 2 3
```

### Trace:

The list contains two 1s, five 2s and two 3s. Choosing value 2 removes all 1s and 3s, so collecting all five 2s earns 10 points. Alternatively, the values 1 and 3 can be collected together for `2*1 + 2*3 = 8` points. The maximum is 10.

### Output:

```text
10
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final int LIMIT = 100000;

    static long maximumScore(long[] gain, int maxValue) {
        long prev2 = 0, prev1 = 0;
        for (int v = 1; v <= maxValue; v++) {
            long current = Math.max(prev1, prev2 + gain[v]);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        long[] gain = new long[LIMIT + 1];
        int maxValue = 0;
        for (int i = 0; i < n; i++) {
            int v = fs.nextInt();
            gain[v] += v;
            maxValue = Math.max(maxValue, v);
        }
        return maximumScore(gain, maxValue) + "\n";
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

Let `M` denote the largest input value (at most 100000).

- **Time Complexity:** `O(n+M)` for aggregation and the state scan.
- **Space Complexity:** `O(100000)` for the gain array at the problem's fixed maximum value, and `O(1)` auxiliary space for the rolling DP.

## Source

[Boredom](https://codeforces.com/problemset/problem/455/A)
