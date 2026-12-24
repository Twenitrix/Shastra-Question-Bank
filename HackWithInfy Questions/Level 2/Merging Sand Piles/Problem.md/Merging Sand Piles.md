# Merging Sand Piles

## Problem Statement

A construction crew has `N` sand piles arranged in a row with weights $A_1, A_2, \dots, A_N$.

In one operation, they merge two **adjacent** piles into a single pile. The cost of the operation is the sum of the two merged piles' weights, which also becomes the weight of the newly formed pile. They repeat this operation until only one pile remains.

Print the **minimum total cost** required to merge all `N` piles into a single pile.

---

## Input Format

- **Line 1:** Integer `N`
- **Line 2:** `N` space-separated integers $A_1, A_2, \dots, A_N$

---

## Output Format

- A single integer representing the minimum total merging cost.

---

## Constraints

- $1 \le N \le 500$
- $1 \le A_i \le 10^4$

---

## Examples

### Example 1
**Input:**
```text
4
4 1 1 4
```
**Output:**
```text
18
```
**Explanation:**
- Merge `1` and `1` $\to$ `[4, 2, 4]` (cost `2`).
- Merge `4` and `2` $\to$ `[6, 4]` (cost `6`).
- Merge `6` and `4` $\to$ `[10]` (cost `10`).
Total cost = $2 + 6 + 10 = 18$.

---

### Example 2
**Input:**
```text
1
10
```
**Output:**
```text
0
```
**Explanation:**
Already a single pile, so zero merges are needed.

---

### Example 3
**Input:**
```text
3
1 2 3
```
**Output:**
```text
9
```
**Explanation:**
Merge `1 + 2 = 3` (cost `3`), then `3 + 3 = 6` (cost `6`). Total = $3 + 6 = 9$.
