# Range Increment Queries

## Problem Statement

A logistics company manages a large fulfillment warehouse with $N$ storage shelves arranged in a single row, numbered from $1$ to $N$. At the start of the day, shelf $i$ holds $A_i$ units of inventory.

Throughout the day, the warehouse management system processes $Q$ batch inventory adjustments. Each adjustment is given by three integers $L$, $R$, and $X$, meaning that every shelf from index $L$ to index $R$ (inclusive) has its inventory adjusted by $X$ units:
- If $X > 0$, $X$ units are restocked onto each shelf in the range $[L, R]$.
- If $X < 0$, $|X|$ units are dispatched from each shelf in the range $[L, R]$.
- If $X = 0$, the shelves in the range remain unchanged.

Because backorders and deficit tracking are permitted in the warehouse ledger, a shelf's recorded inventory count may drop below $0$ at any point.

After all $Q$ adjustments have been applied, determine and print the final inventory count for every shelf from $1$ to $N$.

## Input Format

- The first line contains two space-separated integers $N$ and $Q$ — the number of shelves and the number of batch adjustments.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$ — the initial inventory counts of the shelves.
- Each of the next $Q$ lines contains three space-separated integers $L$, $R$, and $X$ — describing a batch adjustment on shelves $L$ through $R$ by $X$.

## Output Format

Print a single line containing $N$ space-separated integers representing the final inventory counts of shelves $1, 2, \dots, N$ after all $Q$ adjustments have been processed.

## Constraints

- $1 \le N, Q \le 2 \times 10^5$
- $-10^9 \le A_i \le 10^9$ for all $1 \le i \le N$
- $1 \le L \le R \le N$
- $-10^9 \le X \le 10^9$

## Sample Test Cases

### Sample 1

**Input:**
```text
5 2
1 2 3 4 5
1 3 10
2 5 -1
```

**Output:**
```text
11 11 12 3 4
```

**Explanation:**
- Initially, the shelves hold `[1, 2, 3, 4, 5]`.
- Adjustment 1 (`1 3 10`): Add `10` to shelves `1` through `3` -> `[11, 12, 13, 4, 5]`.
- Adjustment 2 (`2 5 -1`): Add `-1` to shelves `2` through `5` -> `[11, 11, 12, 3, 4]`.

### Sample 2

**Input:**
```text
3 1
0 0 0
1 3 5
```

**Output:**
```text
5 5 5
```

**Explanation:**
- Initially, all three shelves have `0` units: `[0, 0, 0]`.
- Adjustment 1 (`1 3 5`): Add `5` to shelves `1` through `3` -> `[5, 5, 5]`.

### Sample 3

**Input:**
```text
1 2
7
1 1 1
1 1 -8
```

**Output:**
```text
0
```

**Explanation:**
- Initially, the single shelf holds `[7]`.
- Adjustment 1 (`1 1 1`): Add `1` to shelf `1` -> `[8]`.
- Adjustment 2 (`1 1 -8`): Add `-8` to shelf `1` -> `[0]`.
