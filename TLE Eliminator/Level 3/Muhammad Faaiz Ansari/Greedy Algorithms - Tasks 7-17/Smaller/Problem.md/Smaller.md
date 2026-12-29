# Smaller

- **Source:** [Codeforces 1742F — Smaller](https://codeforces.com/problemset/problem/1742/F)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 MB

## Problem Statement

Alperen has two strings, $s$ and $t$, both initially equal to `"a"`.

He will perform $q$ operations. In the $i$-th operation, he is given an integer $d \in \{1, 2\}$, an integer $k$, and a non-empty string $x$ consisting of lowercase English letters:

- If $d = 1$, append string $x$ repeated $k$ times to the end of $s$.
- If $d = 2$, append string $x$ repeated $k$ times to the end of $t$.

After **each** operation, determine whether it is possible to independently rearrange the characters of $s$ and $t$ so that $s$ becomes **strictly lexicographically smaller** than $t$ ($s < t$).

Note: Changes are cumulative (rearrangements are only hypothetical and do not alter $s$ or $t$ for future operations).

## Input

- The first line contains an integer $t$ ($1 \le t \le 10^4$) — the number of test cases.
- For each test case:
  - The first line contains an integer $q$ ($1 \le q \le 10^5$) — the number of operations.
  - Each of the next $q$ lines contains `d k x` ($d \in \{1, 2\}$, $1 \le k \le 10^5$, $x$ is a non-empty string of lowercase English letters).

It is guaranteed that $\sum q \le 10^5$ and $\sum |x| \le 5 \cdot 10^5$ across all test cases.

## Output

For each operation, output `YES` if it is possible to rearrange $s$ and $t$ so that $s < t$, and `NO` otherwise.

## Example

### Input
```text
3
5
2 1 aa
1 2 a
2 3 a
1 2 b
2 3 abca
2
1 5 m
2 4 d
1
1 100000 z
```

### Output
```text
YES
NO
YES
NO
YES
NO
YES
NO
```

### Explanation

In the first test case (initially `s = "a"`, `t = "a"`):
1. Append `"aa"` to `t` → `s = "a"`, `t = "aaa"` → `s < t` → `YES`.
2. Append `"aa"` to `s` → `s = "aaa"`, `t = "aaa"` → equal, cannot be strictly smaller → `NO`.
3. Append `"aaa"` to `t` → `s = "aaa"`, `t = "aaaaaa"` → `s < t` → `YES`.
4. Append `"bb"` to `s` → `s` has `'b'` while `t` has only `'a'`s → `s > t` in every arrangement → `NO`.
5. Append `"abca"` 3 times to `t` → `t` now contains `'c' > 'a'` (and `'b' > 'a'`); putting `'a'` first in `s` and `'c'` first in `t` guarantees `s < t` → `YES`.

## Constraints

- $1 \le t \le 10^4$
- $1 \le q \le 10^5$, $\sum q \le 10^5$
- $d \in \{1, 2\}$
- $1 \le k \le 10^5$
- $x$ is non-empty, lowercase English letters (`a`–`z`), $\sum |x| \le 5 \cdot 10^5$
