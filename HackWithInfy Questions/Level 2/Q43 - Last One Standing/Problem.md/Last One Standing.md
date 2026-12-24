### Problem: Last One Standing
**Difficulty:** Hard | **Tags:** Math, Josephus Problem, Recursion

**Problem Statement**
`N` people stand in a circle numbered `1` to `N` clockwise. Starting from person `1` and counting that person as `1`, every `K`-th person is removed, and counting resumes from the next person still in the circle. This continues until one person remains. Print that person's number. `N` can be very large, so a simple simulation is too slow.

**Input Format**
* A single line containing two integers `N` and `K`.

**Constraints**
* 1 ≤ N ≤ 10^18
* 1 ≤ K ≤ 10^5

**Output Format**
Print one integer, the number of the last person remaining (`1` to `N`).

**Example**
**Input:**
```text
7 3
```
**Output:**
```text
4
```
**Explanation:**
Removal order for N=7, K=3 is 3, 6, 2, 7, 5, 1, leaving person 4.
