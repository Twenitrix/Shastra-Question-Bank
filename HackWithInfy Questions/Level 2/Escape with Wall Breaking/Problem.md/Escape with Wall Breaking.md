# Escape with Wall Breaking

## Problem Statement

A robot starts in the top-left cell `(0, 0)` of an `N` by `M` maze and must reach the bottom-right cell `(N - 1, M - 1)`. Each cell is either `'0'` (free) or `'1'` (wall).

The robot moves one step up, down, left, or right per move. It carries a special tool that can break **at most `K` walls** in total; stepping into a `'1'` cell destroys that wall permanently along the robot's path and consumes one use of the tool. Both the starting cell `(0, 0)` and destination cell `(N - 1, M - 1)` are guaranteed to be `'0'` (free).

Print the **minimum number of moves** needed to reach `(N - 1, M - 1)`, or `-1` if it is impossible.

---

## Input Format

- **Line 1:** Three space-separated integers `N`, `M`, and `K`
- **Next `N` lines:** Each line is a string of `M` characters consisting of `'0'` and `'1'`

---

## Output Format

- A single integer representing the minimum number of moves, or `-1` if unreachable.

---

## Constraints

- $1 \le N, M \le 40$
- $0 \le K \le N \cdot M$
- `grid[0][0] == '0'` and `grid[N - 1][M - 1] == '0'`

---

## Examples

### Example 1
**Input:**
```text
5 3 1
000
110
000
011
000
```
**Output:**
```text
6
```
**Explanation:**
Without breaking a wall, the shortest detour takes `10` steps. Breaking the single wall at `(1, 0)` allows taking `Down -> Down -> Down -> Down -> Right -> Right`, reaching `(4, 2)` in `6` moves.

---

### Example 2
**Input:**
```text
3 3 0
010
010
010
```
**Output:**
```text
-1
```

---

### Example 3
**Input:**
```text
1 1 0
0
```
**Output:**
```text
0
```
