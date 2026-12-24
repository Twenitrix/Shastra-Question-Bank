# Best Window Sum

## Problem Statement

A trading desk tracks the net profit or loss of a strategy over $N$ consecutive days, where day $i$ records an integer value $A_i$ (positive for profit, negative for loss, or zero).

To evaluate short-term performance, an analyst wants to select a contiguous block of **exactly $K$ consecutive days** whose total net sum is as large as possible.

Note that if all days incur losses (or if every $K$-day window has a negative total), the maximum achievable sum may be negative.

Find the maximum possible sum over any contiguous subarray of length $K$.

---

## Input Format

- The first line contains two space-separated integers $N$ and $K$ — the total number of days and the required window length.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$.

---

## Output Format

- Print a single integer: the maximum sum of any $K$ consecutive elements in $A$.

---

## Constraints

- $1 \le K \le N \le 10^6$
- $-10^9 \le A_i \le 10^9$

---

## Sample Test Cases

### Sample 1

**Input:**
```text
6 3
1 -2 3 4 -1 2
```

**Output:**
```text
6
```

**Explanation:**
The windows of length $K = 3$ are:
- `[1, -2, 3]` $\rightarrow 1 + (-2) + 3 = 2$
- `[-2, 3, 4]` $\rightarrow -2 + 3 + 4 = 5$
- `[3, 4, -1]` $\rightarrow 3 + 4 + (-1) = 6$
- `[4, -1, 2]` $\rightarrow 4 + (-1) + 2 = 5$

The maximum window sum is **6**.

---

### Sample 2

**Input:**
```text
3 3
-1 -2 -3
```

**Output:**
```text
-6
```

**Explanation:**
Here $K = N = 3$, so there is only one window: `[-1, -2, -3]`, whose sum is **-6**.

---

### Sample 3

**Input:**
```text
5 1
4 9 2 9 1
```

**Output:**
```text
9
```

**Explanation:**
With $K = 1$, each single element forms a window. The maximum element is **9**.
