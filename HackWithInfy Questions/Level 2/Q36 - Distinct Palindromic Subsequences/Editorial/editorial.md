# Editorial: Distinct Palindromic Subsequences

## Difficulty

Hard

## Prerequisites
- Interval Dynamic Programming
- Inclusion-Exclusion Principle

## Problem Statement

Given a string `S` (`|S| <= 1000`), count the number of distinct non-empty palindromic subsequences modulo $10^9 + 7$.

## Explanation & Approach

### Step 1: Define Interval DP
Let `dp[i][j]` be the number of distinct non-empty palindromic subsequences in `S[i..j]`. Base case: `dp[i][i] = 1`.

### Step 2: Case Analysis on Endpoints
- **If `S[i] != S[j]`**: By inclusion-exclusion:
  $$dp[i][j] = dp[i+1][j] + dp[i][j-1] - dp[i+1][j-1]$$
- **If `S[i] == S[j] = c`**: Every palindrome `P` inside `S[i+1..j-1]` gives both `P` and `c + P + c`. Using precomputed `l = nextSame[i]` and `r = prevSame[j]` (closest matching `c` strictly inside `(i, j)`):
  1. **No `c` inside (`l > r`)**: add `"c"` and `"cc"` -> `2 * dp[i+1][j-1] + 2`.
  2. **One `c` inside (`l == r`)**: `"c"` is already in `dp[i+1][j-1]`, only `"cc"` is new -> `2 * dp[i+1][j-1] + 1`.
  3. **Two or more `c`s inside (`l < r`)**: both `"c"`, `"cc"`, and every `c + Q + c` from `S[l+1..r-1]` were already counted inside `S[i+1..j-1]` -> `2 * dp[i+1][j-1] - dp[l+1][r-1]`.

## Example

### Input:
```text
bccb
```

### Trace:
- `"b"` -> 1, `"c"` -> 1, `"bc"` -> 2, `"cc"` -> 2 (`"c"`, `"cc"`).
- `"bccb"`: ends match `'b'`, inner `b`s none (`l > r`), `2 * dp["cc"] + 2 = 2*2 + 2 = 6`.

Output: `6`

## Java Solution

```java
// Distinct Palindromic Subsequences - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNext()) return;
        String s = scanner.next();
        int n = s.length();

        int[] nextSame = new int[n];
        int[] prevSame = new int[n];
        int[] last = new int[256];
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            prevSame[i] = last[c];
            last[c] = i;
        }
        Arrays.fill(last, n);
        for (int i = n - 1; i >= 0; i--) {
            char c = s.charAt(i);
            nextSame[i] = last[c];
            last[c] = i;
        }

        long[][] dp = new long[n][n];
        for (int i = 0; i < n; i++) dp[i][i] = 1;

        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                if (s.charAt(i) != s.charAt(j)) {
                    dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1]) % MOD;
                } else {
                    int l = nextSame[i];
                    int r = prevSame[j];
                    if (l > r) {
                        dp[i][j] = (2 * dp[i + 1][j - 1] + 2) % MOD;
                    } else if (l == r) {
                        dp[i][j] = (2 * dp[i + 1][j - 1] + 1) % MOD;
                    } else {
                        dp[i][j] = (2 * dp[i + 1][j - 1] - dp[l + 1][r - 1]) % MOD;
                    }
                }
                if (dp[i][j] < 0) dp[i][j] += MOD;
            }
        }

        System.out.println(dp[0][n - 1]);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(|S|^2)$, with $O(1)$ transitions enabled by `nextSame` and `prevSame`.

### Space Complexity:
$O(|S|^2)$ for the DP table.
