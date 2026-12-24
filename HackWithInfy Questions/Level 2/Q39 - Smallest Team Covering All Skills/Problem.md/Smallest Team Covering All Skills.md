### Problem: Smallest Team Covering All Skills
**Difficulty:** Hard | **Tags:** Bitmask DP, Dynamic Programming, Set Cover

**Problem Statement**
A project needs `S` distinct skills numbered `1` to `S`. There are `N` candidates and candidate `i` knows a given list of skills. The manager wants to hire the smallest team such that every one of the `S` skills is known by at least one team member. Print the size of the smallest team, or `-1` if the skills cannot all be covered even by hiring everyone.

**Input Format**
* The first line contains two integers `S` and `N`.
* The next `N` lines each start with an integer `M`, followed by `M` distinct skill numbers (`1 <= skill <= S`).

**Constraints**
* 1 ≤ S ≤ 16
* 1 ≤ N ≤ 60

**Output Format**
Print one integer, the minimum team size or `-1`.

**Example**
**Input:**
```text
4 4
2 1 2
2 2 3
2 3 4
2 4 1
```
**Output:**
```text
2
```
**Explanation:**
Candidates 1 (skills 1, 2) and 3 (skills 3, 4) together cover all 4 skills.
