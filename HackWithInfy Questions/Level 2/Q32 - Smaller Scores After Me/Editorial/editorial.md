# Editorial: Smaller Scores After Me

## Difficulty

Hard

## Prerequisites
- Coordinate Compression
- Fenwick Tree (Binary Indexed Tree)

## Problem Statement

For each index `i` in an array `A[0..N-1]`, count how many indices `j > i` satisfy `A[j] < A[i]`.

## Explanation & Approach

### Step 1: Coordinate Compression
Because $|A_i| \le 10^9$ can be large or negative, sort a copy of the array and deduplicate it into `unique <= N` distinct values. Using binary search, map each `A[i]` to a 1-based rank in `[1, unique]`.

### Step 2: Right-to-Left Fenwick Tree Sweep
Process elements from `i = N - 1` down to `0`:
1. Query the prefix sum of `bit` up to `rank[i] - 1`. This counts all already-processed (right-side) elements with strictly smaller rank.
2. Add `1` at `rank[i]` in the Fenwick Tree.

## Example

### Input:
```text
4
5 2 6 1
```

### Trace:
- Sorted unique: `[1, 2, 5, 6]` (ranks `1..4`).
- `i=3 (1, rank=1)`: prefix sum `0`, insert rank 1.
- `i=2 (6, rank=4)`: prefix sum `1`, insert rank 4.
- `i=1 (2, rank=2)`: prefix sum `1`, insert rank 2.
- `i=0 (5, rank=3)`: prefix sum `2`, insert rank 3.

Output: `2 1 1 0`

## Java Solution

```java
// Smaller Scores After Me - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int[] a = new int[n];
        int[] sorted = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
            sorted[i] = a[i];
        }

        Arrays.sort(sorted);
        int unique = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[unique++] = sorted[i];
            }
        }

        int[] bit = new int[unique + 1];
        int[] ans = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            int rank = Arrays.binarySearch(sorted, 0, unique, a[i]) + 1;
            int sum = 0;
            for (int idx = rank - 1; idx > 0; idx -= idx & -idx) {
                sum += bit[idx];
            }
            ans[i] = sum;
            for (int idx = rank; idx <= unique; idx += idx & -idx) {
                bit[idx]++;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) sb.append(' ');
            sb.append(ans[i]);
        }
        System.out.println(sb);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \log N)$ for sorting, binary search, and Fenwick Tree operations.

### Space Complexity:
$O(N)$ auxiliary space.
