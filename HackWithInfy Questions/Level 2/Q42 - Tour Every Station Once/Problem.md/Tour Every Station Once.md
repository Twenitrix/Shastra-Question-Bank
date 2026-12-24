### Problem: Tour Every Station Once
**Difficulty:** Hard | **Tags:** Bitmask DP, Hamiltonian Path, Directed Graphs

**Problem Statement**
A railway has `N` stations and `M` directed tracks `U -> V` (no track is listed twice). A tourist wants to start at any station and visit every station exactly once by following tracks. Count the number of different orders in which this can be done (each order is a sequence of all `N` stations where consecutive stations are joined by a track). Print the count modulo `1000000007`.

**Input Format**
* The first line contains two integers `N` and `M`.
* The next `M` lines each contain two integers `U` and `V`.

**Constraints**
* 1 ≤ N ≤ 16
* 0 ≤ M ≤ N × (N - 1)

**Output Format**
Print one integer, the number of Hamiltonian paths modulo `1000000007`.

**Example**
**Input:**
```text
3 3
1 2
2 3
1 3
```
**Output:**
```text
1
```
**Explanation:**
Only the order 1 -> 2 -> 3 visits all 3 stations along directed tracks.
