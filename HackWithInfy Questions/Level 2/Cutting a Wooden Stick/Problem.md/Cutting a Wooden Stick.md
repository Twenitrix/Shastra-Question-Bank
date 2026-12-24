# Cutting a Wooden Stick

## Problem Statement

A carpenter has a wooden stick of length `L` and must make cuts at `N` given positions $C_1, C_2, \dots, C_N$ (measured from the left end). Each cut is made on one piece at a time, and the cost of a cut equals the current length of the piece being cut.

The carpenter may choose the **order** of the cuts freely. Print the **minimum possible total cost** of making all `N` cuts.

---

## Input Format

- **Line 1:** Two space-separated integers `L` and `N`
- **Line 2:** `N` space-separated distinct integers $C_1, C_2, \dots, C_N$

---

## Output Format

- A single integer representing the minimum possible total cutting cost.

---

## Constraints

- $2 \le L \le 10^6$
- $1 \le N \le 100$
- $0 < C_i < L$, and all $C_i$ are distinct (not necessarily sorted in the input).

---

## Examples

### Example 1
**Input:**
```text
7 4
1 3 4 5
```
**Output:**
```text
16
```
**Explanation:**
Order of cuts: `3 -> 1 -> 5 -> 4`.
- Cut `[0, 7]` at `3` (cost `7`), giving `[0, 3]` and `[3, 7]`.
- Cut `[0, 3]` at `1` (cost `3`).
- Cut `[3, 7]` at `5` (cost `4`), giving `[3, 5]` and `[5, 7]`.
- Cut `[3, 5]` at `4` (cost `2`).
Total cost = $7 + 3 + 4 + 2 = 16$.

---

### Example 2
**Input:**
```text
9 3
5 6 1
```
**Output:**
```text
18
```

---

### Example 3
**Input:**
```text
5 1
2
```
**Output:**
```text
5
```
