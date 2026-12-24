# Stock Trading with K Transactions

## Problem Statement

You know a stock's price $P_1, P_2, \dots, P_N$ on each of `N` days. A transaction consists of buying one share on some day and selling it on a later day. You may hold at most one share at any time, meaning you must sell before buying again.

You are allowed to complete **at most `K` transactions**. Print the maximum total profit you can achieve, or `0` if no positive profit is possible.

---

## Input Format

- **Line 1:** Two space-separated integers `K` and `N`
- **Line 2:** `N` space-separated integers $P_1, P_2, \dots, P_N$

---

## Output Format

- A single integer representing the maximum achievable profit with at most `K` transactions.

---

## Constraints

- $0 \le K \le 10^9$
- $1 \le N \le 10^5$ (large values of `K` must be handled efficiently)
- $0 \le P_i \le 10^6$

---

## Examples

### Example 1
**Input:**
```text
2 8
3 3 5 0 0 3 1 4
```
**Output:**
```text
6
```
**Explanation:**
Buy at `0` (day 4) and sell at `3` (day 6) for profit `3`; then buy at `1` (day 7) and sell at `4` (day 8) for profit `3`. Total profit = `3 + 3 = 6`.

---

### Example 2
**Input:**
```text
1 3
3 2 1
```
**Output:**
```text
0
```

---

### Example 3
**Input:**
```text
100 5
1 5 2 8 3
```
**Output:**
```text
10
```
**Explanation:**
Buy at `1`, sell at `5` (`+4`); buy at `2`, sell at `8` (`+6`). Total profit = `4 + 6 = 10`.
