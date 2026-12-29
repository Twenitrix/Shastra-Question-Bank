# Powered Addition

- **Source:** [Codeforces 1338A — Powered Addition](https://codeforces.com/problemset/problem/1338/A)
- **Time Limit:** 1 second
- **Memory Limit:** 256 MB

## Problem Statement

You have an array $a$ of length $n$. For every positive integer $x = 1, 2, 3, \dots$, in the $x$-th second, you may perform the following operation:

- Choose **some** (possibly zero) indices of the array $a$, and add $2^{x-1}$ to each chosen element.

Find the **minimum non-negative integer $T$** such that you can make the array $a$ **non-decreasing** ($a_1 \le a_2 \le \dots \le a_n$) using only seconds $1, 2, \dots, T$. If the array is already non-decreasing, the answer is $0$.

## Input

- The first line contains an integer $t$ ($1 \le t \le 10^4$) — the number of test cases.
- For each test case:
  - The first line contains an integer $n$ ($1 \le n \le 10^5$) — the length of array $a$.
  - The second line contains $n$ integers $a_1, a_2, \dots, a_n$ ($-10^9 \le a_i \le 10^9$).

It is guaranteed that $\sum n \le 10^5$ across all test cases.

## Output

For each test case, print a single integer — the minimum value of $T \ge 0$ needed to make $a$ non-decreasing.

## Example

### Input
```text
3
4
1 7 6 5
5
1 2 3 4 5
2
0 -4
```

### Output
```text
2
0
3
```

### Explanation

1. `a = [1, 7, 6, 5]`:
   - In second $1$, add $2^0 = 1$ to $a_3$ and $a_4$ → `[1, 7, 7, 6]`.
   - In second $2$, add $2^1 = 2$ to $a_4$ → `[1, 7, 7, 8]`, which is non-decreasing.
   - $T = 1$ is insufficient because $a_4$ can increase by at most $1$ to $6 < 7$. Answer: `2`.
2. `a = [1, 2, 3, 4, 5]` is already non-decreasing. Answer: `0`.
3. `a = [0, -4]`: we must add at least $4$ to $a_2$. In $2$ seconds we can add at most $2^0 + 2^1 = 3 < 4$. In $3$ seconds we can add $2^2 = 4$ (or any integer in $[0, 7]$). Answer: `3`.

## Constraints

- $1 \le t \le 10^4$
- $1 \le n \le 10^5$, $\sum n \le 10^5$
- $-10^9 \le a_i \le 10^9$
