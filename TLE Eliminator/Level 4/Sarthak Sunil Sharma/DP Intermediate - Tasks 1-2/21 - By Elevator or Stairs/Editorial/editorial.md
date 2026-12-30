# Editorial: By Elevator or Stairs?

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- Shortest Paths
- State Transitions
- Prefix Costs

## Problem Statement

A building has `n` floors, numbered 1 through `n`. Between floors `i` and `i+1`, using the stairs takes `a_i` time units, and traveling by elevator takes `b_i`. These edge costs are the same in both directions. Each new elevator ride incurs an additional fixed overhead `c` regardless of how many floors are traveled during that ride.

Starting at floor 1, find the minimum total time to reach each floor independently. You may combine any number of stair segments and elevator rides.

## Explanation & Approach

### Step 1: Model the Two Travel States

At each floor, distinguish whether the traveler is currently outside the elevator or inside an already active elevator ride. Boarding costs `c`, leaving is free, and moving within the same ride does not pay the overhead again.

Only an upward route is needed. To see why, split movements into adjacent-floor transitions while retaining whether a ride is active. Any path from floor 1 to a target that moves downward revisits a floor. Remove the detour between two visits to that floor. If the travel mode changes from outside to inside, the detour must have paid at least the boarding fee, so directly boarding there is no more expensive. Leaving the elevator or keeping the same mode costs nothing. All movement costs are positive, so removing such detours never increases the time.

### Step 2: Initialize the DP

Let `outside` be the minimum time to reach the current floor with the last segment taken by stairs (or the initial position), and `inside` the minimum time to reach it while inside an active elevator ride.

At floor 1, `outside = 0` and `inside = c`, because boarding immediately is allowed but requires paying the overhead. The first floor's answer is zero.

### Step 3: Move to the Next Floor

For the segment with stair time `a` and elevator time `b`, compute:

`nextOutside = min(outside, inside) + a`

`nextInside = min(inside, outside+c) + b`

The outside transition takes the stairs, after leaving an elevator if necessary. The inside transition either continues an existing ride or boards a new one before traveling upward.

These states describe the cheapest travel ending with the last segment taken by each mode. Exiting at the destination is free, so the minimum of the two values is the answer for that floor. The recurrence covers every legal monotone travel pattern.

### Step 4: Use Rolling States

The transition depends only on the previous floor. Store both old values before replacing them with the next values, then append the minimum to the answer list.

The time to reach every floor is computed in one scan, and using Java `long` for travel totals is safe under the constraints.

## Example

### Input:

```text
10 2
7 6 18 6 16 18 1 17 17
6 9 3 10 9 1 10 1 5
```

### Trace:

The minimum time for floor 1 is 0. Floor 2 costs 7 by stairs or 8 by elevator, so its answer is 7. At floor 3 the stair-only time is 13. Boarding at floor 3 and riding to floor 4 costs 2+3 more time units, giving 18, better than another stair segment. Continuing the two-state transitions for all floors yields the listed times.

### Output:

```text
0 7 13 18 24 35 36 37 40 45
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static String minimumTimes(int[] stairs, int[] elevator, int c) {
        long outside = 0, inside = c;
        StringBuilder out = new StringBuilder("0");

        for (int i = 0; i < stairs.length; i++) {
            long nextOutside = Math.min(outside, inside) + stairs[i];
            long nextInside = Math.min(inside, outside + c) + elevator[i];
            outside = nextOutside;
            inside = nextInside;
            out.append(' ').append(Math.min(outside, inside));
        }
        return out.append('\n').toString();
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), c = fs.nextInt();
        int[] stairs = new int[n - 1], elevator = new int[n - 1];
        for (int i = 0; i < n - 1; i++) stairs[i] = fs.nextInt();
        for (int i = 0; i < n - 1; i++) elevator[i] = fs.nextInt();
        return minimumTimes(stairs, elevator, c);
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

- **Time Complexity:** `O(n)` for all floors.
- **Space Complexity:** `O(n)` for the stair data and buffered output, with `O(1)` auxiliary DP space.

## Source

[By Elevator or Stairs?](https://codeforces.com/problemset/problem/1249/E)
