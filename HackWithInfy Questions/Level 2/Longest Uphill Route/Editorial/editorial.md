# Editorial: Longest Uphill Route

## 1. Problem Overview

Given an $N \times M$ integer grid ($1 \le N, M \le 1000$, $0 \le \text{altitude} \le 10^9$), find the maximum number of cells visited along a 4-neighbor path with strictly increasing altitudes.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (DFS Without Memoization)
- **Idea:** Run DFS from every cell exploring all strictly higher neighbors.
- **Why it fails:** Repeatedly recomputes overlapping paths, causing exponential time blowup.

### Approach 2: Better — Recursive DFS + Memoization
- **Idea:** Cache `memo[r][c]` = longest uphill path starting at `(r, c)`.
- **Critical Pitfall at $N = M = 1000$:** A strictly increasing snake path visiting all $10^6$ cells produces recursion depth $10^6$, crashing with **`StackOverflowError`** under default JVM stack limits!

### Approach 3: Iterative Kahn's Topological Sort (Optimal & Stack-Safe)
- **Key Observation:** Orienting edges `u -> v` wherever `alt[v] > alt[u]` forms a **Directed Acyclic Graph (DAG)**. Let `indegree[u]` be the number of strictly lower 4-neighbors (`0..4`).
- Peeling the DAG layer-by-layer using Kahn's BFS:
  - Layer `1` contains all local minima (`indegree == 0`).
  - A node `v` reaches `indegree == 0` in Layer `L + 1` **if and only if** the longest incoming path from its predecessors ends in Layer `L`.
  - Thus the total number of BFS layers equals the exact longest path length—100% iteratively using flat primitive arrays!

---

## 3. Algorithm

1. Flatten the grid into `int[] alt = new int[N * M]`.
2. Compute `byte[] indeg` (`0..4`) for each cell and enqueue all cells with `indeg == 0` into `int[] queue`.
3. Run layered BFS (`head < levelEnd`): increment `layers`, decrement `indeg` of strictly higher neighbors, and enqueue those reaching `0`.
4. Return `layers`.

---

## 4. Dry Run (`Example 1`)

`[[9,9,4],[6,6,8],[2,1,1]]`:
- Layer 1 (`indeg=0`): `4(0,2), 1(2,1), 1(2,2)`.
- Layer 2: `6(1,1), 8(1,2), 2(2,0)`.
- Layer 3: `9(0,1), 6(1,0)`.
- Layer 4: `9(0,0)`.
Total layers = `4`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N \cdot M)$ — each cell enters the queue once and checks 4 neighbors.
- **Space Complexity:** $\mathcal{O}(N \cdot M)$ (~9 MB total for `1000 x 1000`, zero call-stack risk).

---

## 6. Edge Cases

1. **`1 x 1` Grid / Equal Altitudes:** Every cell has `indeg == 0` $\implies$ `1` layer.
2. **$10^6$-Cell Snake Path:** Flat queue handles depth `1,000,000` without `StackOverflowError`.

---

## 7. Java Implementation

```java
class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int total = n * m;

        int[] alt = new int[total];
        for (int i = 0; i < n; i++) {
            System.arraycopy(matrix[i], 0, alt, i * m, m);
        }

        byte[] indeg = new byte[total];
        int[] queue = new int[total];
        int tail = 0;

        for (int r = 0; r < n; r++) {
            int rowBase = r * m;
            for (int c = 0; c < m; c++) {
                int idx = rowBase + c;
                int v = alt[idx];
                byte deg = 0;
                if (r > 0 && alt[idx - m] < v) deg++;
                if (r + 1 < n && alt[idx + m] < v) deg++;
                if (c > 0 && alt[idx - 1] < v) deg++;
                if (c + 1 < m && alt[idx + 1] < v) deg++;
                indeg[idx] = deg;
                if (deg == 0) {
                    queue[tail++] = idx;
                }
            }
        }

        int head = 0;
        int layers = 0;
        while (head < tail) {
            int levelEnd = tail;
            layers++;
            while (head < levelEnd) {
                int u = queue[head++];
                int r = u / m;
                int c = u - r * m;
                int v = alt[u];

                if (r > 0 && alt[u - m] > v && --indeg[u - m] == 0) queue[tail++] = u - m;
                if (r + 1 < n && alt[u + m] > v && --indeg[u + m] == 0) queue[tail++] = u + m;
                if (c > 0 && alt[u - 1] > v && --indeg[u - 1] == 0) queue[tail++] = u - 1;
                if (c + 1 < m && alt[u + 1] > v && --indeg[u + 1] == 0) queue[tail++] = u + 1;
            }
        }

        return layers;
    }
}
```
