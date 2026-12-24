### Problem: Lucky Digit Sums
**Difficulty:** Hard | **Tags:** Digit DP, Math, Number Theory

**Problem Statement**
A lottery calls a ticket number lucky if the sum of its decimal digits is divisible by `K`. Tickets are numbered from `1` to `N`. Count how many tickets are lucky.

**Input Format**
* A single line containing two integers `N` and `K`.

**Constraints**
* 1 ≤ N ≤ 10^18
* 1 ≤ K ≤ 100

**Output Format**
Print one integer, the number of lucky tickets from `1` to `N`.

**Example**
**Input:**
```text
20 3
```
**Output:**
```text
6
```
**Explanation:**
From 1 to 20, numbers with digit sum divisible by 3 are 3, 6, 9, 12, 15, and 18 (6 numbers).
