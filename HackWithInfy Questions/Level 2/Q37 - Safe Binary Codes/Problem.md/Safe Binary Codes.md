### Problem: Safe Binary Codes
**Difficulty:** Hard | **Tags:** Matrix Exponentiation, Dynamic Programming, Combinatorics

**Problem Statement**
A lock accepts codes that are binary strings of length `N`. For safety, a code must not contain `K` or more consecutive `1`s anywhere. Count how many valid codes of length `N` exist, modulo `1000000007`.

**Input Format**
* A single line containing two integers `N` and `K`.

**Constraints**
* 1 ≤ N ≤ 10^18
* 1 ≤ K ≤ 50

**Output Format**
Print one integer, the count of valid codes modulo `1000000007`.

**Example**
**Input:**
```text
3 2
```
**Output:**
```text
5
```
**Explanation:**
Valid binary strings of length 3 without 2 consecutive 1s are 000, 001, 010, 100, and 101 (5 in total).
