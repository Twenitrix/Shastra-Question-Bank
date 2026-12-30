# Editorial: Grid Paths I

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Two-Dimensional Grids
- Rolling Arrays
- Modular Arithmetic

## Problem Statement

An `n × n` grid contains open cells and traps. Starting at its upper-left cell, count the distinct routes to its lower-right cell that use only rightward or downward moves and never enter a trap. A blocked starting or finishing cell makes the answer zero. Report the count modulo `10^9 + 7`.

## Explanation & Approach

### Step 1: Define a Grid DP State

Let `ways[r][c]` be the number of legal paths from the origin (0,0) to the cell at row `r`, column `c`. A trap contributes zero paths. An open origin has exactly one path of length zero.

### Step 2: Identify the Predecessor Cells

Since moves are limited to right or down, every path arriving at an open cell (other than the origin) must come from either the cell directly above or the cell directly to its left.

`ways[r][c] = ways[r-1][c] + ways[r][c-1]`, modulo `10^9+7`, treating cells outside the grid as having zero paths.

The two groups are disjoint because their final moves differ. Each predecessor path can be extended by the corresponding move, so the recurrence counts all legal paths without duplication.

### Step 3: Compress the Table to One Row

Process each row from left to right. A one-dimensional array `dp[c]` stores the count from the previous row until that column is updated. After the update, the same entry holds the current row's count. When `c>0`, `dp[c-1]` is already the count for the left neighbor in the current row.

Initialize `dp[0] = 1` before processing the grid. If the origin is blocked, it is reset to zero immediately. On a trap, set `dp[c] = 0` to prevent paths from passing through it. The first column needs only the contribution from above.

### Step 4: Normalize and Return

Both terms are reduced modulo `10^9+7`; their sum fits in an integer. Subtract the modulus if necessary. After processing the last row, `dp[n-1]` is the number of valid paths to the destination.

## Example

### Input:

```text
4
....
.*..
...*
*...
```

### Trace:

The number of paths reaching each cell is shown below, with blocked cells contributing zero paths:

```text
1 1 1 1
1 0 1 2
1 1 2 0
0 1 3 3
```

The final cell has three legal paths entering it, so the answer is 3.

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

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        int[] dp = new int[n];
        dp[0] = 1;

        for (int r = 0; r < n; r++) {
            String row = fs.next();
            for (int c = 0; c < n; c++) {
                if (row.charAt(c) == '*') {
                    dp[c] = 0;
                } else if (c > 0) {
                    int ways = dp[c] + dp[c - 1];
                    if (ways >= MOD) ways -= MOD;
                    dp[c] = ways;
                }
            }
        }
        return dp[n - 1] + "\n";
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

- **Time Complexity:** `O(n^2)` because each cell is processed once.
- **Space Complexity:** `O(n)` for the rolling DP array and current input row; the whole grid need not be stored.

## Source

[Grid Paths I](https://cses.fi/problemset/task/1638)
