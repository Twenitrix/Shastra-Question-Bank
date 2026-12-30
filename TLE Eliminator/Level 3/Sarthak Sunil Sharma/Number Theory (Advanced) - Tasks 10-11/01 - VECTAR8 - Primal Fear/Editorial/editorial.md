# Editorial: Primal Fear (VECTAR8)

## Difficulty

Medium

## Prerequisites
- Prime Numbers
- Trial Division
- Precomputation
- Binary Search

## Problem Statement

For each query `N`, count the primes not exceeding `N` which contain no zero digit and remain prime when leading digits are successively removed.

## Explanation & Approach

### Step 1: Start with Valid Single-Digit Primes

The only one-digit primes are 2, 3, 5 and 7. All of them satisfy the required condition. These four values are the starting points of our precomputation.

### Step 2: Construct Longer Valid Primes

Suppose `suffix` is already a valid prime and has `k` decimal digits.

Prepend a digit `d` from 1 through 9 to construct:

`candidate = d * 10^k + suffix`

There can be no zero digit in this candidate because the suffix is zero-free and the new leading digit is nonzero. Every proper non-empty suffix is prime because the original suffix was valid.

Therefore the only additional condition is that the candidate itself must be prime. If it is prime and at most 999999, add it to the list of valid numbers.

For example, prepending 1 to 3 gives 13, which is prime. Prepending 2 to 3 gives 23, which is also prime. But prepending 3 to 3 gives 33, which is composite and must be rejected.

### Step 3: Test Primality Efficiently

If a positive integer is composite, it has a divisor not exceeding its square root. Reject numbers less than 2, handle even numbers separately, and test odd divisors only while `d * d <= candidate`.

Because candidates never exceed 999999, the largest divisor that needs to be considered is below 1000. The generation checks only extensions of already valid suffixes, rather than all one million possible integers.

### Step 4: Precompute Once and Sort

Process every accepted number as a possible suffix. The list grows as new valid primes are found. Stop extending a number when the generated candidate exceeds the maximum allowed value.

Every valid number is generated: for a valid number with two or more digits, removing its first digit gives a shorter valid prime. Starting from the one-digit primes, we can therefore construct it by induction. Its immediate shorter suffix and leading digit are unique, so no candidate is generated twice. Conversely, every number accepted by the construction satisfies all three conditions.

Sort the resulting list in increasing order.

### Step 5: Answer Each Query with Binary Search

Find the first index containing a prime strictly greater than `N` (the upper bound of `N`). Every element before that index is at most `N`, so the index itself is the required count.

This includes a valid prime exactly equal to `N` and also correctly returns zero for `N = 1`.

## Example

### Input:

```text
3
2
3
4
```

### Trace:

The precomputed list begins with `[2, 3, 5, 7, 13, 17, 23, 37, ...]`.

- For `N = 2`, the upper bound is index 1: only 2 qualifies.
- For `N = 3`, the upper bound is index 2: 2 and 3 qualify.
- For `N = 4`, the upper bound remains index 2 because 4 is composite.

### Output:

```text
1
2
2
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final int LIMIT = 999999;
    static final int[] SPECIAL_PRIMES = buildSpecialPrimes();

    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        for (int d = 3; d * d <= n; d += 2) {
            if (n % d == 0) return false;
        }
        return true;
    }

    static int[] buildSpecialPrimes() {
        List<Integer> values = new ArrayList<>();
        Collections.addAll(values, 2, 3, 5, 7);

        // Extend an already valid suffix by prepending a nonzero digit.
        for (int i = 0; i < values.size(); i++) {
            int suffix = values.get(i);
            int power = 10;
            while (power <= suffix) power *= 10;

            for (int digit = 1; digit <= 9; digit++) {
                int candidate = digit * power + suffix;
                if (candidate > LIMIT) break;

                if (isPrime(candidate)) {
                    values.add(candidate);
                }
            }
        }

        Collections.sort(values);
        int[] result = new int[values.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = values.get(i);
        }
        return result;
    }

    static int countUpTo(int n) {
        // Upper bound: first index with a value strictly greater than n.
        int left = 0, right = SPECIAL_PRIMES.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (SPECIAL_PRIMES[mid] <= n) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        int t = fs.nextInt();
        StringBuilder answer = new StringBuilder();

        for (int i = 0; i < t; i++) {
            answer.append(countUpTo(fs.nextInt())).append('\n');
        }

        System.out.print(answer);
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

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

            int x = 0;
            while (c >= '0' && c <= '9') {
                x = x * 10 + c - '0';
                c = read();
            }
            return x;
        }
    }
}
```

## Complexity Analysis

Let `M = 999999`, let `K` denote the number of valid primes at most `M`, and let `T` be the number of queries.

- **Time Complexity:** At most nine candidates are tried for each accepted number; trial division takes at most `O(sqrt(M))` per candidate. Sorting costs `O(K log K)`. Each query uses binary search in `O(log K)` time. The overall bound is `O(K * sqrt(M) + K log K + T log K)`.
- **Space Complexity:** `O(K)` for the precomputed list and array, plus `O(T)` for buffered answers (at the fixed problem limit, each answer has at most three digits).

The list contains only 671 valid primes for the specified limit, so the precomputation and query processing are both small in practice.

## Source

[SPOJ - VECTAR8 (Primal Fear)](https://www.spoj.com/problems/VECTAR8/)
