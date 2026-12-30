# Editorial: Removing Digits

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Decimal Digit Extraction
- Shortest Paths in a Directed Acyclic Graph

## Problem Statement

Start with a positive integer `n`. During one operation, choose a nonzero decimal digit that appears in the current value and subtract that digit from it. Determine the minimum number of operations required to reach zero. Subtracting a zero digit has no effect and can never improve an optimal solution.

## Explanation & Approach

### Step 1: Define the State

Let `dp[s]` be the minimum number of digit-subtraction operations needed to reduce `s` to zero. Set `dp[0] = 0` because zero is already the destination.

### Step 2: Consider Every Legal First Operation

Extract the decimal digits of `s` using repeated remainder and division by ten. For every nonzero digit `d` present in `s`, the first operation may move from `s` to `s-d`.

After that operation, the optimal cost of the remaining path is `dp[s-d]`. Thus:

`dp[s] = 1 + min(dp[s-d])` over the nonzero digits of `s`.

At least one nonzero digit is present in every positive number, so this recurrence always has a valid choice.

### Step 3: Fill the DP Table in Increasing Order

Since `d > 0`, the new number is strictly smaller. When processing `s`, every possible state `s-d` has already been computed. Duplicate digits give the same candidate and do not affect the minimum.

Every valid path starts with one of these moves, and each candidate appends an optimal path starting at the smaller state. Hence the recurrence is correct by induction.

### Step 4: Return the Minimum

Compute states from 1 through `n`, then return `dp[n]`. The solution only needs to inspect at most seven digits per state under the given constraint.

## Example

### Input:

```text
27
```

### Trace:

One shortest sequence is `27 -> 20 -> 18 -> 10 -> 9 -> 0`. The subtracted digits are 7, 2, 8, 1 and 9, each present in the number immediately before the subtraction. Five operations are sufficient, and the DP recurrence establishes that no shorter sequence reaches zero.

### Output:

```text
5
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static int minimumSteps(int n) {
        int[] dp = new int[n + 1];
        for (int s = 1; s <= n; s++) {
            int best = s; // At most s positive subtractions are needed.
            int digits = s;
            while (digits > 0) {
                int d = digits % 10;
                if (d != 0) best = Math.min(best, 1 + dp[s - d]);
                digits /= 10;
            }
            dp[s] = best;
        }
        return dp[n];
    }

    static String solve(FastScanner fs) throws IOException {
        return minimumSteps(fs.nextInt()) + "\n";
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

- **Time Complexity:** `O(n log(n+1))`, since each of the `n` states examines its decimal digits.
- **Space Complexity:** `O(n)` for the DP array.

## Source

[Removing Digits](https://cses.fi/problemset/task/1637)
