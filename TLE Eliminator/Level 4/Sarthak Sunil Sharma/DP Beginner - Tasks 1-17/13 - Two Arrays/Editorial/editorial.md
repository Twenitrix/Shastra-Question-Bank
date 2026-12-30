# Editorial: Two Arrays

## Difficulty

Medium

## Prerequisites
- Combinatorics
- Binomial Coefficients
- Modular Arithmetic
- Binary Exponentiation

## Problem Statement

Given `n` and `m`, count pairs of length-`m` arrays `a` and `b` satisfying all of the following:
* Every element lies between 1 and `n`, inclusive.
* Array `a` is nondecreasing.
* Array `b` is nonincreasing.
* For each index `i`, `a_i <= b_i`.

Print the number of different pairs modulo `10^9 + 7`.

## Explanation & Approach

### Step 1: Combine the Arrays

Since `a` is nondecreasing and `b` is nonincreasing, their tightest comparison is at the last index: `a_m <= b_m`.

If this holds, for every index `i` we have `a_i <= a_m <= b_m <= b_i`, so every required comparison holds.

Construct a length-`2m` sequence by concatenating `a` with the reversal of `b`:

`a_1, ..., a_m, b_m, ..., b_1`.

This is nondecreasing. Conversely, splitting any nondecreasing sequence of length `2m` and reversing its second half gives exactly one valid pair. This establishes a bijection.

### Step 2: Count the Nondecreasing Sequences

Such a sequence is uniquely determined by the number of occurrences of each of the `n` allowed values. Call these counts `c_1, ..., c_n`. They are nonnegative and satisfy:

`c_1 + ... + c_n = 2m`.

The stars-and-bars method gives the count `C(n+2m-1, 2m)`.

### Step 3: Evaluate the Binomial Coefficient Modulo a Prime

Write `k = 2m` and `N = n+k-1`. The numerator of the coefficient is the product `N * (N-1) * ... * (N-k+1)`; the denominator is `k!`.

Reduce both products modulo `MOD = 1000000007`. Since `k <= 20`, the denominator is not divisible by the modulus and has a multiplicative inverse.

By Fermat's little theorem, the inverse of a nonzero residue `d` is `d^(MOD-2) mod MOD`. Compute this efficiently with binary exponentiation and multiply by the numerator modulo the same prime.

### Step 4: Return the Modular Count

The multiplicative formula avoids building either array explicitly. Java `long` can safely store the product of two residues before reduction.

## Example

### Input:

```text
2 2
```

### Trace:

The five possible nondecreasing sequences of length four over {1,2} are `1111`, `1112`, `1122`, `1222` and `2222`. Splitting each after two elements and reversing its second half gives a distinct valid pair of arrays. Therefore the count is 5.

### Output:

```text
5
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final long MOD = 1000000007L;

    static long modPow(long base, long exp) {
        long result = 1;
        while (exp > 0) {
            if ((exp & 1L) != 0) result = result * base % MOD;
            base = base * base % MOD;
            exp >>= 1;
        }
        return result;
    }

    static long count(int n, int m) {
        int k = 2 * m;
        int top = n + k - 1;
        long numerator = 1, denominator = 1;
        for (int i = 1; i <= k; i++) {
            numerator = numerator * (top - i + 1) % MOD;
            denominator = denominator * i % MOD;
        }
        return numerator * modPow(denominator, MOD - 2) % MOD;
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), m = fs.nextInt();
        return count(n, m) + "\n";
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

- **Time Complexity:** `O(m + log(MOD))` for the products and one modular inverse.
- **Space Complexity:** `O(1)` auxiliary space.

## Source

[Two Arrays](https://codeforces.com/problemset/problem/1288/C)
