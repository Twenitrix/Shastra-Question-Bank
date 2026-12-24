# Editorial: Single Points of Failure

## 1. Problem Overview

Given an undirected graph with $N$ routers ($1 \le N \le 10^5$) and $M$ two-way links ($0 \le M \le 2 \times 10^5$), find all **articulation points** (cut vertices)—vertices whose removal increases the number of connected components among the remaining vertices. Print their count, and if non-zero, their sorted IDs on the next line.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Remove One Vertex at a Time)
- **Idea:** Remove each router `x` (`1..N`), run BFS/DFS or DSU on the remaining `N - 1` vertices, and check whether the component count strictly exceeds the original count of non-empty components.
- **Why it fails:** $\mathcal{O}(N \cdot (N + M)) \approx 3 \times 10^{10}$ operations — immediate TLE.

### Approach 2: Iterative Tarjan's Articulation-Point Algorithm (Optimal: $\mathcal{O}(N + M)$)
- **Key Observation (DFS Tree Conditions):** Perform a DFS tracking entry time `tin[u]` and low-link `low[u]` (the earliest `tin` reachable from `u`'s DFS subtree using at most one back-edge):
  1. **DFS Root Case (`parent == 0`):** A DFS root `r` splits the component if and only if it has **`>= 2` independent DFS tree children** (`rootChildren >= 2`).
  2. **Non-Root Case (`parent != 0`):** A router `p` is an articulation point if it has **at least one DFS child `u`** whose subtree cannot reach any strict ancestor of `p` via a back-edge, i.e., **`low[u] >= tin[p]`**.
- **Stack Safety (`N <= 10^5`):** Standard recursive DFS overflows the default JVM call stack on long chain graphs of $10^5$ nodes. Implementing Tarjan's DFS explicitly with primitive arrays (`stack[]`, `curEdge[]`, `childCount[]`, `parentNode[]`, `parentEdge[]`) eliminates recursion completely.

---

## 3. Algorithm

1. Build flat forward-star adjacency arrays `head`, `to`, `next` for all `2 * M` directed half-edges.
2. Copy `head` into `curEdge` and allocate `tin`, `low`, `parentNode`, `parentEdge`, `childCount`, `stack`, and `boolean[] isCut`.
3. For each unvisited vertex `root = 1..N`:
   - Push `root` with `tin[root] = low[root] = ++timer`, `parentEdge[root] = -1`.
   - While stack non-empty, inspect top `u` and its next edge `e = curEdge[u]`:
     - If `e != -1`: advance `curEdge[u] = next[e]`. Skip if `(e >> 1) == parentEdge[u]`. Let `v = to[e]`:
       - If `tin[v] != 0`: back-edge $\implies$ `low[u] = Math.min(low[u], tin[v])`.
       - Else: increment `childCount[u]`, initialize `v` with `parentNode[v] = u`, `parentEdge[v] = e >> 1`, and push `v`.
     - Else (done with `u`'s edges): pop `u`. If `p = parentNode[u]` exists:
       - `low[p] = Math.min(low[p], low[u])`.
       - If `parentNode[p] != 0 && low[u] >= tin[p]`, set `isCut[p] = true`.
       - Else if `parentNode[p] == 0 && childCount[p] >= 2`, set `isCut[p] = true`.
4. Scan `isCut[1..N]` in increasing order to collect critical vertices (naturally sorted in $\mathcal{O}(N)$!), print count, and print the list only if `count > 0`.

---

## 4. Dry Run (`Example 1: N = 5, M = 5`)

- DFS from `1`: visits `1 -> 2 -> 3` (back-edge `3 -> 1` sets `low[3] = 1`, `low[2] = 1`), then `3 -> 4 -> 5`.
- Popping `5`: `low[5] = 5 >= tin[4] = 4` $\implies$ `isCut[4] = true`.
- Popping `4`: `low[4] = 4 >= tin[3] = 3` $\implies$ `isCut[3] = true`.
- Root `1` has only `1` DFS child (`2`), so `isCut[1] = false`.
- Result: `2` critical routers: `3 4`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N + M)$ — linear pass over vertices and edges, with sorted output obtained directly by iterating `1..N`.
- **Space Complexity:** $\mathcal{O}(N + M)$ using primitive arrays.

---

## 6. Edge Cases

1. **No Critical Routers (`0`):** Must print `0` with **no** trailing second line.
2. **Isolated Vertices / Disconnected Graph:** Single isolated node (`childCount = 0`) is NOT a cut vertex; DFS loops over all components.
3. **Parallel Links & Self-Loops:** Skipping exact `parentEdge` ID handles parallel links accurately, and self-loops (`v == u`) leave `low[u]` unaffected.
4. **Chain Graph ($N = 10^5$):** Iterative explicit stack prevents `StackOverflowError`.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public boolean[] findArticulationPoints(int n, int m, int[] uArr, int[] vArr) {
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
        int[] childCount = new int[n + 1];
        int[] stack = new int[n + 1];
        boolean[] isCut = new boolean[n + 1];
        int timer = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;

            int top = 0;
            tin[root] = low[root] = ++timer;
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
                        childCount[u]++;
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
                        if (parentNode[p] != 0 && low[u] >= tin[p]) {
                            isCut[p] = true;
                        } else if (parentNode[p] == 0 && childCount[p] >= 2) {
                            isCut[p] = true;
                        }
                    }
                }
            }
        }

        return isCut;
    }
}
```
