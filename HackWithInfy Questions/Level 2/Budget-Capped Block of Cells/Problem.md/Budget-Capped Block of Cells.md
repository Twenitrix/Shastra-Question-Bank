# Budget-Capped Block of Cells

## Problem Statement

A city is divided into an `N` by `M` grid of plots, where each plot has an integer profit value that may be negative. An investor may buy any non-empty rectangular block of plots (containing at least one plot), subject to a regulator limit requiring that the total profit of the block must **not exceed** `K`.

Among all allowed rectangular blocks with total profit $\le K$, find and print the **largest** total profit achievable. It is guaranteed that at least one valid rectangle exists.

---

## Input Format

- **Line 1:** Three space-separated integers `N`, `M`, and `K`
- **Next `N` lines:** `M` space-separated integers representing the grid values

---

## Output Format

- A single integer representing the largest rectangular submatrix sum that is $\le K$.

---

## Constraints

- $1 \le N, M \le 100$
- $|\text{value}| \le 10^4$
- $|K| \le 10^9$
- It is guaranteed that at least one rectangular block has sum $\le K$.

---

## Examples

### Example 1
**Input:**
```text
2 3 2
1 0 1
-2 3 2
```
**Output:**
```text
2
```
**Explanation:**
The top-left $2 \times 2$ rectangle `[[1, 0], [-2, 3]]` sums to $1 + 0 - 2 + 3 = 2 \le 2$ (and `[2]` at row 1, col 2 also sums to `2`).

---

### Example 2
**Input:**
```text
2 2 -1
-5 2
3 -4
```
**Output:**
```text
-1
```
**Explanation:**
The bottom row `[3, -4]` sums to $3 + (-4) = -1 \le -1$, which is the maximum sum not exceeding `-1`.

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
