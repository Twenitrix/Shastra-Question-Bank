# Rolling Median Total

## Problem Statement

A stock exchange records the closing price of a stock for `N` consecutive days: $A_1, A_2, \dots, A_N$. For every contiguous window of `K` consecutive days, the analyst computes the **median** price of that window, defined as the element at position $\lfloor (K + 1) / 2 \rfloor$ (1-indexed) after sorting the window in non-decreasing order (no averaging is performed when `K` is even).

She then adds up the medians of all $N - K + 1$ windows. Print that total.

Re-sorting every window is too slow for the largest inputs; aim for $\mathcal{O}(N \log N)$.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `K`
- **Line 2:** `N` space-separated integers $A_1, A_2, \dots, A_N$

---

## Output Format

- A single integer representing the sum of the medians over all $N - K + 1$ windows of length `K`.

---

## Constraints

- $1 \le K \le N \le 10^5$
- $|A_i| \le 10^9$ (i.e., $-10^9 \le A_i \le 10^9$)

---

## Examples

### Example 1
**Input:**
```text
7 3
1 3 -1 -3 5 3 6
```
**Output:**
```text
7
```
**Explanation:**
The windows of size 3 and their medians (at 1-indexed sorted position $\lfloor (3+1)/2 \rfloor = 2$) are:
`[1, 3, -1]` $\to 1$, `[3, -1, -3]` $\to -1$, `[-1, -3, 5]` $\to -1$, `[-3, 5, 3]` $\to 3$, `[5, 3, 6]` $\to 5$.
Total = $1 + (-1) + (-1) + 3 + 5 = 7$.

---

### Example 2
**Input:**
```text
4 4
10 20 30 40
```
**Output:**
```text
20
```
**Explanation:**
Only one window `[10, 20, 30, 40]`; position $\lfloor (4+1)/2 \rfloor = 2$ (1-indexed) is `20`.

---

### Example 3
**Input:**
```text
5 2
5 1 4 2 3
```
**Output:**
```text
6
```
**Explanation:**
Sorted windows of size 2 give 1st elements: `1, 1, 2, 2`. Sum = $1 + 1 + 2 + 2 = 6$.
