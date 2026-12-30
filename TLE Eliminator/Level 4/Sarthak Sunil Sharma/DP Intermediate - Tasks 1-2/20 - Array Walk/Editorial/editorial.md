# Editorial: Array Walk

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- State Design
- Arrays
- Rolling States

## Problem Statement

For each query you are given an array of `n` positive integers. Start at its first element, initially scoring that element's value. Perform exactly `k` moves, each traveling one position to the right or left, without leaving the array. Whenever a position is reached, add its value to the score, even if it was visited before. At most `z` moves may go left, and two successive left moves are forbidden. Find the maximum possible score.

## Explanation & Approach

### Step 1: Eliminate the Position Dimension

Use zero-based array indices. After `s` total moves with `l` left moves, the number of right moves is `s-l`. Starting at index zero, the current position must be:

`pos = (s-l)-l = s-2*l`.

Thus the position is fully determined by the total move count and number of left moves. There is no need to store a separate position dimension.

### Step 2: Remember the Last Move

Let `right[l]` be the best score after the current number of moves, using exactly `l` left moves, where the last move was not left. Let `left[l]` be the score for the same setting where the last move was left.

Set all unreachable states to -1. Initially `right[0] = a[0]`, representing the start; all other states are unreachable. Positive array values make -1 a safe sentinel.

### Step 3: Transition to the Next Move

For each reachable state, compute `pos = s-2*l`.

A right move is legal if `pos+1 < n`. It may follow either type of previous move, preserves `l`, and adds `a[pos+1]`. Update the next row's right state.

A left move is legal only if the previous move was not left, `pos>0`, and `l<z`. It increases the left-move count and adds `a[pos-1]`. Update the next row's left state for `l+1`.

Take the maximum whenever two transitions reach the same state.

### Step 4: Roll the Move Layers

Use separate current and next arrays, resetting the next states before each step. Swap them after processing the step. This prevents an update from using more than one move in the same layer.

The DP considers all legal first-to-last move sequences. Future movement choices depend only on the current position, left count and last direction, so keeping only the best score for each state is sufficient.

### Step 5: Finish After Exactly k Moves

After `k` iterations, take the maximum across both last-move types and all allowed left counts. A solution always exists because `k <= n-1` permits an all-right walk.

## Example

### Input:

```text
4
5 4 0
1 5 4 3 2
5 4 1
1 5 4 3 2
5 4 4
10 20 30 40 50
10 7 3
4 6 8 2 9 9 7 4 10 9
```

### Trace:

* Query 1: Four right moves collect all values, totaling 15.
* Query 2: The moves R,R,L,R visit indices 1,2,3,2,3 and score 19.
* Query 3: Four right moves collect 150; leftward detours cannot improve on the increasing array.
* Query 4: The moves R,R,R,R,R,L,R collect the values 4,6,8,2,9,9,9,9 for a score of 56. The DP enumerates every legal state to confirm the optimum.

### Output:

```text
15
19
150
56
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static long maximumScore(int[] a, int k, int z) {
        long[] right = new long[z + 1], left = new long[z + 1];
        long[] nextRight = new long[z + 1], nextLeft = new long[z + 1];
        Arrays.fill(right, -1);
        Arrays.fill(left, -1);
        right[0] = a[0];

        for (int s = 0; s < k; s++) {
            Arrays.fill(nextRight, -1);
            Arrays.fill(nextLeft, -1);
            for (int l = 0; l <= z; l++) {
                int pos = s - 2 * l;
                long best = Math.max(right[l], left[l]);
                if (best < 0 || pos < 0 || pos >= a.length) continue;

                if (pos + 1 < a.length) {
                    nextRight[l] = Math.max(nextRight[l], best + a[pos + 1]);
                }
                if (right[l] >= 0 && l < z && pos > 0) {
                    nextLeft[l + 1] = Math.max(nextLeft[l + 1],
                            right[l] + a[pos - 1]);
                }
            }
            long[] temp = right;
            right = nextRight;
            nextRight = temp;
            temp = left;
            left = nextLeft;
            nextLeft = temp;
        }

        long answer = 0;
        for (int l = 0; l <= z; l++) {
            answer = Math.max(answer, Math.max(right[l], left[l]));
        }
        return answer;
    }

    static String solve(FastScanner fs) throws IOException {
        int t = fs.nextInt();
        StringBuilder out = new StringBuilder();
        for (int q = 0; q < t; q++) {
            int n = fs.nextInt(), k = fs.nextInt(), z = fs.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = fs.nextInt();
            out.append(maximumScore(a, k, z)).append('\n');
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

- **Time Complexity:** `O(n+k(z+1))` per query, including input.
- **Space Complexity:** `O(n+z)` for the input array and rolling DP states. Since `z <= 5`, the DP uses only constant auxiliary space.

## Source

[Array Walk](https://codeforces.com/problemset/problem/1389/B)
