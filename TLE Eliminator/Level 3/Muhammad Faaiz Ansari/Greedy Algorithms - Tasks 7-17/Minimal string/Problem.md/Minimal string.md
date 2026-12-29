# Minimal string

- **Source:** [Codeforces 797C — Minimal string](https://codeforces.com/problemset/problem/797/C)
- **Time Limit:** 1 second
- **Memory Limit:** 256 megabytes

## Problem Statement

Petya received a gift of three strings $s$, $t$, and $u$. Initially, $s$ is a given non-empty string of lowercase English letters, while $t$ and $u$ are empty.

Petya can repeat the following two moves until both $s$ and $t$ are empty:

1. Extract the **first** character of $s$ and append it to the **end** of $t$ (push onto stack $t$).
2. Extract the **last** character of $t$ and append it to the **end** of $u$ (pop from stack $t$ and append to $u$).

Find the **lexicographically minimal** string $u$ that Petya can obtain.

## Input Format

The single line contains a non-empty string $s$ consisting of lowercase English letters ($1 \le |s| \le 10^5$).

## Output Format

Print a single line containing the lexicographically minimal string $u$ that can be obtained.

## Sample Test Cases

### Sample Input 1
```text
cab
```

### Sample Output 1
```text
abc
```

### Explanation 1
1. Push `c` to `t` -> `t = "c"`, `u = ""`
2. Push `a` to `t` -> `t = "ca"`, `u = ""`
3. Pop `a` to `u` -> `t = "c"`, `u = "a"`
4. Push `b` to `t` -> `t = "cb"`, `u = "a"`
5. Pop `b` to `u` -> `t = "c"`, `u = "ab"`
6. Pop `c` to `u` -> `t = ""`, `u = "abc"`

### Sample Input 2
```text
acdb
```

### Sample Output 2
```text
abdc
```

### Explanation 2
1. Push `a`, pop `a` -> `t = ""`, `u = "a"`
2. Push `c`, push `d`, push `b` -> `t = "cdb"`, `u = "a"`
3. Pop `b`, pop `d`, pop `c` -> `t = ""`, `u = "abdc"`

## Constraints

- $1 \le |s| \le 10^5$
- $s$ consists only of lowercase English letters (`'a'`–`'z'`)
