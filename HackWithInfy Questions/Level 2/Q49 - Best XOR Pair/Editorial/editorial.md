# Editorial: Best XOR Pair

## Difficulty

Hard

## Prerequisites
- Bitwise Trie
- Greedy Bit Matching

## Problem Statement

Given `N` integers (`2 <= N <= 2 * 10^5`, `0 <= Ai < 2^30`), find two distinct indices `i != j` maximizing `Ai ^ Aj`.

## Explanation & Approach

### Step 1: Build a 30-Bit Binary Trie Incrementally
Store numbers in a Binary Trie ordered from the most significant bit (`29`) down to the least significant bit (`0`).
Using two flat `int[]` arrays `c0` and `c1` avoids per-node object overhead.

### Step 2: Query Before Insert
Process elements one by one:
1. For `i > 0`, query `A[i]` against all previously inserted numbers `A[0..i-1]` (ensuring indices are distinct). At each bit `b`, prefer taking the **opposite** bit `1 - bit` so the XOR contributes `2^b`; only fall back to the matching bit if the opposite branch does not exist.
2. Insert `A[i]` into the Trie.

## Example

### Input:
```text
6
3 10 5 25 2 8
```

### Trace:
- When inserting `25 (11001)` and querying against `{3, 10, 5}`: opposite path matches `5 (00101)` yielding `11100 = 28`.

Output: `28`

## Java Solution

```java
// Best XOR Pair - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        int maxNodes = n * 31 + 5;
        int[] c0 = new int[maxNodes];
        int[] c1 = new int[maxNodes];
        int nodes = 1;
        int best = 0;

        for (int i = 0; i < n; i++) {
            int x = scanner.nextInt();
            if (i > 0) {
                int cur = 0, xorVal = 0;
                for (int b = 29; b >= 0; b--) {
                    int want = 1 - ((x >>> b) & 1);
                    if (want == 1) {
                        if (c1[cur] != 0) {
                            xorVal |= (1 << b);
                            cur = c1[cur];
                        } else {
                            cur = c0[cur];
                        }
                    } else {
                        if (c0[cur] != 0) {
                            xorVal |= (1 << b);
                            cur = c0[cur];
                        } else {
                            cur = c1[cur];
                        }
                    }
                }
                if (xorVal > best) best = xorVal;
            }

            int cur = 0;
            for (int b = 29; b >= 0; b--) {
                if (((x >>> b) & 1) == 0) {
                    if (c0[cur] == 0) c0[cur] = nodes++;
                    cur = c0[cur];
                } else {
                    if (c1[cur] == 0) c1[cur] = nodes++;
                    cur = c1[cur];
                }
            }
        }

        System.out.println(best);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(30N) = O(N)$.

### Space Complexity:
$O(30N)$ for the flat Trie arrays.
