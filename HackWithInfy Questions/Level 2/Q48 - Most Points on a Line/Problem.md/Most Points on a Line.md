### Problem: Most Points on a Line
**Difficulty:** Hard | **Tags:** Geometry, Math, GCD, Sorting

**Problem Statement**
A surveyor marks `N` distinct points on a flat field with integer coordinates. She wants to lay a single straight rope so that it passes through as many marked points as possible. Print the maximum number of points that can lie on one straight line.

**Input Format**
* The first line contains an integer `N`.
* The next `N` lines each contain two integers `X` and `Y`.

**Constraints**
* 1 ≤ N ≤ 3000
* -10^4 ≤ X, Y ≤ 10^4

**Output Format**
Print one integer, the maximum number of collinear points.

**Example**
**Input:**
```text
6
1 1
3 2
5 3
4 1
2 3
1 4
```
**Output:**
```text
4
```
**Explanation:**
The points `(1, 4), (2, 3), (3, 2), (4, 1)` all lie on the line `x + y = 5`.
