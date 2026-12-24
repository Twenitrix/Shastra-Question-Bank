### Problem: Fair Division into K Teams
**Difficulty:** Hard | **Tags:** Bitmask DP, Partition, Backtracking

**Problem Statement**
A coach has `N` players with skill ratings `A1..AN`. He wants to split all players into exactly `K` non-empty teams (every player on exactly one team) such that all `K` teams have exactly the same total rating. Print `YES` if possible, otherwise `NO`.

**Input Format**
* The first line contains two integers `N` and `K`.
* The second line contains `N` space-separated integers `A1..AN`.

**Constraints**
* 1 ≤ K ≤ N ≤ 16
* 1 ≤ Ai ≤ 10^4

**Output Format**
Print `YES` or `NO`.

**Example**
**Input:**
```text
7 4
4 3 2 3 5 2 1
```
**Output:**
```text
YES
```
**Explanation:**
Total rating is 20, so each of the 4 teams needs rating 5: (5), (1, 4), (2, 3), and (2, 3).
