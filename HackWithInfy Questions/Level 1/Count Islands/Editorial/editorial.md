# Editorial: Count Islands

## Problem Summary

Given an $N \times M$ binary character grid (`'1'` for land, `'0'` for water), count the number of connected components of `'1'` cells under 4-directional (orthogonal) adjacency.

## Brute-Force vs Optimal Approach

### Why Naive Union / Repeated Scanning Falls Short

One naive idea is to repeatedly scan the grid or compare every pair of land cells to check reachability. Pairwise reachability checks take $O((NM)^2)$ time, which is impossible when $N, M = 1000$ ($NM = 10^6$).

Another common pitfall is **recursive DFS**:
While recursive DFS is $O(NM)$ in time, a single snake-like or spiral island on a $1000 \times 1000$ grid can have a path length of up to $5 \times 10^5$–$10^6$ cells. That exceeds the default JVM call stack limit and causes a `StackOverflowError`.

### Optimal Approach: Iterative BFS (or Iterative DFS) with Primitive Arrays

We iterate through every cell $(r, c)$ of the grid:
1. If cell $(r, c)$ is `'0'` (water or already visited), skip it.
2. If cell $(r, c)$ is `'1'` (unvisited land), increment `islands` by `1` and run an **iterative Breadth-First Search (BFS)** starting from $(r, c)$ to mark the entire connected island as visited (`'0'`).

To eliminate object allocation overhead and stack overflow risk:
- Flatten the 2D grid into a 1D array `byte[N * M]` where cell $(r, c)$ is at index `r * M + c`.
- Use a single pre-allocated primitive `int[] queue = new int[N * M]` storing encoded coordinates `r * M + c`.
- Mark each neighbor as visited (`grid[next] = '0'`) **immediately when pushing it into the queue**, guaranteeing that each cell is enqueued at most once.

## Edge Cases

- **All water (`0` islands)**: Every cell is `'0'`, so the outer loop never triggers BFS and outputs `0`.
- **All land (`1` island)**: The first cell `(0,0)` triggers one BFS covering all $N \times M$ cells; the remaining loop iterations skip everything and output `1`.
- **Checkerboard pattern**: Alternates `'1'` and `'0'` so no two `'1'`s are orthogonally adjacent; yields $\lceil NM / 2 \rceil$ single-cell islands.
- **1000 x 1000 spiral / snake island**: A single winding island of $\sim 5 \times 10^5$ cells; iterative BFS with primitive `int[]` queue handles this in tens of milliseconds with zero recursion stack usage.
- **$1 \times 1000$ or $1000 \times 1$ strips**: Tests boundary checks `r == 0`, `r == N - 1`, `c == 0`, `c == M - 1`.

## Complexity Analysis

- **Time Complexity:** $O(N \cdot M)$. Each cell is inspected a constant number of times in the outer loop and enqueued/dequeued at most once during BFS, checking at most 4 neighbors.
- **Space Complexity:** $O(N \cdot M)$ for the flattened `byte[N * M]` grid and the `int[N * M]` BFS queue (around $5\text{ MB}$ total at $N = M = 1000$).

## Dry Run on Sample 1

Input:
```text
4 5
11000
11000
00100
00011
```

1. Start at `(0, 0) == '1'`: `islands = 1`. Enqueue `0` (`(0,0)`), mark `'0'`.
   - Pop `(0,0)` -> visits `(0,1)` and `(1,0)`, marks both `'0'`, enqueues them.
   - Pop `(0,1)` -> visits `(1,1)`, marks `'0'`, enqueues it.
   - Pop `(1,0)` and `(1,1)` -> no remaining `'1'` neighbors. Queue empties.
2. Scan continues past `(0,1)..(2,1)` (all `'0'`).
3. At `(2, 2) == '1'`: `islands = 2`. Enqueue `(2,2)`, mark `'0'`. No orthogonal `'1'` neighbors; queue empties.
4. Scan reaches `(3, 3) == '1'`: `islands = 3`. Enqueue `(3,3)`, mark `'0'`.
   - Pop `(3,3)` -> visits `(3,4)`, marks `'0'`, enqueues it.
   - Pop `(3,4)` -> queue empties.
5. Scan finishes. Output: `3`.

## Code Walk-Through

1. `FastScanner` reads `n` and `m`, then populates `byte[] grid = new byte[n * m]` row by row, skipping any whitespace between lines.
2. A single `int[] queue = new int[n * m]` is allocated once and reused across all BFS calls by resetting `head = 0` and `tail = 0`.
3. For each `start = 0 .. n * m - 1`:
   - If `grid[start] != '1'`, continue.
   - Increment `islands`, set `grid[start] = '0'`, and push `start` into `queue`.
   - While `head < tail`: pop `cur`, extract `r = cur / m` and `c = cur % m`, check up/down/left/right within bounds, and for any `'1'` neighbor, mark `'0'` and append to `queue`.
4. Print `islands`.
