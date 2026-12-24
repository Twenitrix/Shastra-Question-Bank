# How Many Longest Climbs

## Problem Statement

A hiker's trail has `N` checkpoints with altitudes $A_1, A_2, \dots, A_N$ in the order visited. A climb is a subsequence of checkpoints (in visiting order, not necessarily adjacent) with **strictly increasing** altitude.

The hiker already knows the maximum possible length of a climb, but now wants to know in how many different ways such a **longest climb** can be chosen. Two climbs are different if they use different sets of checkpoint positions.

Print the count modulo `1000000007` ($10^9 + 7$).

---

## Input Format

- **Line 1:** Integer `N`
- **Line 2:** `N` space-separated integers $A_1, A_2, \dots, A_N$

---

## Output Format

- A single integer representing the number of longest strictly increasing subsequences modulo `1000000007`.

---

## Constraints

- $1 \le N \le 5 \times 10^4$
- $1 \le A_i \le 10^9$

---

## Examples

### Example 1
**Input:**
```text
5
1 3 5 4 7
```
**Output:**
```text
2
```
**Explanation:**
The maximum climb length is `4`. There are two longest climbs: `[1, 3, 5, 7]` and `[1, 3, 4, 7]`.

---

### Example 2
**Input:**
```text
5
2 2 2 2 2
```
**Output:**
```text
5
```
**Explanation:**
Because altitudes must be strictly increasing, the longest climb has length `1`, and any of the `5` positions can be chosen.

---

### Example 3
**Input:**
```text
1
9
```
**Output:**
```text
1
```
