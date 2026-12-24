### Problem: Cheapest Worker Assignment
**Difficulty:** Hard | **Tags:** Bitmask DP, Hungarian Algorithm, Bipartite Matching

**Problem Statement**
A factory has `N` workers and `N` jobs. Worker `i` charges `cost[i][j]` to do job `j`. Every worker must be given exactly one job and every job must be done by exactly one worker. Print the minimum total cost of such an assignment.

**Input Format**
* The first line contains an integer `N`.
* The next `N` lines each contain `N` integers, representing the matrix `cost`.

**Constraints**
* 1 ≤ N ≤ 16
* 0 ≤ cost[i][j] ≤ 10^6

**Output Format**
Print one integer, the minimum total cost.

**Example**
**Input:**
```text
3
9 2 7
6 4 3
5 8 1
```
**Output:**
```text
9
```
**Explanation:**
Assign worker 0 -> job 1 (cost 2), worker 1 -> job 0 (cost 6), and worker 2 -> job 2 (cost 1) for total cost 2 + 6 + 1 = 9.
