# Count Islands

## Story

A maritime cartography drone scans an archipelago represented as a rectangular satellite grid of size $N \times M$. Every cell in the grid is either land (`'1'`) or open water (`'0'`).

Two land cells belong to the same island if you can walk from one to the other by stepping horizontally or vertically (up, down, left, or right) onto adjacent land cells. Diagonal touches do not connect land cells into a single island.

Given the satellite grid, count the total number of distinct islands in the archipelago.

## Input Format

- The first line contains two space-separated integers $N$ and $M$ — the number of rows and columns in the grid.
- The next $N$ lines each contain a string of $M$ characters, where each character is either `'0'` (water) or `'1'` (land).

## Output Format

Print a single integer — the total number of islands in the grid.

## Constraints

- $1 \le N, M \le 1000$
- Each grid cell is either `'0'` or `'1'`.

## Sample Test Cases

### Sample 1

**Input**
```text
4 5
11000
11000
00100
00011
```

**Output**
```text
3
```

**Explanation**
- Island 1 occupies the top-left $2 \times 2$ block: `(0,0), (0,1), (1,0), (1,1)`.
- Island 2 is the single isolated cell at `(2,2)`.
- Island 3 occupies `(3,3)` and `(3,4)`.

Notice that `(2,2)` and `(3,3)` only touch diagonally, so they belong to separate islands. In total, there are `3` islands.

### Sample 2

**Input**
```text
2 2
00
00
```

**Output**
```text
0
```

**Explanation**
All cells are water (`'0'`), so there are `0` islands.

### Sample 3

**Input**
```text
1 1
1
```

**Output**
```text
1
```

**Explanation**
The single cell `(0,0)` is land (`'1'`), forming `1` island.
