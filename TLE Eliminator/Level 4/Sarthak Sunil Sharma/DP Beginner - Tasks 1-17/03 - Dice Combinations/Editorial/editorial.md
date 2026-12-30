# Editorial: Dice Combinations

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Recurrence Relations
- Modular Arithmetic
- Sliding Window

## Problem Statement

Given a target integer `n`, count the ordered sequences of dice results whose sum is exactly `n`. Every roll contributes a value from 1 through 6, and the sequence must contain at least one roll. Sequences with a different ordering are considered different. Return the count modulo `10^9 + 7`.

## Explanation & Approach

### Step 1: Define the State

Let `dp[s]` count ordered sequences of rolls with total `s`. Use `dp[0] = 1` for the empty sequence, a starting point used only to construct non-empty sequences. Define negative-index states as zero.

### Step 2: Consider the Final Roll

If the final roll equals `d`, the previous rolls sum to `s-d`. The final value can be any integer from 1 to 6, provided it does not exceed the target.

`dp[s] = dp[s-1] + dp[s-2] + ... + dp[s-6]`

These options are disjoint because each has a different final roll, and every sequence has one final roll. The recurrence therefore counts each sequence exactly once.

### Step 3: Maintain a Sliding Window

Only the six most recent states are necessary. Store them in a circular array of length six, and maintain their sum modulo `10^9 + 7`. For the next state, the current window sum is the answer. Replace the oldest entry with that answer, add the new entry to the window and remove the old entry.

At the beginning the only nonzero state is `dp[0] = 1`. A negative-index state is treated as zero by initializing the remaining entries to zero.

### Step 4: Normalize the Modular Sum

After adding the next state, reduce the sum modulo `10^9 + 7`; after subtracting the old state, add the modulus if the result is negative. Both the stored states and window remain in the canonical range.

Return the last state computed, `dp[n]`.

## Example

### Input:

```text
3
```

### Trace:

For a target of 3, the possible ordered sequences are `[1,1,1]`, `[1,2]`, `[2,1]` and `[3]`. The dynamic programming counts for sums 0, 1, 2 and 3 are 1, 1, 2 and 4, respectively.

### Output:

```text
4
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static final int MOD = 1000000007;

    static int count(int n) {
        int[] recent = new int[6];
        recent[0] = 1;
        int window = 1;
        int answer = 1;

        for (int s = 1; s <= n; s++) {
            answer = window;
            int slot = s % 6;
            int old = recent[slot];
            recent[slot] = answer;

            window += answer;
            if (window >= MOD) window -= MOD;
            window -= old;
            if (window < 0) window += MOD;
        }
        return answer;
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

- **Time Complexity:** `O(n)` because each sum takes constant time.
- **Space Complexity:** `O(1)` because the recurrence needs only six stored values.

## Source

[Dice Combinations](https://cses.fi/problemset/task/1633)
