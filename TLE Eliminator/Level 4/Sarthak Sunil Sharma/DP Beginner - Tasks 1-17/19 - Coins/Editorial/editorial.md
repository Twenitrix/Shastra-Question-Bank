# Editorial: Coins

## Difficulty

Medium

## Prerequisites
- Basic Probability
- Dynamic Programming
- Independent Events
- Floating-point Precision

## Problem Statement

An odd number `N` of independent coins are tossed once each. Coin `i` lands heads with probability `p_i` and tails with probability `1-p_i`. Find the probability that the resulting number of heads is strictly greater than the number of tails.

## Explanation & Approach

### Step 1: Define the Probability State

Let `dp[h]` be the probability of obtaining exactly `h` heads among the coins processed so far. Before any tosses, the only possible outcome is zero heads, so initialize `dp[0] = 1`.

### Step 2: Include the Next Coin

Suppose the next coin lands heads with probability `p`. An outcome with exactly `h` heads after this coin can occur in two mutually exclusive ways:
- Earlier coins produced `h` heads and the new coin lands tails.
- Earlier coins produced `h-1` heads and the new coin lands heads.

Independence allows multiplication of the earlier outcome probabilities by the probability of the new toss:

`next[h] = dp[h]*(1-p) + dp[h-1]*p`.

Use zero for out-of-range states.

### Step 3: Update the Probability Array Descending

Only one array is needed if the head counts are visited from the number of processed coins down to 1. The old value of `dp[h-1]` is then still available. Finally multiply `dp[0]` by `1-p`, since the only way to preserve zero heads is to toss another tail.

This order ensures that the same coin cannot contribute twice.

### Step 4: Sum Strict Majority Outcomes

Because `N` is odd, the smallest winning head count is `N/2 + 1` using integer division. Sum `dp[h]` for all `h` from that threshold through `N`.

### Step 5: Preserve Numerical Precision

Use Java `double` for all probabilities and calculations. All additions are of nonnegative terms, and the specified constraints are small enough for double precision to meet the permitted absolute error.

Clamp the final result to [0,1] to remove tiny floating-point deviations, then print a decimal rounded to 12 decimal places (unnecessary trailing zeros are removed). This rounding is well below the allowed error.

## Example

### Input:

```text
3
0.30 0.60 0.80
```

### Trace:

A majority of three coins means either exactly two heads or all three heads. The four mutually exclusive winning outcomes are HHT, HTH, THH and HHH. Their probabilities are respectively 0.036, 0.096, 0.336 and 0.144. Adding them gives 0.612.

### Output:

```text
0.612
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static double majority(double[] p) {
        int n = p.length;
        double[] dp = new double[n + 1];
        dp[0] = 1.0;

        for (int i = 0; i < n; i++) {
            double heads = p[i], tails = 1.0 - heads;
            for (int h = i + 1; h >= 1; h--) {
                dp[h] = dp[h] * tails + dp[h - 1] * heads;
            }
            dp[0] *= tails;
        }

        double answer = 0.0;
        for (int h = n / 2 + 1; h <= n; h++) answer += dp[h];
        return Math.max(0.0, Math.min(1.0, answer));
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt();
        double[] p = new double[n];
        for (int i = 0; i < n; i++) p[i] = Double.parseDouble(fs.next());

        double answer = majority(p);
        return java.math.BigDecimal.valueOf(answer)
                .setScale(12, java.math.RoundingMode.HALF_UP)
                .stripTrailingZeros().toPlainString() + "\n";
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

- **Time Complexity:** `O(N^2)` because after tossing coin `i` there are at most `i+1` possible head counts.
- **Space Complexity:** `O(N)` for the probability distribution and input.

## Source

[Coins](https://atcoder.jp/contests/dp/tasks/dp_i)
