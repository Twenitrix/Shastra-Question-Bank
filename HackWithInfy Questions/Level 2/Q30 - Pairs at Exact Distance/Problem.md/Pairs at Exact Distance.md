### Problem: Pairs at Exact Distance
**Difficulty:** Hard | **Tags:** Trees, Centroid Decomposition, Tree DP

**Problem Statement**
In a tree of `N` cities connected by `N-1` equal-length roads, count the unordered pairs of different cities whose shortest distance is exactly `K` roads. The pair `(A, B)` is the same as `(B, A)`.

**Input Format**
* The first line contains two integers `N` and `K`.
* The next `N-1` lines each contain two integers `U` and `V`.

**Constraints**
* 1 ≤ N ≤ 5 × 10^4
* 1 ≤ K ≤ 500

**Output Format**
Print one integer, the number of unordered pairs at distance `K`.

**Example**
**Input:**
```text
5 2
1 2
1 3
2 4
2 5
```
**Output:**
```text
4
```
**Explanation:**
The pairs at distance 2 are (1,4), (1,5), (2,3), and (4,5).
