# Editorial: Tetrahedron

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Symmetry in Graphs
- Matrix Multiplication
- Binary Exponentiation
- Modular Arithmetic

## Problem Statement

Consider the four vertices A, B, C and D of a tetrahedron, with an edge between each pair of different vertices. An ant starts at D and must traverse one edge on each step, so it cannot stay at its current vertex. Count the distinct walks of exactly `n` steps that end back at D. Return the answer modulo `1000000007`.

## Explanation & Approach

### Step 1: Group Symmetric Vertices

Let `d_t` count length-`t` walks starting at D and ending at D. Let `o_t` count walks ending at any one of A, B or C, combined.

Before moving, the ant is at D. Therefore `d_0 = 1` and `o_0 = 0`.

### Step 2: Derive the Transitions

From a walk ending at one of A, B or C, there is exactly one edge back to D. Hence:

`d_(t+1) = o_t`.

A walk ending at D has three choices leading to the other vertices. A walk ending at A, B or C has two choices leading to a different vertex in that same group. Hence:

`o_(t+1) = 3*d_t + 2*o_t`.

All counts are reduced modulo `10^9+7`. Each possible next edge is counted exactly once.

### Step 3: Express the Recurrence as a Matrix

The update can be expressed as a constant 2-by-2 transition matrix multiplying the state vector:

```text
[d_(t+1)]   [0 1] [d_t]
[o_(t+1)] = [3 2] [o_t]
```

After `n` steps, the state is the matrix raised to the `n`th power applied to the initial vector [1,0]. Consequently, the first entry in the first column of the powered matrix is exactly the count of returning walks.

### Step 4: Apply Binary Exponentiation

Start the result matrix as the identity. Repeatedly square the transition matrix and multiply it into the result whenever the current bit of `n` is set. Shift the exponent right after each iteration.

Matrix multiplication is associative, so this computes the power in logarithmic time. Each product and sum is evaluated modulo `10^9+7`; Java `long` safely stores the intermediate products.

### Step 5: Return the Desired Entry

Return entry (0,0) of the powered matrix. For two steps, the first two transitions are `(1,0) -> (0,3) -> (3,6)`, so exactly three walks end at D.

## Example

### Input:

```text
2
```

### Trace:

On the first move, the ant can go to A, B or C. Its second move must return to D. These are the three possible two-step walks, so the answer is 3.

### Output:

```text
3
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final long MOD = 1000000007L;

    static long[][] multiply(long[][] a, long[][] b) {
        long[][] c = new long[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {
                    c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % MOD;
                }
            }
        }
        return c;
    }

    static long count(int n) {
        long[][] result = {{1, 0}, {0, 1}};
        long[][] power = {{0, 1}, {3, 2}};
        while (n > 0) {
            if ((n & 1) != 0) result = multiply(result, power);
            power = multiply(power, power);
            n >>= 1;
        }
        return result[0][0];
    }

    static String solve(FastScanner fs) throws IOException {
        return count(fs.nextInt()) + "\n";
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

- **Time Complexity:** `O(log n)` matrix multiplications; each involves constant-size 2-by-2 matrices.
- **Space Complexity:** `O(1)` because all matrices have fixed dimensions.

## Source

[Tetrahedron](https://codeforces.com/problemset/problem/166/E)
