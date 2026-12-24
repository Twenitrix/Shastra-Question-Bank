# Combined Median

## Problem Statement

Two weather stations each keep their daily temperature readings in a sorted list, one with `N` readings and one with `M` readings. The chief scientist wants the median of all `N + M` readings combined, as if they were merged into one sorted list.

- If the total count `N + M` is **odd**, the median is the middle value.
- If the total count `N + M` is **even**, the median is the average of the two middle values.

To avoid fractions, print **TWICE** the median.

A solution that merges the lists takes $\mathcal{O}(N + M)$ time and is too slow for the largest inputs; aim for $\mathcal{O}(\log(N + M))$.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `M`
- **Line 2:** `N` space-separated sorted integers $A_1, A_2, \dots, A_N$
- **Line 3:** `M` space-separated sorted integers $B_1, B_2, \dots, B_M$

---

## Output Format

- A single integer representing **twice** the median of the combined sorted list.

---

## Constraints

- $1 \le N, M \le 10^6$
- $|A_i|, |B_j| \le 10^9$ (i.e., $-10^9 \le \text{value} \le 10^9$)
- Both arrays `A` and `B` are sorted in non-decreasing order.

---

## Examples

### Example 1
**Input:**
```text
2 2
1 3
2 4
```
**Output:**
```text
5
```
**Explanation:**
Merged sorted list: `[1, 2, 3, 4]`. Since total length is 4 (even), the median is $(2 + 3) / 2 = 2.5$. Twice the median is $2 \times 2.5 = 5$.

---

### Example 2
**Input:**
```text
2 1
1 2
3
```
**Output:**
```text
4
```
**Explanation:**
Merged sorted list: `[1, 2, 3]`. Since total length is 3 (odd), the median is `2`. Twice the median is $2 \times 2 = 4$.

---

### Example 3
**Input:**
```text
1 1
5
5
```
**Output:**
```text
10
```
**Explanation:**
Merged sorted list: `[5, 5]`. The median is $(5 + 5) / 2 = 5$. Twice the median is $2 \times 5 = 10$.
