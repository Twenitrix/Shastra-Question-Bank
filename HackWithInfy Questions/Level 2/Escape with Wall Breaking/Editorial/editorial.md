# Editorial: Escape with Wall Breaking

## 1. Problem Overview

Given an $N \times M$ grid ($1 \le N, M \le 40$) of `'0'` (empty) and `'1'` (wall) cells, find the minimum 4-directional steps from `(0, 0)` to `(N - 1, M - 1)` breaking at most $K$ walls ($0 \le K \le N \cdot M$), or `-1` if unreachable.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (DFS Backtracking)
- **Idea:** Try all simple paths from `(0, 0)` to `(N - 1, M - 1)` tracking walls broken.
- **Why it fails:** Exponential number of paths in a $40 \times 40$ grid causes immediate TLE, and unweighted shortest paths should use BFS rather than DFS.

### Approach 2: Better — Standard 3D State BFS ($\mathcal{O}(N \cdot M \cdot \min(K, N + M))$)
- **Idea:** Run BFS over state `(r, c, rem)` where `rem` is remaining wall breaks, marking `visited[r][c][rem] = true`.
- **Shortcut:** Any shortest Manhattan path has length `N + M - 2`, passing through at most `N + M - 3` intermediate cells (since start and end are `'0'`). So whenever `K >= N + M - 3`, the answer is immediately `N + M - 2`! Thus effective `K` is bounded by `N + M <= 80`.

### Approach 3: Dominant-State Pruned BFS (`bestRem[r][c]`, Optimal)
- **Key Observation:** Suppose BFS reaches cell `(r, c)` at distance `d1` with `rem1` wall breaks remaining, and later visits `(r, c)` again at distance `d2 >= d1` with `rem2` wall breaks remaining.
  - If `rem2 <= rem1`, the later arrival is strictly dominated (neither faster nor carrying more breaks) and can be **pruned immediately**!
- Tracking only a single `int[N][M]` array `bestRem` (initialized to `-1`) avoids allocating a 3D `visited` table and drastically prunes redundant queue entries in practice!

---

## 3. Algorithm

1. If `N == 1 && M == 1`, return `0`.
2. If `K >= N + M - 3`, return `N + M - 2`.
3. Initialize `int[][] bestRem = new int[N][M]` filled with `-1`; set `bestRem[0][0] = K`.
4. Maintain an `ArrayDeque` / primitive circular queue storing packed state `(r, c, rem)` and run level-by-level BFS:
   - At each step (`steps++`), explore all 4 neighbors `(nr, nc)`:
     - If `nr == N - 1 && nc == M - 1`, return `steps`.
     - Compute `nRem = rem - (grid[nr][nc] == '1' ? 1 : 0)`.
     - If `nRem >= 0 && nRem > bestRem[nr][nc]`:
       - Set `bestRem[nr][nc] = nRem` and enqueue `(nr, nc, nRem)`.
5. If queue empties without reaching `(N - 1, M - 1)`, return `-1`.

---

## 4. Dry Run (`Example 1: 5x3, K = 1`)

- Manhattan shortcut check: `K = 1 < 5 + 3 - 3 = 5` $\implies$ run BFS.
- Step `0`: `(0,0, rem=1)`.
- Step `1`: `(0,1, rem=1)`, `(1,0, rem=0)` (wall broken!).
- Step `2..6`: Path through `(1,0, rem=0) -> (2,0, rem=0) -> (3,0, rem=0) -> (4,0, rem=0) -> (4,1, rem=0)` reaches `(4,2)` at **Step `6`**, returning `6`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N \cdot M \cdot \min(K, N + M))$ worst case ($\le 40 \times 40 \times 80 \approx 1.28 \times 10^5$ states; typically much fewer with `bestRem` pruning).
- **Space Complexity:** $\mathcal{O}(N \cdot M)$ for `bestRem` + BFS queue bounded by active state horizon.

---

## 6. Edge Cases

1. **`1 x 1` Maze (`0`):** Already at destination $\implies$ `0`.
2. **`K = 0` Blocked Maze:** Standard unweighted BFS unable to cross `'1'` cells $\implies$ `-1`.
3. **`K >= N + M - 3` (`K = N * M`):** Shortcut returns `N + M - 2` in $\mathcal{O}(1)$ time without allocating BFS arrays.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};

    public int shortestPath(char[][] grid, int k) {
        int n = grid.length;
        int m = grid[0].length;
        if (n == 1 && m == 1) {
            return 0;
        }
        if (k >= n + m - 3) {
            return n + m - 2;
        }

        int[][] bestRem = new int[n][m];
        for (int[] row : bestRem) {
            Arrays.fill(row, -1);
        }
        bestRem[0][0] = k;

        int cap = n * m * (k + 2);
        int[] queue = new int[cap];
        int head = 0, tail = 0;
        queue[tail++] = (k << 12); // r=0, c=0

        int steps = 0;
        while (head < tail) {
            int levelEnd = tail;
            steps++;
            while (head < levelEnd) {
                int state = queue[head++];
                int rem = state >> 12;
                int r = (state >> 6) & 63;
                int c = state & 63;

                for (int d = 0; d < 4; d++) {
                    int nr = r + DR[d];
                    int nc = c + DC[d];
                    if (nr < 0 || nr >= n || nc < 0 || nc >= m) continue;
                    if (nr == n - 1 && nc == m - 1) return steps;

                    int nRem = rem - (grid[nr][nc] == '1' ? 1 : 0);
                    if (nRem >= 0 && nRem > bestRem[nr][nc]) {
                        bestRem[nr][nc] = nRem;
                        queue[tail++] = (nRem << 12) | (nr << 6) | nc;
                    }
                }
            }
        }

        return -1;
    }
}
```
