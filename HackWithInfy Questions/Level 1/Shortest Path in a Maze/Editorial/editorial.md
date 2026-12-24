# Editorial: Shortest Path in a Maze

## Problem Summary

Find the length of the shortest 4-directional path from `(0, 0)` to `(N - 1, M - 1)` in an $N \times M$ unweighted grid where `'0'` is passable and `'1'` is blocked. Output `-1` if `(0, 0)` or `(N - 1, M - 1)` is blocked or if the target is unreachable.

## Brute-Force vs Optimal Approach

### Why DFS / Backtracking Fails

Exploring all paths via DFS or backtracking finds every route between `(0, 0)` and `(N - 1, M - 1)`, taking exponential time in the worst case. Even with pruning, DFS does not explore vertices in increasing order of distance, so the first path found is not guaranteed to be shortest. Moreover, recursive DFS on a $1000 \times 1000$ snake maze can reach depth $\sim 5 \times 10^5$ and cause a `StackOverflowError`.

### Optimal Approach: Iterative Breadth-First Search (BFS)

Because every valid step has unit cost (`1`), **Breadth-First Search (BFS)** starting from `(0, 0)` explores cells in non-decreasing order of distance:
- First all cells at distance `0` (`(0, 0)`),
- Then all reachable cells at distance `1`,
- Then distance `2`, and so on.

The very first time BFS reaches `(N - 1, M - 1)`, the recorded distance is guaranteed to be the shortest path length.

To handle $1000 \times 1000$ grids within strict time and memory limits:
- Flatten `(r, c)` into `idx = r * M + c`.
- Store the grid in a `byte[N * M]` array, the queue in a primitive `int[N * M]` array, and distances in a primitive `int[N * M]` array.
- Mark a cell visited by overwriting `grid[next] = '1'` at the exact moment it is pushed into the queue. This prevents duplicate queue entries and avoids allocating `Pair` objects or `ArrayDeque<int[]>`.

## Edge Cases

- **Start or end blocked**: If `grid[0] == '1'` or `grid[N * M - 1] == '1'`, immediately output `-1` (note: check this *before* checking `N == 1 && M == 1`, so `1 1\n1` outputs `-1`, whereas `1 1\n0` outputs `0`).
- **$1 \times 1$ open grid**: Start equals target and is open, so the answer is `0`.
- **Disconnected target**: Target `(N - 1, M - 1)` is `'0'` but surrounded by `'1'`s or separated by a wall; BFS finishes without reaching `N * M - 1` and returns `-1`.
- **1000 x 1000 snake maze**: A winding corridor of length $\sim 5 \times 10^5$ moves; tests queue capacity and confirms zero recursion stack usage.

## Complexity Analysis

- **Time Complexity:** $O(N \cdot M)$. Each cell is visited and enqueued at most once, examining up to 4 neighbors in $O(1)$ time.
- **Space Complexity:** $O(N \cdot M)$ for `grid` (`byte[NM]`), `queue` (`int[NM]`), and `dist` (`int[NM]`), totaling $\sim 9\text{ MB}$ at $N = M = 1000$.

## Dry Run on Sample 1

Input:
```text
3 3
000
110
000
```

1. `(0, 0)` and `(2, 2)` are both `'0'`. Enqueue `(0, 0)` with `dist = 0`, mark visited.
2. Pop `(0, 0)` (`dist = 0`): neighbor `(0, 1)` is `'0'` -> enqueue with `dist = 1`; `(1, 0)` is `'1'` (blocked).
3. Pop `(0, 1)` (`dist = 1`): neighbor `(0, 2)` is `'0'` -> enqueue with `dist = 2`; `(1, 1)` is `'1'`.
4. Pop `(0, 2)` (`dist = 2`): neighbor `(1, 2)` is `'0'` -> enqueue with `dist = 3`.
5. Pop `(1, 2)` (`dist = 3`): neighbor `(2, 2)` is `'0'` and equals target `(2, 2)`! Return `dist + 1 = 4`.

Output: `4`.

## Code Walk-Through

1. `FastScanner` reads `n`, `m`, and loads all $N$ rows into `byte[] grid = new byte[n * m]`.
2. Checks `if (grid[0] == '1' || grid[target] == '1')` -> prints `-1`; `if (target == 0)` -> prints `0`.
3. Initializes `int[] queue = new int[total]`, `int[] dist = new int[total]`, sets `grid[0] = '1'`, `dist[0] = 0`, and `queue[tail++] = 0`.
4. In the BFS loop (`while (head < tail)`), pops `cur`, computes `(r, c)`, and checks all 4 valid orthogonal neighbors. On discovering `next == target`, sets `ans = dist[cur] + 1` and breaks immediately.
5. Prints `ans` via `PrintWriter`.
