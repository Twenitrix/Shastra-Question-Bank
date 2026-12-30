# Editorial: Projects

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Sorting
- Binary Search
- 64-bit Integer Arithmetic

## Problem Statement

There are `n` projects. For project `i`, you know its first day `a_i`, last day `b_i`, and reward `p_i`. Completing a project requires attending it on every day from `a_i` through `b_i`, inclusive. Select a set of projects such that no day is shared by two selected projects, and maximize the sum of their rewards.

## Explanation & Approach

### Step 1: Sort by Finishing Day

Sort all projects by end day in nondecreasing order. Then every project that can finish strictly before the start of the current project belongs to a prefix of this sorted list.

### Step 2: Define the DP State

Let `dp[i]` represent the largest reward using only the first `i` projects in the end-sorted list. Set `dp[0] = 0` for the empty selection.

For current project `i` (one-based in the recurrence), we can skip it and keep `dp[i-1]`.

### Step 3: Find the Compatible Prefix

If we attend project `i`, every other chosen project must finish before its starting day `a_i`.

Because days are inclusive, an end day equal to `a_i` is a conflict. Use binary search to find the number `j` of previous projects whose end days are strictly smaller than `a_i`. The best selection compatible with project `i` has reward `dp[j]`.

### Step 4: Take the Better Option

The recurrence is:

`dp[i] = max(dp[i-1], dp[j] + p_i)`.

Any optimal selection from the first `i` projects either contains project `i` or does not. In the first case, its remaining projects are exactly drawn from the compatible prefix; in the second case, the optimum is bounded by `dp[i-1]). Both options are attainable, proving the transition.

### Step 5: Use 64-bit Rewards

Up to 200000 projects can each pay one billion. The maximum total can therefore be as large as 2*10^14, so Java `long` is required for the DP values.

The answer is the final state `dp[n]`.

## Example

### Input:

```text
4
2 4 4
3 6 6
6 8 2
5 7 3
```

### Trace:

Project 1 occupies days 2–4 and earns 4. Project 4 occupies days 5–7 and earns 3. They do not overlap, and give 7 in total. Project 2 cannot be combined with project 3 because both include day 6. Checking the other feasible choices gives no reward larger than 7.

### Output:

```text
7
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static long maximumReward(int[][] projects) {
        Arrays.sort(projects, (a, b) -> Integer.compare(a[1], b[1]));
        int n = projects.length;
        long[] dp = new long[n + 1];

        for (int i = 0; i < n; i++) {
            int start = projects[i][0], reward = projects[i][2];

            // First position in the previous projects with end >= start.
            int left = 0, right = i;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (projects[mid][1] < start) left = mid + 1;
                else right = mid;
            }

            dp[i + 1] = Math.max(dp[i], dp[left] + reward);
        }
        return dp[n];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        int[][] projects = new int[n][3];
        for (int i = 0; i < n; i++) {
            projects[i][0] = fs.nextInt();
            projects[i][1] = fs.nextInt();
            projects[i][2] = fs.nextInt();
        }
        return maximumReward(projects) + "\n";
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

- **Time Complexity:** `O(n log n)` for sorting and one binary search per project.
- **Space Complexity:** `O(n)` for the projects and DP array.

## Source

[Projects](https://cses.fi/problemset/task/1140)
