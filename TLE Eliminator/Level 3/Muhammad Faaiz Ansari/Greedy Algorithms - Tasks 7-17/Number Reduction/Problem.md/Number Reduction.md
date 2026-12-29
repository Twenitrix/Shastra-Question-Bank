# Number Reduction

- **Source:** [Codeforces 1765N — Number Reduction](https://codeforces.com/problemset/problem/1765/N)
- **Time Limit:** 2 seconds
- **Memory Limit:** 512 megabytes

## Problem Statement

You are given a positive integer $x$ (given as a decimal string without leading zeros) and an integer $k$ ($0 \le k < |x|$).

You must remove **exactly $k$ digits** from $x$ (keeping the remaining digits in their original relative order) such that:

1. The resulting integer is **positive** and has **no leading zeros**.
2. The resulting integer is as **small** as possible.

Print the minimum possible resulting integer.

## Input Format

The first line contains a single integer $t$ ($1 \le t \le 10^5$) — the number of test cases.

Each test case consists of two lines:
- The first line contains a string of digits $x$ representing a positive integer without leading zeros ($1 \le |x| \le 5 \cdot 10^5$).
- The second line contains a single integer $k$ ($0 \le k < |x|$).

It is guaranteed that the sum of $|x|$ over all test cases does not exceed $5 \cdot 10^5$.

## Output Format

For each test case, print a single line containing the minimum possible integer obtained by removing exactly $k$ digits from $x$ without creating leading zeros.

## Sample Test Cases

### Sample Input 1
```text
5
10000
4
1337
0
987654321
6
66837494128
5
7808652
3
```

### Sample Output 1
```text
1
1337
321
344128
7052
```

### Explanation
1. `x = 10000, k = 4`: We must leave 1 non-zero digit, so we remove all four zeros and get `1`.
2. `x = 1337, k = 0`: No digits are removed, giving `1337`.
3. `x = 987654321, k = 6`: Remove `9, 8, 7, 6, 5, 4` to obtain `321`.
4. `x = 66837494128, k = 5`: Remove `6, 6, 8, 7, 9` to obtain `344128`.
5. `x = 7808652, k = 3`: We cannot put `0` in the first position, so we keep `7` first, then remove `8, 8, 6` to get `7052`.

## Constraints

- $1 \le t \le 10^5$
- $1 \le |x| \le 5 \cdot 10^5$
- $0 \le k < |x|$
- $x$ contains only digits `'0'..'9'` and does not start with `'0'`
- $\sum |x| \le 5 \cdot 10^5$
