# Ian and Array Sorting

- **Source:** [Codeforces 1815A — Ian and Array Sorting](https://codeforces.com/problemset/problem/1815/A)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 megabytes

## Problem Statement

Ian has an array $a$ of $n$ integers. In one operation, he can choose an index $i$ ($1 \le i \le n - 1$) and simultaneously:

- add $1$ to both $a_i$ and $a_{i+1}$, **or**
- subtract $1$ from both $a_i$ and $a_{i+1}$.

Elements are allowed to become negative or arbitrarily large during and after the operations.

Determine whether Ian can make the array **non-decreasing** (that is, $a_1 \le a_2 \le \dots \le a_n$) using any finite number of operations (possibly zero).

## Input Format

The first line contains a single integer $t$ ($1 \le t \le 10^4$) — the number of test cases.

For each test case:
- The first line contains a single integer $n$ ($2 \le n \le 3 \cdot 10^5$) — the length of the array.
- The second line contains $n$ integers $a_1, a_2, \dots, a_n$ ($1 \le a_i \le 10^9$) — the initial elements of the array.

It is guaranteed that the sum of $n$ over all test cases does not exceed $3 \cdot 10^5$.

## Output Format

For each test case, print `YES` if it is possible to make the array non-decreasing, and `NO` otherwise.

You may output the answer in any case (here we output uppercase `YES` / `NO`).

## Sample Test Cases

### Sample Input 1
```text
5
3
1 3 2
2
2 1
4
1 3 5 7
4
2 1 4 3
5
5 4 3 2 1
```

### Sample Output 1
```text
YES
NO
YES
NO
YES
```

### Explanation
1. `[1, 3, 2]`: Subtract `1` from `(a_1, a_2)` to get `[0, 2, 2]`, which is non-decreasing.
2. `[2, 1]`: Every operation changes both elements by the same amount, so `a_2 - a_1 = -1` never changes. It can never become `>= 0`.
3. `[1, 3, 5, 7]`: Already non-decreasing.
4. `[2, 1, 4, 3]`: The invariant `(a_2 - a_1) + (a_4 - a_3) = (-1) + (-1) = -2 < 0` cannot be increased, so both differences can never be simultaneously non-negative.
5. `[5, 4, 3, 2, 1]`: Since `n = 5` is odd, it is always possible to make the array non-decreasing (for example, add `1` to `(a_4, a_5)` repeatedly, or use the general odd-length construction to push all adjacent differences to `>= 0`).

## Constraints

- $1 \le t \le 10^4$
- $2 \le n \le 3 \cdot 10^5$
- $1 \le a_i \le 10^9$
- $\sum n \le 3 \cdot 10^5$
