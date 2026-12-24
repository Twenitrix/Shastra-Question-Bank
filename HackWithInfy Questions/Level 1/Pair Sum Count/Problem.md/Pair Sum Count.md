# Pair Sum Count

## Problem Statement

During a promotional event, a retail store issues $N$ digital discount coupons. The $i$-th coupon has a face value of $A_i$.

A customer is allowed to combine **two distinct coupons** at checkout (indices $i$ and $j$ with $1 \le i < j \le N$) if and only if the sum of their values equals an exact promotional target $K$:

$$A_i + A_j = K$$

Note that even if two different coupons carry the same value, they are still considered distinct coupons as long as their indices differ ($i < j$).

Count the total number of valid pairs $(i, j)$ with $1 \le i < j \le N$ such that $A_i + A_j = K$.

## Input Format

- The first line contains two space-separated integers $N$ and $K$ — the number of coupons and the target sum.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$ — the values of the coupons.

## Output Format

Print a single integer — the total number of pairs $(i, j)$ with $1 \le i < j \le N$ satisfying $A_i + A_j = K$.

## Constraints

- $1 \le N \le 2 \times 10^5$
- $1 \le A_i \le 10^9$ for all $1 \le i \le N$
- $1 \le K \le 10^9$

## Sample Test Cases

### Sample 1

**Input:**
```text
5 6
1 5 3 3 2
```

**Output:**
```text
2
```

**Explanation:**
- Valid 1-indexed pairs $(i, j)$ with $i < j$ and $A_i + A_j = 6$ are:
  - $(1, 2)$ since $A_1 + A_2 = 1 + 5 = 6$
  - $(3, 4)$ since $A_3 + A_4 = 3 + 3 = 6$
- Total valid pairs = `2`.

### Sample 2

**Input:**
```text
4 10
5 5 5 5
```

**Output:**
```text
6
```

**Explanation:**
- Every pair of distinct indices $(i, j)$ with $1 \le i < j \le 4$ satisfies $5 + 5 = 10$.
- The number of such pairs is $\binom{4}{2} = \frac{4 \times 3}{2} = 6$.

### Sample 3

**Input:**
```text
3 100
1 2 3
```

**Output:**
```text
0
```

**Explanation:**
- No two elements in `[1, 2, 3]` sum to `100`, so the answer is `0`.
