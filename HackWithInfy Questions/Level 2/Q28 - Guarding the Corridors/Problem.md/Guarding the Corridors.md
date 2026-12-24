### Problem: Guarding the Corridors
**Difficulty:** Hard | **Tags:** Tree DP, Vertex Cover, Greedy, Trees

**Problem Statement**
A museum's corridors form a tree: `N` rooms connected by `N-1` corridors, with exactly one path between any two rooms. A guard standing in a room can watch every corridor attached to that room. The museum wants every corridor watched by at least one guard while using as few guards as possible. Print the minimum number of guards.

**Input Format**
* The first line contains an integer `N`.
* The next `N-1` lines each contain two integers `U` and `V` describing a corridor.

**Constraints**
* 1 ≤ N ≤ 10^5

**Output Format**
Print one integer, the minimum number of guards.

**Example**
**Input:**
```text
5
1 2
1 3
3 4
3 5
```
**Output:**
```text
2
```
**Explanation:**
Placing guards at rooms 1 and 3 watches every corridor: (1,2), (1,3), (3,4), and (3,5).
