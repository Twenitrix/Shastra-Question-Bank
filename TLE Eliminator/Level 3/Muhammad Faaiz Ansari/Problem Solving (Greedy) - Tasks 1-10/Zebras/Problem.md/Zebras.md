# Zebras

- **Source:** [Codeforces 950C — Zebras](https://codeforces.com/problemset/problem/950/C)
- **Time Limit:** 1 second
- **Memory Limit:** 512 megabytes

## Problem Statement

Oleg writes down a binary string $s$ consisting only of characters `'0'` and `'1'`.

He wants to partition all character positions of $s$ into one or more **zebra subsequences**. A string is called a *zebra* if:

1. It alternates between `'0'` and `'1'`.
2. It starts with `'0'`.
3. It ends with `'0'`.

In other words, valid zebra strings are `"0"`, `"010"`, `"01010"`, `"0101010"`, and so on.

Each index from $1$ to $|s|$ (1-based) must belong to **exactly one** subsequence, and the indices within each subsequence must be listed in strictly increasing order.

Determine whether such a partition exists. If it does not exist, print `-1`. Otherwise, print any valid partition.

## Input Format

- A single line containing a non-empty binary string $s$ consisting of characters `'0'` and `'1'`.

## Output Format

- If no valid partition exists, print a single integer `-1`.
- Otherwise, on the first line print an integer $k$ — the number of zebra subsequences.
- On each of the next $k$ lines, print an integer $l_i$ ($l_i \ge 1$) — the length of the $i$-th subsequence — followed by $l_i$ space-separated 1-based indices in strictly increasing order.

*(Note: Any valid partition is accepted by Codeforces' special judge. Our reference solution and test outputs use the deterministic LIFO-stack partition.)*

## Constraints

- $1 \le |s| \le 2 \times 10^5$
- $s_i \in \{\text{'0'}, \text{'1'}\}$ for all $1 \le i \le |s|$

## Sample Test Cases

### Sample 1

**Input:**
```text
0010100
```

**Output:**
```text
3
1 1
5 2 3 4 5 6
1 7
```

**Explanation:**
- Subsequence 1 picks index `1`: `"0"`.
- Subsequence 2 picks indices `2, 3, 4, 5, 6`: `"01010"`.
- Subsequence 3 picks index `7`: `"0"`.

Every index in $\{1, \dots, 7\}$ is used once, and every subsequence is a valid zebra. *(Another valid partition is `3 / 3 1 3 4 / 3 2 5 6 / 1 7`.)*

### Sample 2

**Input:**
```text
111
```

**Output:**
```text
-1
```

**Explanation:**
There are no `'0'` characters, so no valid zebra subsequence can even be started.
