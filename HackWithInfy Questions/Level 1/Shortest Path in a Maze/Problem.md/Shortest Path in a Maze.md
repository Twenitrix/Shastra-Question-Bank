# Shortest Path in a Maze

## Story

An autonomous warehouse rover starts at the top-left loading dock `(0, 0)` of an $N \times M$ floor grid and must reach the bottom-right dispatch bay `(N - 1, M - 1)`. Each cell in the grid is either open floor (`'0'`) or blocked by a storage rack (`'1'`).

In a single move, the rover can drive one cell up, down, left, or right, provided the destination cell lies inside the grid and is open floor (`'0'`). It cannot pass through blocked cells (`'1'`) or move diagonally.

Determine the minimum number of moves required for the rover to travel from `(0, 0)` to `(N - 1, M - 1)`. If the starting cell is blocked, the target cell is blocked, or no valid path exists, print `-1`.

## Input Format

- The first line contains two space-separated integers $N$ and $M$ — the dimensions of the maze.
- The next $N$ lines each contain a string of $M$ characters, where `'0'` represents a free cell and `'1'` represents a blocked cell.

## Output Format

Print a single integer — the minimum number of moves to reach `(N - 1, M - 1)` from `(0, 0)`, or `-1` if it is impossible.

## Constraints

- $1 \le N, M \le 1000$
- Each grid cell is either `'0'` or `'1'`.

## Sample Test Cases

### Sample 1

**Input**
```text
3 3
000
110
000
```

**Output**
```text
4
```

**Explanation**
One shortest path from `(0, 0)` to `(2, 2)` is:
`(0, 0) -> (0, 1) -> (0, 2) -> (1, 2) -> (2, 2)`
This takes `4` moves. Any other valid path is at least as long.

### Sample 2

**Input**
```text
2 2
01
10
```

**Output**
```text
-1
```

**Explanation**
From `(0, 0)`, both adjacent cells `(0, 1)` and `(1, 0)` are blocked (`'1'`). Because diagonal movement is not allowed, `(1, 1)` cannot be reached, so the answer is `-1`.

### Sample 3

**Input**
```text
1 1
0
```

**Output**
```text
0
```

**Explanation**
The start cell `(0, 0)` is free (`'0'`) and is already the target cell `(0, 0)`, so `0` moves are needed.
