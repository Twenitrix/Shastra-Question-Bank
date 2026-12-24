### Problem: Exactly K Different Values
**Difficulty:** Hard | **Tags:** Sliding Window, Two Pointers, Hash Table

**Problem Statement**
A DNA researcher stores `N` numeric codes. She wants to count the contiguous segments that contain exactly `K` different code values (a code repeated in a segment is counted once). Two segments are different if their start or end positions differ. Print the count.

**Input Format**
* The first line contains two integers `N` and `K`.
* The second line contains `N` space-separated integers `A1..AN`.

**Constraints**
* 1 ≤ K ≤ N ≤ 2 × 10^5
* 1 ≤ Ai ≤ N

**Output Format**
Print one integer, the number of subarrays with exactly `K` distinct values.

**Example**
**Input:**
```text
5 2
1 2 1 2 3
```
**Output:**
```text
7
```
**Explanation:**
The 7 contiguous segments with exactly 2 distinct values are `[1,2]`, `[2,1]`, `[1,2]`, `[2,3]`, `[1,2,1]`, `[2,1,2]`, and `[1,2,1,2]`.
