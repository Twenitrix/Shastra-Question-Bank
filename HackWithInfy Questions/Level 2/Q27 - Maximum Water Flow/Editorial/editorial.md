# Editorial: Maximum Water Flow

## Difficulty

Hard

## Prerequisites
- Directed Graphs & Residual Networks
- Dinic's Maximum Flow Algorithm

## Problem Statement

Given a directed flow network of `N` junctions and `M` pipes with capacities up to $10^9$, compute the maximum flow from source `1` to sink `N`. Because total capacity can exceed $2^{31} - 1$, use 64-bit `long` arithmetic.

## Explanation & Approach

### Step 1: Residual Graph Representation
For each directed pipe `u -> v` with capacity `c`, add a forward edge of capacity `c` and a backward residual edge `v -> u` with initial capacity `0` at index `e ^ 1`. Storing edges in flat arrays (`head`, `to`, `cap`, `nxt`) naturally supports parallel pipes and cycles.

### Step 2: Dinic's Blocking Flow Phases
In each phase:
1. Run **BFS** from junction `1` over edges with `cap > 0` to assign shortest-path levels `level[u]`. Stop when junction `N` is unreachable (`level[N] == -1`).
2. Run **DFS** along edges where `level[v] == level[u] + 1` to push a blocking flow using a current-arc pointer `ptr[u]` so dead-end edges are never revisited within the same phase.

## Example

### Input:
```text
4 5
1 2 3
1 3 2
2 3 1
2 4 2
3 4 3
```

### Trace:
- Phase 1 levels: `level[1]=0, level[2]=1, level[3]=1, level[4]=2`.
  - Push `2` along `1 -> 2 -> 4`.
  - Push `2` along `1 -> 3 -> 4`.
- Phase 2 levels: `level[1]=0, level[2]=1, level[3]=2, level[4]=3`.
  - Push `1` along `1 -> 2 -> 3 -> 4`.
- Total flow = `2 + 2 + 1 = 5`.

Output: `5`

## Java Solution

```java
// Maximum Water Flow - Solution/Solution.java
import java.util.*;

public class Solution {
    static final long INF = Long.MAX_VALUE / 4;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int m = scanner.nextInt();

        int maxEdges = 2 * m + 2;
        int[] head = new int[n + 1];
        Arrays.fill(head, -1);
        int[] to = new int[maxEdges];
        int[] nxt = new int[maxEdges];
        long[] cap = new long[maxEdges];
        int edgeCnt = 0;

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            long c = scanner.nextLong();
            to[edgeCnt] = v; cap[edgeCnt] = c; nxt[edgeCnt] = head[u]; head[u] = edgeCnt++;
            to[edgeCnt] = u; cap[edgeCnt] = 0; nxt[edgeCnt] = head[v]; head[v] = edgeCnt++;
        }

        int[] level = new int[n + 1];
        int[] ptr = new int[n + 1];
        long totalFlow = 0;

        while (bfs(n, head, to, cap, nxt, level)) {
            System.arraycopy(head, 0, ptr, 0, n + 1);
            long pushed;
            while ((pushed = dfs(1, n, INF, to, cap, nxt, level, ptr)) > 0) {
                totalFlow += pushed;
            }
        }
        System.out.println(totalFlow);
    }

    static boolean bfs(int n, int[] head, int[] to, long[] cap, int[] nxt, int[] level) {
        Arrays.fill(level, -1);
        ArrayDeque<Integer> q = new ArrayDeque<>();
        level[1] = 0;
        q.add(1);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int e = head[u]; e != -1; e = nxt[e]) {
                if (cap[e] > 0 && level[to[e]] == -1) {
                    level[to[e]] = level[u] + 1;
                    q.add(to[e]);
                }
            }
        }
        return level[n] != -1;
    }

    static long dfs(int u, int sink, long pushed, int[] to, long[] cap, int[] nxt, int[] level, int[] ptr) {
        if (pushed == 0 || u == sink) return pushed;
        for (; ptr[u] != -1; ptr[u] = nxt[ptr[u]]) {
            int e = ptr[u];
            int v = to[e];
            if (level[v] == level[u] + 1 && cap[e] > 0) {
                long tr = dfs(v, sink, Math.min(pushed, cap[e]), to, cap, nxt, level, ptr);
                if (tr > 0) {
                    cap[e] -= tr;
                    cap[e ^ 1] += tr;
                    return tr;
                }
            }
        }
        return 0;
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N^2 \cdot M)$ worst case (much faster in practice).

### Space Complexity:
$O(N + M)$ for the residual graph arrays.
