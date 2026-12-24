# Editorial: How Many Fastest Routes

## 1. Problem Overview

Given an undirected weighted graph with $N$ vertices ($1 \le N \le 10^5$), $M$ edges ($0 \le M \le 2 \times 10^5$), and positive weights $1 \le W \le 10^9$, compute both the shortest distance from vertex `1` to vertex `N` and the total number of shortest paths modulo $10^9 + 7$. Parallel edges count distinctly. Print `-1` if vertex `N` is unreachable.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (BFS / DFS Over All Paths)
- **Idea:** Enumerate all paths from `1` to `N` tracking shortest time.
- **Why it fails:** A chain of diamonds `(1 -> {2,3} -> 4 -> ...)` creates $2^{N/3}$ shortest paths — exponential blowup!

### Approach 2: Dijkstra's Algorithm with Shortest-Path DAG Counting (Optimal)
- **Key Observation:** Because every edge weight $W \ge 1$ is strictly positive, the subgraph formed by all tight shortest-path edges (`dist[u] + W == dist[v]`) is guaranteed to be a **Directed Acyclic Graph (DAG)**!
- Even better, we do **not** need a second pass: Dijkstra processes vertices in non-decreasing order of `dist[u]`. When vertex `u` is finalized (popped with `d == dist[u]`):
  - All shortest paths into `u` have already been accumulated into `ways[u]`.
  - For every edge `u -> v` of weight `w`:
    - If `d + w < dist[v]`: we found a strictly shorter route to `v`! Set `dist[v] = d + w`, reset `ways[v] = ways[u]`, and push `(dist[v], v)`.
    - Else if `d + w == dist[v]`: we found additional shortest routes to `v`! Add `ways[v] = (ways[v] + ways[u]) % MOD`. (Do *not* re-push `v` — it is already in the heap at distance `dist[v]`!)
- Parallel edges between `(u, v)` naturally appear as separate entries in the adjacency list and therefore add to `ways[v]` independently whenever multiple parallel roads share the minimum weight.

---

## 3. Algorithm

1. Store edges in a compact forward-star adjacency list (`head[]`, `to[]`, `next[]`, `weight[]` for `2 * M` directed half-edges).
2. Allocate `long[] dist = new long[N + 1]` filled with `Long.MAX_VALUE / 4`, and `int[] ways = new int[N + 1]`.
3. Set `dist[1] = 0`, `ways[1] = 1`, and push `(0, 1)` into a min-heap ordered by distance.
4. While heap is non-empty:
   - Pop `(d, u)`. If `d > dist[u]`, skip stale entry.
   - For each incident edge `u -> v` with weight `w`:
     - Let `nd = d + w`.
     - If `nd < dist[v]`: update `dist[v] = nd`, `ways[v] = ways[u]`, push `(nd, v)`.
     - Else if `nd == dist[v]`: `ways[v] = (ways[v] + ways[u]) % MOD`.
5. If `dist[N] >= Long.MAX_VALUE / 4`, print `-1`; otherwise print `dist[N] + " " + ways[N]`.

---

## 4. Dry Run (`Example 1: N=4, M=5`)

- Start: `dist[1] = 0, ways[1] = 1`, heap = `[(0, 1)]`.
- Pop `(0, 1)`: relaxes `2` (`dist=1, ways=1`) and `3` (`dist=1, ways=1`).
- Pop `(1, 2)`: relaxes `4` (`dist=2, ways=1`); `3` via `2 -> 3` has `1 + 5 > 1` (ignored).
- Pop `(1, 3)`: checks `4` (`1 + 1 == dist[4] == 2` $\implies$ `ways[4] = 1 + 1 = 2`).
- Pop `(2, 4)`: all neighbors already worse.
- Answer: `2 2`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}((N + M) \log N)$ — standard Dijkstra with stale-entry skipping over $M \le 2 \times 10^5$ edges.
- **Space Complexity:** $\mathcal{O}(N + M)$ for compact flat adjacency arrays and heap.

---

## 6. Edge Cases

1. **`N = 1, M = 0`:** Start equals destination $\implies$ prints `0 1`.
2. **Unreachable `N`:** `dist[N]` remains `INF` $\implies$ prints `-1`.
3. **64-bit Distance (`long`):** Up to $10^5$ edges of weight $10^9$ produce path sums near $10^{14}$, far exceeding 32-bit `int`.
4. **Parallel Roads & Self-Loops:** Parallel edges increment `ways[]` separately; self-loops with $W \ge 1$ satisfy `d + W > d` so they are safely ignored.

---

## 7. Java Implementation

```java
import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    private static final int MOD = 1_000_000_007;
    private static final long INF = Long.MAX_VALUE / 4;

    public String countFastestRoutes(int n, int m, int[] uArr, int[] vArr, int[] wArr) {
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int edgeCount = 2 * m;
        int[] to = new int[edgeCount];
        int[] next = new int[edgeCount];
        int[] weight = new int[edgeCount];

        int ptr = 0;
        for (int i = 0; i < m; i++) {
            int u = uArr[i], v = vArr[i], w = wArr[i];
            to[ptr] = v; weight[ptr] = w; next[ptr] = head[u]; head[u] = ptr++;
            to[ptr] = u; weight[ptr] = w; next[ptr] = head[v]; head[v] = ptr++;
        }

        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);
        int[] ways = new int[n + 1];
        dist[1] = 0;
        ways[1] = 1;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0L, 1L});

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long d = top[0];
            int u = (int) top[1];
            if (d > dist[u]) continue;

            for (int e = head[u]; e != -1; e = next[e]) {
                int v = to[e];
                long nd = d + weight[e];
                if (nd < dist[v]) {
                    dist[v] = nd;
                    ways[v] = ways[u];
                    pq.offer(new long[]{nd, v});
                } else if (nd == dist[v]) {
                    ways[v] += ways[u];
                    if (ways[v] >= MOD) ways[v] -= MOD;
                }
            }
        }

        return dist[n] >= INF ? "-1" : (dist[n] + " " + ways[n]);
    }
}
```
