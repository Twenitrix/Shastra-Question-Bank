### Problem: Egg Drop Experiment
**Difficulty:** Hard | **Tags:** Dynamic Programming, Binary Search, Math

**Problem Statement**
A researcher has `K` identical eggs and a building with `N` floors. There is an unknown critical floor `F` (`0` to `N`): an egg dropped from a floor at or below `F` survives (and can be reused), and from above `F` it breaks (and is gone). She wants to find `F` with certainty. Print the minimum number of drops needed in the worst case.

**Input Format**
* A single line containing two integers `K` and `N`.

**Constraints**
* 1 ≤ K ≤ 100
* 1 ≤ N ≤ 10^9

**Output Format**
Print one integer, the minimum worst-case number of drops.

**Example**
**Input:**
```text
3 14
```
**Output:**
```text
4
```
**Explanation:**
With 3 eggs and 4 drops, up to 14 floors can be tested with certainty.
