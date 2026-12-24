# Editorial: Guarding the Corridors

## Difficulty

Hard

## Prerequisites
- Trees
- Iterative Tree Dynamic Programming (Minimum Vertex Cover)

## Problem Statement

Find the minimum vertex cover of a tree of `N` nodes—i.e., the smallest subset of rooms such that every corridor has at least one endpoint in the subset.

## Explanation & Approach

### Step 1: Define DP States
Root the tree arbitrarily at room `1`. For each room `u`, define:
- `dp0[u]`: minimum guards in `u`'s subtree if `u` does **not** have a guard.
- `dp1[u]`: minimum guards in `u`'s subtree if `u` **has** a guard.

### Step 2: Transitions
- If `u` does **not** have a guard, every corridor `(u, v)` to a child `v` must be watched by `v`, so `v` **must** have a guard:
  `dp0[u] = sum(dp1[v])`
- If `u` **has** a guard, all corridors `(u, v)` are already covered, so each child `v` can take its optimal choice:
  `dp1[u] = 1 + sum(min(dp0[v], dp1[v]))`

### Step 3: Stack-Safe Iterative Post-Order
Because $N$ can be $10^5$, a deep path tree can overflow recursion stacks. We build a BFS ordering `order[0..N-1]` and process it in reverse (`N-1` down to `0`) so every child finishes before its parent.

## Example

### Input:
```text
5
1 2
1 3
3 4
3 5
```

### Trace:
- Leaves `2, 4, 5`: `dp0 = 0, dp1 = 1`.
- Node `3`: `dp0[3] = dp1[4] + dp1[5] = 2`, `dp1[3] = 1 + min(0,1) + min(0,1) = 1`.
- Node `1`: `dp0[1] = dp1[2] + dp1[3] = 1 + 1 = 2`, `dp1[1] = 1 + min(0,1) + min(2,1) = 3`.
- Answer: `min(dp0[1], dp1[1]) = 2`.

Output: `2`

## Java Solution

```java
// Guarding the Corridors - Solution/Solution.java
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

        int[] dp0 = new int[n + 1]; // u has NO guard
        int[] dp1 = new int[n + 1]; // u HAS a guard
        Arrays.fill(dp1, 1);

        for (int i = n - 1; i >= 0; i--) {
            int u = order[i];
            int p = parent[u];
            if (p != -1) {
                dp0[p] += dp1[u];
                dp1[p] += Math.min(dp0[u], dp1[u]);
            }
        }

        System.out.println(Math.min(dp0[1], dp1[1]));
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N)$, visiting each room and corridor a constant number of times.

### Space Complexity:
$O(N)$ for the adjacency list and DP arrays.
