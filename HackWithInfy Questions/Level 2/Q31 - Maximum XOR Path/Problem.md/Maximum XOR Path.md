### Problem: Maximum XOR Path
**Difficulty:** Hard | **Tags:** Trees, Bitwise Trie, XOR

**Problem Statement**
A network is a tree of `N` nodes whose edges carry non-negative integer labels. The signal strength of a path between two nodes is the bitwise XOR of all edge labels along the path. Find the maximum signal strength over all pairs of nodes (a node paired with itself gives `0`).

**Input Format**
* The first line contains an integer `N`.
* The next `N-1` lines each contain three integers `U`, `V`, and `W`.

**Constraints**
* 1 ≤ N ≤ 10^5
* 0 ≤ W < 2^30

**Output Format**
Print one integer, the maximum XOR path value.

**Example**
**Input:**
```text
4
1 2 5
1 3 3
3 4 6
```
**Output:**
```text
6
```
**Explanation:**
The path from 2 to 4 goes 2 -> 1 -> 3 -> 4 with XOR 5 ^ 3 ^ 6 = 0; the path 3 -> 4 gives 6, and 2 -> 3 gives 5 ^ 3 = 6. Maximum is 6.
