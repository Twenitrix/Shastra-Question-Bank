# Newspaper Headline

- **Source:** [Codeforces 91A — Newspaper Headline](https://codeforces.com/problemset/problem/91/A)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 MB

## Problem Statement

A boy named Vasya has decided to write a newspaper headline. He has a stack of identical newspapers, each containing the same headline string $s_1$ on its front page.

Vasya can cut out individual letters (possibly skipping some letters, while keeping the remaining ones in their original left-to-right order) from each newspaper and glue the resulting subsequences end to end in the order of the newspapers he takes.

Your task is to determine the **minimum number of newspapers** Vasya needs in order to form the target headline string $s_2$ as a subsequence of the concatenation of those copies of $s_1$. If it is impossible to form $s_2$, output `-1`.

## Input

- The first line contains a non-empty string $s_1$ ($1 \le |s_1| \le 10^4$) consisting only of lowercase English letters (`a`–`z`).
- The second line contains a non-empty string $s_2$ ($1 \le |s_2| \le 10^6$) consisting only of lowercase English letters (`a`–`z`).

## Output

Print a single integer — the minimum number of copies of $s_1$ that must be concatenated so that $s_2$ is a subsequence of the resulting string, or `-1` if it is impossible.

## Examples

### Example 1

**Input**
```text
abc
xyz
```

**Output**
```text
-1
```

**Explanation:** None of the characters `x`, `y`, `z` appear in `s1 = "abc"`, so `s2` can never be formed as a subsequence.

### Example 2

**Input**
```text
abcd
dabc
```

**Output**
```text
2
```

**Explanation:** Concatenating two copies of `"abcd"` gives `"abcddabc"`. Taking `d` from the first copy and `abc` from the second copy produces `"dabc"`. A single copy cannot form `"dabc"` because `a` appears before `d`.

## Constraints

- $1 \le |s_1| \le 10^4$
- $1 \le |s_2| \le 10^6$
- Both $s_1$ and $s_2$ consist strictly of lowercase English letters.
