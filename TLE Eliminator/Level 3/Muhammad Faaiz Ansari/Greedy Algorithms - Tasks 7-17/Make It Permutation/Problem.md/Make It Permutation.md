# Make It Permutation

- **Source:** [Codeforces 1810C — Make It Permutation](https://codeforces.com/problemset/problem/1810/C)
- **Time Limit:** 1 second
- **Memory Limit:** 256 megabytes

## Problem Statement

You are given an array $a$ consisting of $n$ positive integers, along with two integers $c$ and $d$.

You may perform the following two types of operations any number of times (possibly zero), in any order:

1. **Remove** any element from the array. This costs $c$ coins.
2. **Insert** any positive integer (not necessarily already in the array) anywhere into the array. This costs $d$ coins.

Your goal is to transform $a$ into a **permutation of length $k$** for some positive integer $k \ge 1$ (an array containing every integer from $1$ to $k$ exactly once, in any order). Note that an empty array is **not** a valid permutation.

Find the minimum total number of coins required.

## Input Format

The first line contains a single integer $t$ ($1 \le t \le 10^4$) — the number of test cases.

For each test case:
- The first line contains three integers $n, c, d$ ($1 \le n \le 10^5$, $1 \le c, d \le 10^9$).
- The second line contains $n$ integers $a_1, a_2, \dots, a_n$ ($1 \le a_i \le 10^9$).

It is guaranteed that the sum of $n$ over all test cases does not exceed $10^5$.

## Output Format

For each test case, output a single integer — the minimum cost to turn $a$ into a non-empty permutation.

## Sample Test Cases

### Sample Input 1
```text
8
3 3 3
1 2 3
5 1 5
1 2 3 5 6
5 2 10
1 2 3 5 6
5 10 2
1 2 3 5 6
2 1 1
2 2
4 5 2
5 3 2 1
3 1 10
3 3 3
1 10 1
1000000000
```

### Sample Output 1
```text
0
2
4
2
2
2
13
11
```

### Explanation
1. `[1, 2, 3]` is already a permutation of length `3`. Cost is `0`.
2. Delete `5` and `6` to obtain `[1, 2, 3]`. Cost is `2 * 1 = 2`.
3. Delete `5` and `6` to obtain `[1, 2, 3]`. Cost is `2 * 2 = 4`.
4. Insert `4` to obtain `[1, 2, 3, 4, 5, 6]`. Cost is `1 * 2 = 2`.
5. Delete one `2` and insert `1` to get `[1, 2]`. Cost is `1 + 1 = 2`.
6. Insert `4` to obtain a permutation of `1..5`. Cost is `1 * 2 = 2`.
7. Delete all three `3`s (cost `3 * 1 = 3`) and insert `1` (cost `10`) to get `[1]`. Total cost is `13`, which beats deleting two `3`s and inserting `1` and `2` (`2 * 1 + 2 * 10 = 22`).
8. Delete `10^9` (cost `10`) and insert `1` (cost `1`). Total cost is `11`.

## Constraints

- $1 \le t \le 10^4$
- $1 \le n \le 10^5$
- $1 \le c, d \le 10^9$
- $1 \le a_i \le 10^9$
- $\sum n \le 10^5$
