# Editorial: A conjecture of Paul Erdős (HS08PAUL)

## Difficulty

Medium

## Prerequisites
- Prime Numbers
- Sieve of Eratosthenes
- Perfect Powers
- Binary Search

## Problem Statement

For each positive integer `n`, count how many different primes at most `n` can be expressed as `x^2 + y^4`, where `x` and `y` are integers. A prime must be counted just once, even if more than one pair of integers represents it.

## Explanation & Approach

### Step 1: Bound the Search

Set `M = 9999999`. Negative integers do not create new sums because both powers are even. If either variable is zero, the result is a square or fourth power, which cannot be prime. It is enough to try positive `x` and `y`.

The inequalities `y^4 <= M` and `x^2 <= M - y^4` bound the enumeration.

### Step 2: Precompute Primality

Use the Sieve of Eratosthenes up to `M`. After treating 2 separately, only odd candidates can be prime. Starting at the square of each odd prime, mark its odd multiples as composite. This provides constant-time primality checks during enumeration.

### Step 3: Enumerate and Deduplicate

For each positive `y` with `y^4 < M`, try positive `x` while `x^2 + y^4 <= M`. If the sum is prime, insert it into a TreeSet. Even sums greater than 2 can be ignored. A TreeSet both sorts the numbers and removes duplicate representations.

This is complete: every qualifying prime has a positive representation inside these loop bounds, and only prime sums are inserted.

### Step 4: Answer Queries

Copy the sorted set into an array. Binary search for the first element strictly greater than `n`; its index is exactly the number of qualifying primes at most `n`. The same precomputed array answers all queries.

## Example

### Input:

```text
4
1
2
10
9999999
```

### Trace:

There is no prime up to 1. The only qualifying prime up to 2 is `2 = 1^2 + 1^4`. For 10, both 2 and `5 = 2^2 + 1^4` qualify, but 7 does not. At the largest legal limit, there are 13,175 distinct qualifying primes.

### Output:

```text
0
1
2
13175
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final int LIMIT = 9999999;
    static final int[] SPECIAL = build();

    static int[] build() {
        boolean[] composite = new boolean[LIMIT + 1];
        for (int p = 3; p * p <= LIMIT; p += 2) {
            if (!composite[p]) {
                for (int j = p * p; j <= LIMIT; j += 2 * p) composite[j] = true;
            }
        }

        TreeSet<Integer> values = new TreeSet<>();
        for (int y = 1; y * y * y * y < LIMIT; y++) {
            int fourth = y * y * y * y;
            for (int x = 1; x * x + fourth <= LIMIT; x++) {
                int p = x * x + fourth;
                if (p == 2 || ((p & 1) == 1 && !composite[p])) values.add(p);
            }
        }
        int[] a = new int[values.size()];
        int i = 0;
        for (int p : values) a[i++] = p;
        return a;
    }

    static int countUpTo(int n) {
        int l = 0, r = SPECIAL.length;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (SPECIAL[m] <= n) l = m + 1;
            else r = m;
        }
        return l;
    }

    static String solve(FastScanner fs) throws IOException {
        int t = fs.nextInt();
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < t; i++) out.append(countUpTo(fs.nextInt())).append('\n');
        return out.toString();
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

Let `M = 9999999`, `K` be the number of different qualifying primes, and `T` the query count.

- **Time Complexity:** `O(M log log M + M^(3/4) log(K+1) + T log(K+1))`. The enumeration considers at most `M^(1/4)` fourth powers and `sqrt(M)` squares per fourth power; TreeSet insertion costs logarithmic time.
- **Space Complexity:** `O(M + K + T)` for the sieve, set, sorted array and buffered output.

## Source

[A conjecture of Paul Erdős (HS08PAUL)](https://www.spoj.com/problems/HS08PAUL/)
