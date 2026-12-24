# Editorial: Critical Cables

## 1. Problem Overview

Given an undirected multigraph with $N$ vertices ($1 \le N \le 10^5$), $M$ edges ($0 \le M \le 2 \times 10^5$, parallel edges allowed, no self-loops), find all **bridges** (critical edges whose removal increases the number of connected components). Output the count, then each bridge `(u, v)` with `u < v` in sorted order.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Remove One Edge at a Time)
- **Idea:** For each of the $M$ edges, temporarily remove it and run BFS/DFS to check if components increase.
- **Why it fails:** $\mathcal{O}(M \cdot (N + M)) \approx 6 \times 10^{10}$ operations — immediate TLE.

### Approach 2: Tarjan's Bridge-Finding Algorithm (Iterative, Optimal: $\mathcal{O}(N + M + C \log C)$)
- **Key Observation (DFS Tree & Low-Link Values):** In a DFS traversal, assign each vertex `u` its entry time `tin[u]` and compute `low[u]`, the minimum `tin` reachable from the subtree of `u` using at most one non-parent back-edge.
  - A tree edge `(p, u)` is a bridge **if and only if** `low[u] > tin[p]` (no vertex in `u`'s subtree can bypass `(p, u)` to reach `p` or an ancestor of `p`).
- **Handling Parallel Edges:** Standard textbook Tarjan skips `v == parentVertex`. With parallel cables between `p` and `u`, skipping by vertex would fail to notice the second parallel cable! Instead, track **`parentEdgeId`** (skip only the exact half-edge pair `eid == parentEdge[u]`). Any parallel cable is seen as a distinct `eid`, updates `low[u] = min(low[u], tin[p])`, and prevents false bridge detection.
- **Avoiding `StackOverflowError`:** Since $N \le 10^5$, recursive DFS fails on chain graphs under default JVM stack limits (~1 MB). Simulating Tarjan's DFS explicitly with primitive arrays (`stack[]`, `curEdge[]`, `parentNode[]`, `parentEdge[]`) guarantees stack safety and speed.

---

## 3. Algorithm

1. Store edge `i` (`0 .. M - 1`) as directed half-edges `2*i` (`u -> v`) and `2*i + 1` (`v -> u`) in flat arrays `head`, `to`, `next`.
2. Copy `head` into `curEdge` for resumable iterative DFS.
3. For each vertex `root = 1..N` with `tin[root] == 0`:
   - Push `root` with `tin[root] = low[root] = ++timer`, `parentEdge[root] = -1`, `parentNode[root] = 0`.
   - While stack non-empty:
     - Inspect `e = curEdge[u]`. If `e != -1`, advance `curEdge[u] = next[e]`:
       - Skip if `(e >> 1) == parentEdge[u]`.
       - If `tin[v] != 0`: back-edge $\implies$ `low[u] = Math.min(low[u], tin[v])`.
       - Else: tree-edge $\implies$ init `v`, set `parentNode[v] = u`, `parentEdge[v] = e >> 1`, push `v`.
     - Else (finished all neighbors of `u`): pop `u`; if `p = parentNode[u]` exists:
       - Propagate `low[p] = Math.min(low[p], low[u])`.
       - If `low[u] > tin[p]`, record bridge `(min(p, u), max(p, u))`.
4. Pack bridges into `long[]` as `(((long) a) << 20) | b`, sort, and output count + sorted pairs.

---

## 4. Dry Run (`Example 1: N = 5, M = 5`)

- `1 -> 2 -> 3 -> 1` forms a cycle: `tin = [1, 2, 3]` and back-edge `(3, 1)` drops `low[3] = 1`, propagating `low[2] = 1`. Neither `(1,2)`, `(2,3)`, nor `(3,1)` satisfies `low[child] > tin[parent]`.
- Branch `3 -> 4 -> 5`: `tin[4] = 4, tin[5] = 5`.
  - Returning from `5` to `4`: `low[5] = 5 > tin[4] = 4` $\implies$ bridge `(4, 5)`.
  - Returning from `4` to `3`: `low[4] = 4 > tin[3] = 3` $\implies$ bridge `(3, 4)`.
- Sorted output: `2`, then `3 4` and `4 5`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N + M + C \log C)$, where $C \le N - 1$ is the number of critical cables.
- **Space Complexity:** $\mathcal{O}(N + M)$ using compact primitive arrays.

---

## 6. Edge Cases

1. **Parallel Cables (`[(1,2), (1,2)]`):** Comparing edge IDs rather than vertex IDs yields `0` bridges.
2. **Disconnected Components (`M = 0` or multiple trees):** Outer loop over `1..N` checks every component.
3. **100,000-Node Chain Graph:** Iterative DFS handles depth $10^5$ without `StackOverflowError`.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public long[] findCriticalCables(int n, int m, int[] uArr, int[] vArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCap = Math.max(1, 2 * m);
        int[] to = new int[edgeCap];
        int[] next = new int[edgeCap];

        int ptr = 0;
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            to[ptr] = v; next[ptr] = head[u]; head[u] = ptr++;
            to[ptr] = u; next[ptr] = head[v]; head[v] = ptr++;
        }

        int[] curEdge = head.clone();
        int[] tin = new int[n + 1];
        int[] low = new int[n + 1];
        int[] parentNode = new int[n + 1];
        int[] parentEdge = new int[n + 1];
        int[] stack = new int[n + 1];

        long[] bridges = new long[Math.max(1, m)];
        int bridgeCount = 0;
        int timer = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;

            int top = 0;
            tin[root] = low[root] = ++timer;
            parentNode[root] = 0;
            parentEdge[root] = -1;
            stack[top++] = root;

            while (top > 0) {
                int u = stack[top - 1];
                int e = curEdge[u];
                if (e != -1) {
                    curEdge[u] = next[e];
                    int eid = e >> 1;
                    if (eid == parentEdge[u]) continue;

                    int v = to[e];
                    if (tin[v] != 0) {
                        if (tin[v] < low[u]) low[u] = tin[v];
                    } else {
                        tin[v] = low[v] = ++timer;
                        parentNode[v] = u;
                        parentEdge[v] = eid;
                        stack[top++] = v;
                    }
                } else {
                    top--;
                    int p = parentNode[u];
                    if (p != 0) {
                        if (low[u] < low[p]) low[p] = low[u];
                        if (low[u] > tin[p]) {
                            int a = Math.min(p, u);
                            int b = Math.max(p, u);
                            bridges[bridgeCount++] = (((long) a) << 20) | b;
                        }
                    }
                }
            }
        }

        long[] res = Arrays.copyOf(bridges, bridgeCount);
        Arrays.sort(res);
        return res;
    }
}
```
