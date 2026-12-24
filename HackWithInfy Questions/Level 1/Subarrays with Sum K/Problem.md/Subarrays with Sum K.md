# Subarrays with Sum K

## Story

A weather monitoring station records hourly temperature changes over $N$ consecutive hours as an array $A_1, A_2, \dots, A_N$, where $A_i$ represents the net change in temperature during hour $i$ (positive, negative, or zero).

A meteorologist wants to identify how many contiguous time windows $[l, r]$ ($1 \le l \le r \le N$) experienced a total net temperature change equal to a target value $K$:
$$\sum_{i=l}^{r} A_i = K$$

Help the meteorologist count the exact number of such contiguous subarrays.

---

## Input Format

- The first line contains two space-separated integers $N$ and $K$ — the number of hours and the target sum.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$ — the hourly temperature changes.

---

## Output Format

Print a single integer — the total number of contiguous subarrays whose sum equals $K$.

---

## Constraints

- $1 \le N \le 2 \times 10^5$
- $-10^9 \le K \le 10^9$
- $-10^9 \le A_i \le 10^9$ for all $1 \le i \le N$

---

## Sample Test Cases

### Sample 1

**Input**
```
5 7
3 4 7 2 -3
```

**Output**
```
2
```

**Explanation**
The contiguous subarrays with sum $7$ are:
1. $A[1..2] = [3, 4]$, sum $= 3 + 4 = 7$.
2. $A[3..3] = [7]$, sum $= 7$.

All other contiguous subarrays have different sums (for instance, $A[3..5] = [7, 2, -3]$ has sum $6$). Thus, the answer is $2$.

---

### Sample 2

**Input**
```
4 0
0 0 0 0
```

**Output**
```
10
```

**Explanation**
Every contiguous subarray $[l, r]$ ($1 \le l \le r \le 4$) has sum $0$. The total number of contiguous subarrays of an array of length $4$ is $\frac{4 \times 5}{2} = 10$.

---

### Sample 3

**Input**
```
3 5
1 2 3
```

**Output**
```
1
```

**Explanation**
Only the contiguous subarray $A[2..3] = [2, 3]$ sums to $2 + 3 = 5$. Thus, the answer is $1$.
