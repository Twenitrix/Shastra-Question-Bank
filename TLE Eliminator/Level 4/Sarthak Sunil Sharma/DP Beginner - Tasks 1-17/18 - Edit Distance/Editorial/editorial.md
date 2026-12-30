# Editorial: Edit Distance

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- String Prefixes
- Rolling Arrays

## Problem Statement

Given two nonempty strings consisting of uppercase English letters, find the smallest number of single-character edits needed to change the first string into the second. In one edit, a character may be inserted, deleted or replaced by another character. Each operation has unit cost.

## Explanation & Approach

### Step 1: Define the Prefix State

Let `dp[i][j]` denote the minimum number of edits needed to transform the first `i` characters of string `a` into the first `j` characters of string `b`.

Transforming an empty string into a prefix of length `j` requires `j` insertions; transforming a prefix of length `i` into an empty string requires `i` deletions.

### Step 2: Consider the Final Alignment

For nonempty prefixes, there are three possibilities:
- Delete the last character of the first prefix: `dp[i-1][j] + 1`.
- Insert the last character of the second prefix: `dp[i][j-1] + 1`.
- Match or replace the final characters: `dp[i-1][j-1] + cost`, where cost is zero if the characters are equal and one otherwise.

Take the minimum of these three values. The operations correspond to the possible last steps of an optimal alignment of the two prefixes, and every transition produces a valid transformation.

### Step 3: Compress to One Row

Only the previous row and the current row's left neighbor are needed. Before updating `dp[j]`, it represents the previous row at column `j`. Save that value, keep a variable for the old diagonal `dp[i-1][j-1]`, and use the newly updated `dp[j-1]` for the current left neighbor.

Initialize the first row with values 0 through `m`. Set the first column to `i` at the beginning of each row. Swap the strings if necessary so that the shorter one determines the array size; edit distance is symmetric.

### Step 4: Return the Final State

After processing all characters of the longer string, the last array entry contains the minimum number of edits for both complete strings.

## Example

### Input:

```text
LOVE
MOVIE
```

### Trace:

Replace the initial L in LOVE with M to get MOVE. Then insert I before E to form MOVIE. Two operations suffice. A single operation cannot both increase the length and change the first character, so the minimum is 2.

### Output:

```text
2
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static int distance(String a, String b) {
        if (a.length() < b.length()) {
            String temp = a;
            a = b;
            b = temp;
        }
        int n = a.length(), m = b.length();
        int[] dp = new int[m + 1];
        for (int j = 0; j <= m; j++) dp[j] = j;

        for (int i = 1; i <= n; i++) {
            int diagonal = dp[0];
            dp[0] = i;
            char ca = a.charAt(i - 1);
            for (int j = 1; j <= m; j++) {
                int above = dp[j];
                int cost = ca == b.charAt(j - 1) ? 0 : 1;
                dp[j] = Math.min(diagonal + cost,
                        Math.min(above + 1, dp[j - 1] + 1));
                diagonal = above;
            }
        }
        return dp[m];
    }

    static String solve(FastScanner fs) throws IOException {
        return distance(fs.next(), fs.next()) + "\n";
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

- **Time Complexity:** `O(nm)` for the full grid of prefix pairs.
- **Space Complexity:** `O(min(n,m))` DP space, in addition to the input strings.

## Source

[Edit Distance](https://cses.fi/problemset/task/1639)
