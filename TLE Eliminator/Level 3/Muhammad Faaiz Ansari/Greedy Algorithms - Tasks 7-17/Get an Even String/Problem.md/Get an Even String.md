# Get an Even String

- **Source:** [Codeforces 1660C — Get an Even String](https://codeforces.com/problemset/problem/1660/C)
- **Time Limit:** 1 second
- **Memory Limit:** 256 MB

## Problem Statement

A string $a = a_1 a_2 \dots a_n$ is called **even** if it consists of a concatenation (possibly empty) of strings of length $2$ whose two characters are identical. Formally, $a$ is even if:

1. $n$ is even, and
2. $a_{2i-1} = a_{2i}$ for every $1 \le i \le n / 2$.

For example, `""`, `"aa"`, `"aabbcc"`, and `"aabbdd"` are even, while `"a"`, `"aba"`, and `"aabbcd"` are not.

Given a string $s$ consisting of lowercase English letters, find the **minimum number of characters that must be deleted** from $s$ so that the remaining string becomes even.

## Input

- The first line contains an integer $t$ ($1 \le t \le 10^4$) — the number of test cases.
- Each of the next $t$ lines contains a non-empty string $s$ ($1 \le |s| \le 2 \cdot 10^5$) consisting of lowercase English letters (`a`–`z`).

It is guaranteed that the sum of $|s|$ over all test cases does not exceed $2 \cdot 10^5$.

## Output

For each test case, print a single integer — the minimum number of characters to remove from $s$ to make it an even string.

## Example

### Input
```text
6
aabbdabdccc
zyx
aaababbb
aabbcc
oaoaaaoo
bmefbmuyw
```

### Output
```text
3
3
2
0
2
7
```

### Explanation

- `aabbdabdccc` → remove `a`, `b`, and `c` to get `aabbddcc` (length 8, 3 deletions).
- `zyx` → remove all 3 characters to get `""` (empty string is even).
- `aaababbb` → remove `b` and `b` to get `aaaabb` (length 6, 2 deletions).
- `aabbcc` → already even (0 deletions).
- `oaoaaaoo` → remove `a` and `a` to get `ooaaoo` (length 6, 2 deletions).
- `bmefbmuyw` → keep only `bb` (7 deletions).

## Constraints

- $1 \le t \le 10^4$
- $1 \le |s| \le 2 \cdot 10^5$
- $\sum |s| \le 2 \cdot 10^5$
- Every character of $s$ is a lowercase English letter (`a`–`z`).
