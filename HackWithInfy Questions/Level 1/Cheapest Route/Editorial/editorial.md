# Editorial: Cheapest Route

## Problem Overview

Given an undirected weighted graph with $N$ vertices ($1 \dots N$) and $M$ edges with positive weights $W_i \ge 1$ (multiple edges and self-loops allowed), find the shortest path distance from vertex $1$ to vertex $N$, or `-1` if unreachable.

---

## Approaches

### 1. Bellman-Ford / SPFA ($O(NM)$)

- **Bellman-Ford** runs $N - 1$ relaxation rounds over all $M$ edges: $O(NM) \approx 2 \times 10^{10}$ operations in the worst case—too slow for $N = 10^5, M = 2 \times 10^5$.
- **Unweighted BFS** does not work because edge weights vary up to $10^9$.

### 2. Optimal Approach: Dijkstra's Algorithm with Primitive Adjacency List & Binary Min-Heap ($O((N + M) \log N)$)

Because all edge weights are strictly positive ($W_i \ge 1$), Dijkstra's greedy invariant holds: whenever the unvisited vertex $u$ with the smallest tentative distance `dist[u]` is extracted from the priority queue, `dist[u]` is guaranteed to be the true shortest path distance from city $1$ to city $u$.

To guarantee high throughput and low memory overhead for $N = 10^5, M = 2 \times 10^5$:
1. **Forward-Star (Primitive Array) Adjacency List:** Store all $2M$ directed half-edges in flat arrays `head[N+1]`, `to[2M]`, `next[2M]`, and `wt[2M]`, eliminating `ArrayList<Edge>` object overhead.
2. **Primitive Binary Min-Heap:** Maintain `(long dist, int node)` pairs in parallel primitive arrays inside `MinHeap`, avoiding `PriorityQueue<long[]>` boxing and garbage collection.
3. **Lazy Deletion:** When popping `(d, u)`, if `d != dist[u]`, discard it immediately because a strictly shorter path to $u$ was already finalized.
4. **Early Exit:** Once `u == N` is popped with `d == dist[N]`, its shortest path is finalized and we can break immediately.

---

## Crucial Implementation Details & Edge Cases

1. **64-bit Distances (`long`):** A path through $N - 1 \approx 10^5$ edges of weight $10^9$ can have total cost up to $\approx 10^{14}$, which overflows 32-bit `int`. Always use `long` for `dist[]`, `wt[]`, and `INF = Long.MAX_VALUE / 4`.
2. **$N = 1$ (Start equals Destination):** `dist[1] = 0`, so even when $M = 0$ (or when self-loops exist on city $1$), the answer is `0`.
3. **$M = 0$ with $N > 1$:** `dist[N]` stays `INF`, so the output is `-1`.
4. **Multiple Edges and Self-Loops:** Both are handled naturally by adjacency relaxation (`nd = d + wt[e] < dist[v]`). Because $W_i \ge 1$, a self-loop can never improve `dist[u]`.
5. **Disconnected Graph:** If $N$ is in a different connected component from $1$, `dist[N]` remains `INF` and `-1` is printed.

---

## Complexity Analysis

- **Time Complexity:** $O((N + M) \log N)$ — at most $M$ relaxations push into the min-heap, and each heap push/pop takes $O(\log M) = O(\log N)$ time.
- **Space Complexity:** $O(N + M)$ for the flat adjacency arrays, `dist[]`, and min-heap.

---

## Dry Run on Sample 1

Input: `N = 5, M = 6`, edges `(1,2,2), (1,3,4), (2,3,1), (2,4,7), (3,5,3), (4,5,1)`.

1. Init: `dist = [_, 0, INF, INF, INF, INF]`, push `(0, 1)`.
2. Pop `(0, 1)`: relax `2` (`dist[2] = 2`), `3` (`dist[3] = 4`). Heap: `{(2,2), (4,3)}`.
3. Pop `(2, 2)`: relax `3` (`2+1 = 3 < 4` $\implies$ `dist[3] = 3`), `4` (`2+7 = 9` $\implies$ `dist[4] = 9`). Heap: `{(3,3), (4,3), (9,4)}`.
4. Pop `(3, 3)`: relax `5` (`3+3 = 6` $\implies$ `dist[5] = 6`). Heap: `{(4,3), (6,5), (9,4)}`.
5. Pop `(4, 3)`: stale (`4 != dist[3] = 3`), skip.
6. Pop `(6, 5)`: `u == 5 == N`, break!

Output: `6`.

---

## Code Walk-Through

1. `FastScanner` reads `n` and `m`, initializes `head[1..n]` to `-1`, and adds both directed half-edges for each of the `m` undirected roads.
2. `dist[1..n]` is filled with `INF`, and `dist[1] = 0L`.
3. `MinHeap` is initialized and seeded with `(0L, 1)`.
4. While the heap is non-empty, pop the minimum `(d, u)`, skip if `d != dist[u]`, stop if `u == n`, and relax all outgoing edges `e` from `u`.
5. Print `-1` if `dist[n] == INF`, otherwise `dist[n]`.
