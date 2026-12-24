# Longest Uphill Route

## Problem Statement

A drone surveys an `N` by `M` terrain grid where each cell has an integer altitude. From any cell, it may fly to an adjacent cell (up, down, left, or right) **only if** the new cell's altitude is **strictly higher** than the current cell's altitude.

The drone may start at any cell. Find the largest number of cells it can visit in a single flight, counting the starting cell.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `M`
- **Next `N` lines:** `M` space-separated integers representing the grid altitudes

---

## Output Format

- A single integer representing the maximum number of cells in a strictly increasing path.

---

## Constraints

- $1 \le N, M \le 1000$
- $0 \le \text{altitude} \le 10^9$

---

## Examples

### Example 1
**Input:**
```text
3 3
9 9 4
6 6 8
2 1 1
```
**Output:**
```text
4
```
**Explanation:**
The longest strictly increasing path is `[1, 2, 6, 9]`, visiting `4` cells (`(2,1) -> (2,0) -> (1,0) -> (0,0)`).

---

### Example 2
**Input:**
```text
1 1
5
```
**Output:**
```text
1
```

---

### Example 3
**Input:**
```text
2 2
3 3
3 3
```
**Output:**
```text
1
```
**Explanation:**
All neighboring cells have equal altitude (`3`), so no strictly higher step can be taken.
