# Editorial: Same Search Tree, Different Order

## Difficulty

Hard

## Prerequisites
- Binary Search Trees
- Combinatorics (Pascal's Triangle / Binomial Coefficients)

## Problem Statement

Given an insertion sequence of `N` distinct integers (`1 <= N <= 1000`), count how many reorderings (including the original) yield the exact same Binary Search Tree, modulo $10^9 + 7$.

## Explanation & Approach

### Step 1: Root Must Come First
For any subtree rooted at node `u`, `u` **must** be inserted before any element in its left subtree `L` (values `< u`) and before any element in its right subtree `R` (values `> u`).

### Step 2: Interleaving Subtrees
Relative insertions inside `L` and `R` do not interfere with each other because `u` already routes values `< u` left and `> u` right.
If `L` has size `ls` with `lw` valid orderings, and `R` has size `rs` with `rw` valid orderings, we can pick which `ls` of the `ls + rs` remaining positions belong to `L` in $\binom{ls + rs}{ls}$ ways:
$$ways[u] = \binom{ls + rs}{ls} \cdot ways[L] \cdot ways[R] \bmod (10^9 + 7)$$

### Step 3: Iterative Bottom-Up Pass
Build the BST iteratively in array form (`left[i]`, `right[i]`). Since a parent always has a smaller insertion index than its children, iterating `i = N - 1` down to `0` naturally evaluates children before parents without recursion!

## Example

### Input:
```text
5
3 4 5 1 2
```

### Trace:
- Root `3`: left subtree `[1, 2]` (`ls=2, lw=1`), right subtree `[4, 5]` (`rs=2, rw=1`).
- `ways[root] = C(4, 2) * 1 * 1 = 6`.

Output: `6`

## Java Solution

```java
// Same Search Tree, Different Order - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long MOD = 1_000_000_007L;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int[] vals = new int[n];
        for (int i = 0; i < n; i++) vals[i] = scanner.nextInt();

        long[][] comb = new long[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            comb[i][0] = comb[i][i] = 1;
            for (int j = 1; j < i; j++) {
                comb[i][j] = (comb[i - 1][j - 1] + comb[i - 1][j]) % MOD;
            }
        }

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        for (int i = 1; i < n; i++) {
            int cur = 0;
            while (true) {
                if (vals[i] < vals[cur]) {
                    if (left[cur] == -1) { left[cur] = i; break; }
                    cur = left[cur];
                } else {
                    if (right[cur] == -1) { right[cur] = i; break; }
                    cur = right[cur];
                }
            }
        }

        int[] size = new int[n];
        long[] ways = new long[n];
        // Node i was inserted before any of its children, so reverse order is bottom-up
        for (int i = n - 1; i >= 0; i--) {
            int ls = (left[i] == -1) ? 0 : size[left[i]];
            int rs = (right[i] == -1) ? 0 : size[right[i]];
            long lw = (left[i] == -1) ? 1 : ways[left[i]];
            long rw = (right[i] == -1) ? 1 : ways[right[i]];
            size[i] = 1 + ls + rs;
            ways[i] = comb[ls + rs][ls] * lw % MOD * rw % MOD;
        }

        System.out.println(ways[0]);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N^2)$ worst case (skewed BST insertion + Pascal's triangle table).

### Space Complexity:
$O(N^2)$ for Pascal's triangle table.
