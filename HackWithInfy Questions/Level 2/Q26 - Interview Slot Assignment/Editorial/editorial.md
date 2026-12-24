# Editorial: Interview Slot Assignment

## Difficulty

Hard

## Prerequisites
- Bipartite Graphs
- Maximum Bipartite Matching (Hopcroft-Karp Algorithm)

## Problem Statement

Given `L` candidates, `R` interview slots, and `M` valid `(candidate, slot)` pairs, assign at most one slot to each candidate and at most one candidate to each slot to maximize the total number of scheduled candidates.

## Explanation & Approach

### Step 1: Model as a Bipartite Graph
Represent candidates as vertices `1..L` on the left side and interview slots as vertices `1..R` on the right side. Each pair `(U, V)` adds an undirected edge between candidate `U` and slot `V`. Because a candidate takes at most one slot and a slot holds at most one candidate, the problem asks for the **Maximum Cardinality Bipartite Matching**.

### Step 2: Deduplicate Edges & Apply Hopcroft-Karp
Since `M` can be as large as $10^5$ while $L, R \le 500$, duplicate `(U, V)` pairs may exist; deduplicating with a small `boolean[L+1][R+1]` table keeps the graph simple.

Instead of finding one augmenting path at a time (Kuhn's algorithm, $O(V \cdot E)$), **Hopcroft-Karp** finds a maximal set of shortest vertex-disjoint augmenting paths in each phase:
1. **BFS phase**: Starting from all unmatched left vertices (`pairU[u] == 0`), build a layered graph alternating unmatched and matched edges, computing `dist[u]` and checking if any unmatched right vertex (`pairV[v] == 0`) is reachable.
2. **DFS phase**: Follow shortest-path layers (`dist[nextU] == dist[u] + 1`) to greedily augment vertex-disjoint paths. If a vertex fails to augment, set `dist[u] = INF` so it is pruned for the rest of the phase.

## Example

### Input:
```text
3 3 5
1 1
1 2
2 1
3 2
3 3
```

### Trace:
- Phase 1 BFS reaches unmatched slots from unmatched candidates `1, 2, 3`.
- DFS finds augmenting paths: `1 -> 2`, `2 -> 1`, `3 -> 3`.
- All 3 candidates are matched (`matching = 3`), next BFS finds no unmatched candidates.

Output: `3`

## Java Solution

```java
// Interview Slot Assignment - Solution/Solution.java
import java.util.*;

public class Solution {
    static final int INF = 1_000_000_000;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int L = scanner.nextInt();
        int R = scanner.nextInt();
        int M = scanner.nextInt();

        boolean[][] seen = new boolean[L + 1][R + 1];
        @SuppressWarnings("unchecked")
        List<Integer>[] adj = new ArrayList[L + 1];
        for (int i = 1; i <= L; i++) adj[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            if (!seen[u][v]) {
                seen[u][v] = true;
                adj[u].add(v);
            }
        }

        int[] pairU = new int[L + 1];
        int[] pairV = new int[R + 1];
        int[] dist = new int[L + 1];
        int matching = 0;

        while (bfs(L, adj, pairU, pairV, dist)) {
            for (int u = 1; u <= L; u++) {
                if (pairU[u] == 0 && dfs(u, adj, pairU, pairV, dist)) {
                    matching++;
                }
            }
        }
        System.out.println(matching);
    }

    static boolean bfs(int L, List<Integer>[] adj, int[] pairU, int[] pairV, int[] dist) {
        ArrayDeque<Integer> q = new ArrayDeque<>();
        for (int u = 1; u <= L; u++) {
            if (pairU[u] == 0) {
                dist[u] = 0;
                q.add(u);
            } else {
                dist[u] = INF;
            }
        }
        boolean found = false;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj[u]) {
                int nextU = pairV[v];
                if (nextU == 0) {
                    found = true;
                } else if (dist[nextU] == INF) {
                    dist[nextU] = dist[u] + 1;
                    q.add(nextU);
                }
            }
        }
        return found;
    }

    static boolean dfs(int u, List<Integer>[] adj, int[] pairU, int[] pairV, int[] dist) {
        for (int v : adj[u]) {
            int nextU = pairV[v];
            if (nextU == 0 || (dist[nextU] == dist[u] + 1 && dfs(nextU, adj, pairU, pairV, dist))) {
                pairV[v] = u;
                pairU[u] = v;
                return true;
            }
        }
        dist[u] = INF;
        return false;
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(M + E \sqrt{L + R})$ where $E \le L \cdot R$ is the number of distinct edges.

### Space Complexity:
$O(L \cdot R)$ for deduplication and adjacency lists.
