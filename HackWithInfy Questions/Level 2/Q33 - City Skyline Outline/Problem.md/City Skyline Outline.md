### Problem: City Skyline Outline
**Difficulty:** Hard | **Tags:** Sweep Line, Heap, TreeMap, Geometry

**Problem Statement**
A city has `N` rectangular buildings, all standing on the same flat ground. Building `i` spans the horizontal range from `Li` to `Ri` (the right end is exclusive for height purposes) and has height `Hi`. Looking from far away, the outline of the combined buildings is described by key points: positions where the outline height changes, given as `(x, new height)`. The outline starts at height `0`, and after the last building it returns to `0`. Buildings that touch or overlap merge into one outline. Print the number of key points followed by the key points from left to right.

**Input Format**
* The first line contains an integer `N`.
* The next `N` lines each contain three integers `L`, `R`, and `H`.

**Constraints**
* 1 ≤ N ≤ 10^4
* 0 ≤ Li < Ri ≤ 10^9
* 1 ≤ Hi ≤ 10^9

**Output Format**
Print the count of key points on the first line, followed by one key point `x h` per line.

**Example**
**Input:**
```text
5
2 9 10
3 7 15
5 12 12
15 20 10
19 24 8
```
**Output:**
```text
7
2 10
3 15
7 12
12 0
15 10
20 8
24 0
```
