# Editorial: Cheapest Matrix Chain

## Difficulty

Hard

## Prerequisites
- Interval Dynamic Programming
- Matrix Multiplication Associativity

## Problem Statement

Find the optimal parenthesisation of `N` matrices (`1 <= N <= 400`) with dimension array `d[0..N]` to minimize scalar multiplications.

## Explanation & Approach

### Step 1: Define Interval DP
Let `dp[i][j]` be the minimum cost to multiply subchain `M[i..j]` (`0 <= i <= j < N`), resulting in a matrix of dimensions `d[i] x d[j + 1]`.
- Base case: `dp[i][i] = 0` (single matrix requires `0` multiplications).

### Step 2: Split Point Transition
For subchain length `len = 2 .. N`, try every split `k` (`i <= k < j`) dividing `M[i..j]` into `(M[i..k]) x (M[k+1..j])`:
$$dp[i][j] = \min_{i \le k < j} \left( dp[i][k] + dp[k+1][j] + d[i] \cdot d[k+1] \cdot d[j+1] \right)$$

The answer is `dp[0][N - 1]`.

## Example

### Input:
```text
4
10 30 5 60 10
```

### Trace:
- `dp[0][1] = 10*30*5 = 1500`
- `dp[2][3] = 5*60*10 = 3000`
- Splitting `[0..3]` at `k = 1`: `1500 + 3000 + 10*5*10 = 5000`.

Output: `5000`

## Java Solution

```java
// Cheapest Matrix Chain - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        long[] d = new long[n + 1];
        for (int i = 0; i <= n; i++) d[i] = scanner.nextLong();

        long[][] dp = new long[n][n];
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                long best = Long.MAX_VALUE;
                for (int k = i; k < j; k++) {
                    long cost = dp[i][k] + dp[k + 1][j] + d[i] * d[k + 1] * d[j + 1];
                    if (cost < best) best = cost;
                }
                dp[i][j] = best;
            }
        }
        System.out.println(dp[0][n - 1]);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N^3)$, ~ $10^7$ simple operations for $N = 400$.

### Space Complexity:
$O(N^2)$ for the DP matrix.
