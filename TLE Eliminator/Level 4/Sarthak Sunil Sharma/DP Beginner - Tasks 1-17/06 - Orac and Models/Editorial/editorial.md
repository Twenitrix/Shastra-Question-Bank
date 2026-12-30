# Editorial: Orac and Models

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Divisibility and Multiples
- Longest Valid Subsequence

## Problem Statement

There are `n` models, numbered from 1 through `n`, and model `i` has size `s_i`. Select a non-empty subsequence of models, keeping their original index order. For every consecutive pair of selected indices `i < j`, both of the following conditions must hold:
* `j` is a multiple of `i`.
* `s_i < s_j`.

For each query, determine the largest possible number of models in a valid selection. A single model is always a valid selection.

## Explanation & Approach

### Step 1: Define the DP State

Use one-based indexing. Let `dp[i]` be the maximum length of a valid chain that ends at index `i`. Set every entry to 1 because each individual model forms a valid chain.

### Step 2: Identify Legal Transitions

A chain ending at `i` can be extended to `j` exactly when `j > i`, `j % i == 0`, and `s[i] < s[j]`. In that case:

`dp[j] = max(dp[j], dp[i] + 1)`.

Checking adjacent selected models suffices. A longer valid chain remains valid when any legal next model is appended.

### Step 3: Iterate Multiples Efficiently

Instead of checking every pair of indices, process `i` from 1 to `n` and visit only its proper multiples `2*i, 3*i, ...` within the array. This eliminates all index pairs that fail the divisibility condition. Compare the sizes strictly; equal sizes must not extend chains.

Every transition moves to a greater index, so by the time index `i` is processed, every possible incoming transition has been considered. By induction, `dp[i]` is optimal. Conversely, every update constructs a valid chain.

### Step 4: Take the Maximum

The chain may end at any index. Track the maximum of the DP states and output it for each independent query. A new DP array is allocated for each query so no state is carried over.

## Example

### Input:

```text
4
4
5 3 4 6
7
1 4 2 3 6 4 9
5
5 4 3 2 1
1
9
```

### Trace:

* Query 1: Select indices 2 and 4; 4 is divisible by 2 and the sizes increase from 3 to 6. No chain of three indices satisfies both conditions.
* Query 2: Indices 1, 3 and 6 have sizes 1, 2 and 4; both divisibility checks pass. No longer chain is possible.
* Query 3: Every later size is smaller, so the answer is 1.
* Query 4: The single available model is valid.

### Output:

```text
2
3
1
1
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static int maximum(int[] sizes) {
        int n = sizes.length - 1;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 1);
        int answer = 1;

        for (int i = 1; i <= n; i++) {
            answer = Math.max(answer, dp[i]);
            for (int j = 2 * i; j <= n; j += i) {
                if (sizes[i] < sizes[j]) {
                    dp[j] = Math.max(dp[j], dp[i] + 1);
                }
            }
        }
        return answer;
    }

    static String solve(FastScanner fs) throws IOException {
        int t = fs.nextInt();
        StringBuilder out = new StringBuilder();
        for (int q = 0; q < t; q++) {
            int n = fs.nextInt();
            int[] sizes = new int[n + 1];
            for (int i = 1; i <= n; i++) sizes[i] = fs.nextInt();
            out.append(maximum(sizes)).append('\n');
        }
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

For a query with `n` models, index `i` visits at most `floor(n/i)-1` later positions.

- **Time Complexity:** `O(n log n)`, by the harmonic-series bound on the total number of multiples.
- **Space Complexity:** `O(n)` for the sizes and DP array, plus buffered output for the queries. If `S` is the total number of models across all queries, total time is bounded by `O(S log S)`.

## Source

[Orac and Models](https://codeforces.com/problemset/problem/1350/B)
