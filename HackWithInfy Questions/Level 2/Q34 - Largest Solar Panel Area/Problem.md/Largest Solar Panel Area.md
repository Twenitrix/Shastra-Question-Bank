### Problem: Largest Solar Panel Area
**Difficulty:** Hard | **Tags:** Stack, Monotonic Stack, Matrix, Dynamic Programming

**Problem Statement**
A roof is modelled as an `N` by `M` grid where `'1'` means a usable cell and `'0'` means an obstacle. An engineer wants to install one rectangular solar panel that covers only usable cells, aligned with the grid. Print the largest possible area (number of cells) of such a rectangle, or `0` if no usable cell exists.

**Input Format**
* The first line contains two integers `N` and `M`.
* The next `N` lines each contain a string of `M` characters (`'0'` or `'1'`).

**Constraints**
* 1 ≤ N, M ≤ 1000

**Output Format**
Print one integer, the largest area of a usable rectangle.

**Example**
**Input:**
```text
4 5
10100
10111
11111
10010
```
**Output:**
```text
6
```
**Explanation:**
The largest all-`'1'` rectangle covers rows 1..2 and columns 2..4 (0-indexed), with height 2 and width 3, giving area 6.
