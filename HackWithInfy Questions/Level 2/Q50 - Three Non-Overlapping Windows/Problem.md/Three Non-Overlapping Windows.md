### Problem: Three Non-Overlapping Windows
**Difficulty:** Hard | **Tags:** Prefix Sums, Sliding Window, Dynamic Programming

**Problem Statement**
A farmer has `N` plots in a row, with crop yields `A1..AN`. She wants to pick exactly three groups of `K` consecutive plots each, such that no plot belongs to more than one group, to maximise the total yield of the plots chosen. It is guaranteed that `N >= 3*K`. Print the maximum total yield.

**Input Format**
* The first line contains two integers `N` and `K`.
* The second line contains `N` space-separated integers `A1..AN`.

**Constraints**
* 3 ≤ N ≤ 2 × 10^5
* 1 ≤ K
* 3K ≤ N
* 1 ≤ Ai ≤ 10^4

**Output Format**
Print one integer, the maximum total yield of three non-overlapping windows of length `K`.

**Example**
**Input:**
```text
8 2
1 2 1 2 6 7 5 1
```
**Output:**
```text
23
```
**Explanation:**
Choosing windows `[1, 2]`, `[2, 6]`, and `[7, 5]` (indices 0..1, 3..4, 5..6) yields `3 + 8 + 12 = 23`.
