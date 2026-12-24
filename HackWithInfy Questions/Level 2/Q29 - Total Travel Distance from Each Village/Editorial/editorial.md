# Editorial: Total Travel Distance from Each Village

## Difficulty

Hard

## Prerequisites
- Trees
- Rerooting Tree DP

## Problem Statement

Given a tree of `N` villages (`N <= 2 * 10^5`), compute the sum of distances from every village `u` to all other villages in $O(N)$ time.

## Explanation & Approach

### Step 1: Root at Village 1 (Bottom-Up Pass)
Using an iterative BFS traversal, compute the subtree size `sub[u]` for every village `u`. Observe that the distance from village `1` to `v` equals the number of edges on the `1 -> v` path; counting how many destinations `v` pass through each edge `(parent[u], u)` gives:
$$ans[1] = \sum_{u=2}^{N} sub[u]$$

### Step 2: Reroot from Parent `p` to Child `u` (Top-Down Pass)
When moving the root from `p` across one road to its child `u`:
- All `sub[u]` villages inside `u`'s subtree become **1 step closer**.
- All `N - sub[u]` villages outside `u`'s subtree become **1 step farther**.

Thus:
$$ans[u] = ans[p] - sub[u] + (N - sub[u]) = ans[p] + N - 2 \cdot sub[u]$$

Use `long` because for a path of length $2 \times 10^5$, distances reach $\approx 2 \times 10^{10}$.

## Example

### Input:
```text
6
1 2
2 3
3 4
3 5
3 6
```

### Trace:
- Subtree sizes: `sub[4]=sub[5]=sub[6]=1`, `sub[3]=4`, `sub[2]=5`, `sub[1]=6`.
- `ans[1] = 5 + 4 + 1 + 1 + 1 = 12`.
- `ans[2] = 12 + 6 - 2(5) = 8`.
- `ans[3] = 8 + 6 - 2(4) = 6`.
- `ans[4] = ans[5] = ans[6] = 6 + 6 - 2(1) = 10`.

Output: `12 8 6 10 10 10`

## Java Solution

```java
// Total Travel Distance from Each Village - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }

        int[] parent = new int[n + 1];
        int[] order = new int[n];
        int head = 0, tail = 0;
        order[tail++] = 1;
        parent[1] = -1;
        while (head < tail) {
            int u = order[head++];
            for (int v : adj[u]) {
                if (v != parent[u]) {
                    parent[v] = u;
                    order[tail++] = v;
                }
            }
        }

        long[] sub = new long[n + 1];
        Arrays.fill(sub, 1L);
        long[] ans = new long[n + 1];

        for (int i = n - 1; i >= 1; i--) {
            int u = order[i];
            sub[parent[u]] += sub[u];
            ans[1] += sub[u];
        }

        for (int i = 1; i < n; i++) {
            int u = order[i];
            int p = parent[u];
            ans[u] = ans[p] + n - 2L * sub[u];
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) sb.append(' ');
            sb.append(ans[i]);
        }
        System.out.println(sb);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N)$, via two linear iterative passes.

### Space Complexity:
$O(N)$ for tree storage and `long` arrays.
