### Problem: Total Travel Distance from Each Village
**Difficulty:** Hard | **Tags:** Tree DP, Rerooting, Trees, BFS

**Problem Statement**
A kingdom has `N` villages connected by `N-1` roads of equal length forming a tree. For every village, the king wants to know the sum of the distances (in roads) from that village to all other villages. Print these `N` values in order of village number. Running a separate search from each village is too slow for the largest inputs.

**Input Format**
* The first line contains an integer `N`.
* The next `N-1` lines each contain two integers `U` and `V`.

**Constraints**
* 1 ≤ N ≤ 2 × 10^5

**Output Format**
Print `N` space-separated integers, where the `i`-th integer is the sum of distances from village `i` to all other villages.

**Example**
**Input:**
```text
6
1 2
2 3
3 4
3 5
3 6
```
**Output:**
```text
12 8 6 10 10 10
```
**Explanation:**
From village 3, villages 2, 4, 5, 6 are at distance 1 and village 1 is at distance 2, giving 1+1+1+1+2 = 6.
