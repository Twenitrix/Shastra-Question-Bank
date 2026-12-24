### Problem: Maximum Water Flow
**Difficulty:** Hard | **Tags:** Max Flow, Graph, Dinic's Algorithm

**Problem Statement**
A city's water network has `N` junctions and `M` directed pipes `U -> V`, each able to carry at most `C` litres per second. Water is pumped into junction `1` (the source) and must be delivered to junction `N` (the sink). Water cannot be stored at junctions: whatever enters a junction other than `1` and `N` must leave it. Print the largest possible flow in litres per second from junction `1` to junction `N`.

**Input Format**
* The first line contains two integers `N` and `M`.
* The next `M` lines each contain three integers `U`, `V`, and `C`.

**Constraints**
* 2 ≤ N ≤ 500
* 0 ≤ M ≤ 5000
* 1 ≤ C ≤ 10^9

**Output Format**
Print one integer, the maximum flow from junction `1` to junction `N`.

**Example**
**Input:**
```text
4 5
1 2 3
1 3 2
2 3 1
2 4 2
3 4 3
```
**Output:**
```text
5
```
**Explanation:**
Route 2 litres along 1 -> 2 -> 4, 1 litre along 1 -> 2 -> 3 -> 4, and 2 litres along 1 -> 3 -> 4 for a total of 5 litres per second.
