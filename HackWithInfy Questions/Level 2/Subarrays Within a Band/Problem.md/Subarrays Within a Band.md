# Subarrays Within a Band

## Problem Statement

A sensor logs `N` integer changes: $A_1, A_2, \dots, A_N$. A reviewer is interested in every contiguous block of readings whose total lies inside the closed band from `LO` to `HI` (`LO <= sum <= HI`). Blocks are counted separately when their start or end positions differ, even if they contain equal values.

Because values can be negative, ordinary sliding-window tricks do not work. Print the total number of contiguous blocks whose sum is between `LO` and `HI` inclusive.

---

## Input Format

- **Line 1:** Three space-separated integers `N`, `LO`, and `HI`
- **Line 2:** `N` space-separated integers $A_1, A_2, \dots, A_N$

---

## Output Format

- A single integer representing the number of contiguous subarrays with sum in `[LO, HI]`.

---

## Constraints

- $1 \le N \le 10^5$
- $|A_i| \le 10^4$
- $\text{LO} \le \text{HI}$, and $|\text{LO}| \le |\text{HI}| \le 10^9$

---

## Examples

### Example 1
**Input:**
```text
3 -2 2
-2 5 -1
```
**Output:**
```text
3
```
**Explanation:**
Valid contiguous blocks are `[-2]` (sum `-2`), `[-1]` (sum `-1`), and `[-2, 5, -1]` (sum `2`). Total = `3`.

---

### Example 2
**Input:**
```text
1 0 0
0
```
**Output:**
```text
1
```

---

### Example 3
**Input:**
```text
4 3 5
1 2 3 4
```
**Output:**
```text
4
```
**Explanation:**
Valid blocks: `[1, 2]` (3), `[2, 3]` (5), `[3]` (3), and `[4]` (4). Total = `4`.
