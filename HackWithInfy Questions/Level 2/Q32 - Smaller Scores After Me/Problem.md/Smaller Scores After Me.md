### Problem: Smaller Scores After Me
**Difficulty:** Hard | **Tags:** Fenwick Tree, Coordinate Compression, Merge Sort

**Problem Statement**
In a quiz, `N` contestants answered in order and received scores `A1..AN`. For each contestant, the organiser wants to know how many contestants who answered later received a strictly smaller score. Print these `N` counts in order.

**Input Format**
* The first line contains an integer `N`.
* The second line contains `N` space-separated integers `A1..AN`.

**Constraints**
* 1 ≤ N ≤ 2 × 10^5
* -10^9 ≤ Ai ≤ 10^9

**Output Format**
Print `N` space-separated integers, the counts for each contestant.

**Example**
**Input:**
```text
4
5 2 6 1
```
**Output:**
```text
2 1 1 0
```
**Explanation:**
After 5 there are 2 smaller scores (2, 1); after 2 there is 1 smaller (1); after 6 there is 1 smaller (1); after 1 there are 0.
