# Editorial: Safe Binary Codes

## Difficulty

Hard

## Prerequisites
- Linear Recurrences & State-Machine DP
- Matrix Exponentiation

## Problem Statement

Count binary strings of length `N` ($N \le 10^{18}$) having fewer than `K` ($K \le 50$) consecutive `'1'`s anywhere, modulo $10^9 + 7$.

## Explanation & Approach

### Step 1: Handle `K = 1`
If no `1`s are allowed (`K = 1`), the only valid string is `"00...0"`, so the answer is `1`.

### Step 2: Finite State Automaton & Matrix Exponentiation
Track the current streak `s` of consecutive trailing `'1'`s (`0 <= s < K`):
- Appending `'0'` moves **any** state `s` to state `0` (`M[0][s] = 1`).
- Appending `'1'` moves state `s < K - 1` to state `s + 1` (`M[s + 1][s] = 1`).

Starting from the empty string at state `0` (vector `[1, 0, ..., 0]^T`), applying the transition matrix `N` times produces `M^N * v`, which equals column `0` of `M^N`. Summing `res[0..K-1][0]` gives the total number of valid codes.

## Example

### Input:
```text
3 2
```

### Trace:
- States `s in {0, 1}`.
- Length 0: `[1, 0]` (total 1)
- Length 1: `[1, 1]` (total 2)
- Length 2: `[2, 1]` (total 3)
- Length 3: `[3, 2]` (total 5: 3 ending in `'0'`, 2 ending in `'1'`)

Output: `5`

## Java Solution

```java
// Safe Binary Codes - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextLong()) return;
        long n = scanner.nextLong();
        int k = scanner.nextInt();

        if (k == 1) {
            System.out.println(1);
            return;
        }

        long[][] mat = new long[k][k];
        for (int s = 0; s < k; s++) {
            mat[0][s] = 1; // append '0' resets trailing ones to 0
            if (s + 1 < k) {
                mat[s + 1][s] = 1; // append '1' increments trailing ones
            }
        }

        long[][] res = matPow(mat, n, k);
        long ans = 0;
        for (int s = 0; s < k; s++) {
            ans = (ans + res[s][0]) % MOD;
        }
        System.out.println(ans);
    }

    static long[][] matPow(long[][] base, long exp, int k) {
        long[][] res = new long[k][k];
        for (int i = 0; i < k; i++) res[i][i] = 1;
        while (exp > 0) {
            if ((exp & 1L) != 0) res = mul(res, base, k);
            base = mul(base, base, k);
            exp >>= 1;
        }
        return res;
    }

    static long[][] mul(long[][] a, long[][] b, int k) {
        long[][] c = new long[k][k];
        for (int i = 0; i < k; i++) {
            for (int mid = 0; mid < k; mid++) {
                long aik = a[i][mid];
                if (aik == 0) continue;
                for (int j = 0; j < k; j++) {
                    c[i][j] = (c[i][j] + aik * b[mid][j]) % MOD;
                }
            }
        }
        return c;
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(K^3 \log N)$, easily fast enough for $K \le 50$ and $N \le 10^{18}$.

### Space Complexity:
$O(K^2)$ for the transition matrices.
