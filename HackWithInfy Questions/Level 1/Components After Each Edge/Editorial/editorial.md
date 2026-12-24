# Editorial: Components After Each Edge

## Problem Overview

Starting with $N$ isolated vertices ($N$ connected components), process $M$ undirected edges sequentially and report the number of connected components immediately after each edge is added.

---

## Approaches

### 1. Recompute via BFS/DFS After Every Edge ($O(M(N + M))$)

After adding each edge, run a full graph traversal (BFS or DFS) to count connected components.
- **Complexity:** $O(M(N + M))$ time, up to $8 \times 10^{10}$ operations for $N, M = 2 \times 10^5$ — far too slow.

### 2. Optimal Approach: Iterative Disjoint Set Union (DSU) ($O(N + M \alpha(N))$)

Maintain a **Disjoint Set Union (Union-Find)** data structure over the $N$ villages with an integer counter `components` initialized to `N`:
- Initially, for every vertex $i \in \{1, \dots, N\}$, set `parent[i] = i` and `size[i] = 1`.
- For each edge $(u, v)$:
  1. Find the representatives `ru = find(u)` and `rv = find(v)`.
  2. If `ru == rv`, vertices $u$ and $v$ are already in the same connected component, so `components` does not change.
  3. Otherwise (`ru != rv`), merge the smaller tree under the larger tree (**union by size**), update `size[ru] += size[ry]`, and decrement `components` by `1`.
  4. Output `components`.

To guarantee zero stack-overflow risk even on chains of length $2 \times 10^5$, implement `find(x)` **iteratively** using **path halving**:
```java
while (parent[x] != x) {
    parent[x] = parent[parent[x]];
    x = parent[x];
}
```
Path halving achieves the same amortized inverse-Ackermann $O(\alpha(N))$ time bound as full recursive path compression without recursion or a second pass.

---

## Edge Cases

1. **$N = 1$:** Only $1$ vertex; every edge is a self-loop `(1, 1)` and `components` stays `1` on every step.
2. **Self-loops (`U == V`) and duplicate edges:** `find(u) == find(v)` immediately detects that no merge occurs, leaving `components` unchanged.
3. **Already fully connected ($1$ component):** Subsequent edges continue outputting `1`.
4. **Long chains merged in order:** Iterative path halving prevents `StackOverflowError` and keeps tree depth near constant.

---

## Complexity Analysis

- **Time Complexity:** $O(N + M \cdot \alpha(N))$, where $\alpha$ is the inverse Ackermann function ($\alpha(N) \le 4$ for $N \le 2 \times 10^5$).
- **Space Complexity:** $O(N)$ for the `parent[]` and `size[]` arrays.

---

## Dry Run on Sample 1

Input: `N = 5, M = 4`, edges `(1, 2), (3, 4), (2, 3), (1, 4)`.
Initialize `components = 5`, `parent = [0, 1, 2, 3, 4, 5]`, `size = [0, 1, 1, 1, 1, 1]`.

1. Edge `(1, 2)`: `find(1)=1, find(2)=2` (distinct). Merge `2 -> 1`, `size[1]=2`, `components = 4`. Output `4`.
2. Edge `(3, 4)`: `find(3)=3, find(4)=4` (distinct). Merge `4 -> 3`, `size[3]=2`, `components = 3`. Output `3`.
3. Edge `(2, 3)`: `find(2)=1, find(3)=3` (distinct). Merge `3 -> 1`, `size[1]=4`, `components = 2`. Output `2`.
4. Edge `(1, 4)`: `find(1)=1, find(4)=1` (same). No change, `components = 2`. Output `2`.

Final output: `4 3 2 2`.

---

## Code Walk-Through

1. `FastScanner` reads `n` and `m`.
2. Allocate `parent[n + 1]` and `size[n + 1]`, setting `parent[i] = i` and `size[i] = 1`.
3. Set `components = n`.
4. Loop `i = 0 .. m - 1`: read `u`, `v`, call `ru = find(u)`, `rv = find(v)`. If `ru != rv`, attach smaller tree to larger tree and decrement `components`.
5. Print `components` separated by spaces via `PrintWriter` and flush.
