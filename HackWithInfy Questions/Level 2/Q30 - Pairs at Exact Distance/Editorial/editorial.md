# Editorial: Pairs at Exact Distance

## Difficulty

Hard

## Prerequisites
- Trees
- Centroid Decomposition

## Problem Statement

Count the number of unordered pairs of distinct nodes in a tree whose shortest path has length exactly `K` (`1 <= K <= 500`, `N <= 50,000`).

## Explanation & Approach

### Step 1: Centroid Decomposition
Every path of length `K` in a tree can be uniquely counted at the highest **centroid** along that path. Removing a centroid splits the tree into subtrees each of size at most half of the current component, guaranteeing $O(\log N)$ decomposition depth.

### Step 2: Count Paths Passing Through the Centroid
For a centroid `c`:
1. Maintain `cnt[d]`, the count of nodes in already-processed branches at distance `d` from `c` (`cnt[0] = 1` represents `c` itself).
2. For each unremoved neighbor `nb` of `c`, perform a depth-bounded iterative BFS up to distance `K`.
   - For every node at distance `d <= K`, add `cnt[K - d]` to the answer (pairing it with nodes in earlier branches or `c` itself).
   - Once the branch is queried, add its nodes into `cnt[d]`.
3. Reset `cnt` up to the maximum depth seen, mark `c` removed, and enqueue its unremoved neighbor components.

## Example

### Input:
```text
5 2
1 2
1 3
2 4
2 5
```

### Trace:
- Centroid is `2` (size 5, neighbor subtrees sizes `1, 1, 2`).
- `cnt[0] = 1`.
- Branch `4`: `dist=1`, adds `cnt[1]=0`; sets `cnt[1]=1`.
- Branch `5`: `dist=1`, adds `cnt[1]=1` -> `(4,5)`; sets `cnt[1]=2`.
- Branch `1 -> 3`: `1` (`dist=1`) adds `cnt[1]=2` -> `(1,4),(1,5)`; `3` (`dist=2`) adds `cnt[0]=1` -> `(2,3)`.
- Total = `1 + 2 + 1 = 4`.

Output: `4`

## Java Solution

```java
// Pairs at Exact Distance - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();

        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            adj[u].add(v);
            adj[v].add(u);
        }

        boolean[] removed = new boolean[n + 1];
        int[] parent = new int[n + 1];
        int[] sub = new int[n + 1];
        int[] compNodes = new int[n];
        int[] dist = new int[n + 1];
        int[] cnt = new int[k + 1];

        ArrayDeque<Integer> work = new ArrayDeque<>();
        work.push(1);
        long ans = 0;

        while (!work.isEmpty()) {
            int start = work.pop();
            int compSize = 0;
            compNodes[compSize++] = start;
            parent[start] = 0;

            for (int idx = 0; idx < compSize; idx++) {
                int u = compNodes[idx];
                sub[u] = 1;
                for (int v : adj[u]) {
                    if (!removed[v] && v != parent[u]) {
                        parent[v] = u;
                        compNodes[compSize++] = v;
                    }
                }
            }

            if (compSize <= k) continue;

            for (int idx = compSize - 1; idx >= 1; idx--) {
                int u = compNodes[idx];
                sub[parent[u]] += sub[u];
            }

            int centroid = start;
            int prev = 0;
            while (true) {
                int heavy = 0;
                for (int v : adj[centroid]) {
                    if (!removed[v] && v != prev && sub[v] > compSize / 2) {
                        heavy = v;
                        break;
                    }
                }
                if (heavy == 0) break;
                prev = centroid;
                centroid = heavy;
            }

            removed[centroid] = true;
            cnt[0] = 1;
            int maxSeen = 0;

            for (int nb : adj[centroid]) {
                if (removed[nb]) continue;
                int subCount = 0;
                compNodes[subCount++] = nb;
                parent[nb] = centroid;
                dist[nb] = 1;

                for (int idx = 0; idx < subCount; idx++) {
                    int u = compNodes[idx];
                    int d = dist[u];
                    if (d <= k) {
                        if (k - d <= maxSeen) {
                            ans += cnt[k - d];
                        }
                        if (d < k) {
                            for (int v : adj[u]) {
                                if (!removed[v] && v != parent[u]) {
                                    parent[v] = u;
                                    dist[v] = d + 1;
                                    compNodes[subCount++] = v;
                                }
                            }
                        }
                    }
                }

                for (int idx = 0; idx < subCount; idx++) {
                    int d = dist[compNodes[idx]];
                    if (d <= k) {
                        cnt[d]++;
                        if (d > maxSeen) maxSeen = d;
                    }
                }
            }

            for (int d = 0; d <= maxSeen; d++) cnt[d] = 0;
            for (int nb : adj[centroid]) {
                if (!removed[nb]) work.push(nb);
            }
        }

        System.out.println(ans);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \log N)$, since each node belongs to at most $O(\log N)$ centroid components and the `cnt` reset only clears depths actually visited.

### Space Complexity:
$O(N + K)$ auxiliary space, with zero deep recursion.
