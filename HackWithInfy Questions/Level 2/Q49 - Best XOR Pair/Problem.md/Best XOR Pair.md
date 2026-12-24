### Problem: Best XOR Pair
**Difficulty:** Hard | **Tags:** Bitwise Trie, Bit Manipulation, Greedy

**Problem Statement**
A cryptographer has `N` non-negative integers. She wants to select two numbers from the list (they may be the same value but at different positions) whose bitwise XOR is as large as possible. Print that maximum XOR value.

**Input Format**
* The first line contains an integer `N`.
* The second line contains `N` space-separated non-negative integers `A1..AN`.

**Constraints**
* 2 ≤ N ≤ 2 × 10^5
* 0 ≤ Ai < 2^30

**Output Format**
Print one integer, the maximum pairwise bitwise XOR.

**Example**
**Input:**
```text
6
3 10 5 25 2 8
```
**Output:**
```text
28
```
**Explanation:**
Choosing 5 and 25 gives `5 ^ 25 = 28`, which is the maximum possible.
