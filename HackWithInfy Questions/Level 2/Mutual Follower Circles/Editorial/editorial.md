# Editorial: Mutual Follower Circles

## 1. Problem Overview

Given a directed graph with $N$ vertices ($1 \le N \le 10^5$) and $M$ directed edges ($0 \le M \le 3 \times 10^5$), compute two numbers:
1. The total number of **Strongly Connected Components (SCCs)**.
2. The maximum size (number of vertices) among all SCCs.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (All-Pairs Directed Reachability)
- **Idea:** Run BFS/DFS from every vertex `u` (`1..N`) to build `reach[u][v]`; two vertices share an SCC iff `reach[u][v] && reach[v][u]`.
- **Why it fails:** Takes $\mathcal{O}(N(N + M)) \approx 4 \times 10^{10}$ time and $\mathcal{O}(N^2)$ space — immediate TLE/MLE.

### Approach 2: Better — Kosaraju's Two-Pass Algorithm ($\mathcal{O}(N + M)$)
- **Idea:** Run DFS on the original graph to record finish order, then run DFS on the transposed (reversed) graph in reverse finish order; each DFS tree forms one SCC.
- **Tradeoff:** Requires building **two** adjacency representations (original + reversed graph of $3 \times 10^5$ edges) and two full passes.

### Approach 3: Iterative Tarjan's SCC Algorithm (Optimal: Single-Pass $\mathcal{O}(N + M)$)
- **Key Observation:** Maintain an active stack `onStack[]` of vertices discovered in the current DFS path that haven't yet been assigned to an SCC, along with entry time `tin[u]` and earliest reachable stack-ancestor `low[u]`.
  - When exploring `u -> v`:
    - If `v` is unvisited (`tin[v] == 0`), explore `v` and upon returning update `low[u] = min(low[u], low[v])`.
    - Else if `v` is currently `onStack[v]`, update `low[u] = min(low[u], tin[v])`.
  - When finishing `u`, if `low[u] == tin[u]`, then `u` is the **root** of a maximal SCC! Pop elements from `sccStack` until `u` itself is popped; every popped vertex belongs to this SCC, and we update `sccCount++` and `maxSize`.
- **Stack Safety (`N <= 10^5`):** Standard recursive Tarjan crashes with `StackOverflowError` on $10^5$-vertex cycles/chains. Simulating DFS with explicit primitive arrays makes it 100% stack-safe and blazingly fast.

---

## 3. Algorithm

1. Build compact forward-star adjacency arrays `head`, `to`, `next` for the $M$ directed edges.
2. Copy `head` into `curEdge`, allocate `tin`, `low`, `dfsStack`, `parent`, `sccStack`, and `boolean[] onStack`.
3. For each vertex `root = 1..N` with `tin[root] == 0`:
   - Push `root` onto `dfsStack` and `sccStack`, setting `tin[root] = low[root] = ++timer`, `onStack[root] = true`.
   - While `dfsTop > 0`:
     - Let `u = dfsStack[dfsTop - 1]`, `e = curEdge[u]`.
     - If `e != -1`: advance `curEdge[u] = next[e]`, check `v = to[e]`:
       - If `tin[v] == 0`: init `v` on both stacks with `parent[v] = u`.
       - Else if `onStack[v]`: `low[u] = Math.min(low[u], tin[v])`.
     - Else: pop `u` from `dfsStack`.
       - If `low[u] == tin[u]`: increment `sccCount`, pop from `sccStack` until `u` (clearing `onStack`), count popped vertices as `size`, and update `maxSize = Math.max(maxSize, size)`.
       - If `parent[u] != 0`: `low[parent[u]] = Math.min(low[parent[u]], low[u])`.
4. Print `sccCount + " " + maxSize`.

---

## 4. Dry Run (`Example 1: N = 5, M = 5`)

Edges: `1->2, 2->3, 3->1, 3->4, 4->5`.
- DFS visits `1 -> 2 -> 3 -> 4 -> 5`.
- `5` has no outgoing edges: `low[5] == tin[5] = 5` $\implies$ pops SCC `{5}` (`size = 1`).
- `4` has `low[4] == tin[4] = 4` $\implies$ pops SCC `{4}` (`size = 1`).
- `3` has back-edge `3 -> 1` (`tin[1] = 1`), setting `low[3] = 1`, which propagates to `low[2] = 1`.
- Returning to `1`: `low[1] == tin[1] = 1` $\implies$ pops `{3, 2, 1}` (`size = 3`).
- Total: `3` circles, max size `3` $\implies$ `3 3`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N + M)$ — single DFS pass visiting every vertex and edge once.
- **Space Complexity:** $\mathcal{O}(N + M)$ using primitive arrays (~10 MB total at max constraints, zero recursion stack).

---

## 6. Edge Cases

1. **`M = 0` Isolated Users (`3 0`):** Every user forms a size-1 circle $\implies$ `3 1`.
2. **Self-Loops & Parallel Directed Edges:** Naturally absorbed (`onStack[u]` is true and doesn't affect component partitioning).
3. **$10^5$-Vertex Directed Cycle:** Iterative explicit DFS stack handles depth $10^5$ without `StackOverflowError`, returning `1 100000`.
4. **DAG ($M \le 3 \times 10^5$):** Returns `N 1`.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public int[] countFollowerCircles(int n, int m, int[] uArr, int[] vArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCap = Math.max(1, m);
        int[] to = new int[edgeCap];
        int[] next = new int[edgeCap];

        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i];
            to[i] = v;
            next[i] = head[u];
            head[u] = i;
        }

        int[] curEdge = head.clone();
        int[] tin = new int[n + 1];
        int[] low = new int[n + 1];
        int[] parent = new int[n + 1];
        int[] dfsStack = new int[n + 1];
        int[] sccStack = new int[n + 1];
        boolean[] onStack = new boolean[n + 1];

        int timer = 0;
        int sccCount = 0;
        int maxSize = 0;

        for (int root = 1; root <= n; root++) {
            if (tin[root] != 0) continue;

            int dfsTop = 0;
            int sccTop = 0;
            tin[root] = low[root] = ++timer;
            parent[root] = 0;
            dfsStack[dfsTop++] = root;
            sccStack[sccTop++] = root;
            onStack[root] = true;

            while (dfsTop > 0) {
                int u = dfsStack[dfsTop - 1];
                int e = curEdge[u];
                if (e != -1) {
                    curEdge[u] = next[e];
                    int v = to[e];
                    if (tin[v] == 0) {
                        tin[v] = low[v] = ++timer;
                        parent[v] = u;
                        dfsStack[dfsTop++] = v;
                        sccStack[sccTop++] = v;
                        onStack[v] = true;
                    } else if (onStack[v] && tin[v] < low[u]) {
                        low[u] = tin[v];
                    }
                } else {
                    dfsTop--;
                    if (low[u] == tin[u]) {
                        sccCount++;
                        int size = 0;
                        while (true) {
                            int w = sccStack[--sccTop];
                            onStack[w] = false;
                            size++;
                            if (w == u) break;
                        }
                        if (size > maxSize) {
                            maxSize = size;
                        }
                    }
                    int p = parent[u];
                    if (p != 0 && low[u] < low[p]) {
                        low[p] = low[u];
                    }
                }
            }
        }

        return new int[]{sccCount, maxSize};
    }
}
```
