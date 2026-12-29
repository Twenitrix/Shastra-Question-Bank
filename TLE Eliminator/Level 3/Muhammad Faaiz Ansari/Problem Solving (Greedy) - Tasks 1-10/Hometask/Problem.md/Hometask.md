# Hometask

- **Source:** [Codeforces 154A — Hometask](https://codeforces.com/problemset/problem/154/A)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 megabytes

## Problem Statement

Furik is given a string $s$ consisting of lowercase English letters and $k$ forbidden pairs of letters. Each forbidden pair consists of two distinct lowercase English letters $x_i$ and $y_i$, and **every letter of the English alphabet appears in at most one forbidden pair**.

A string is considered *beautiful* if, for every forbidden pair $(x_i, y_i)$, neither the two-character substring $x_i y_i$ nor the reversed substring $y_i x_i$ occurs anywhere in the string.

Find the **minimum** number of characters that must be deleted from $s$ so that the remaining string becomes beautiful.

## Input Format

- The first line contains the non-empty string $s$ consisting of lowercase English letters.
- The second line contains a single integer $k$ — the number of forbidden pairs.
- Each of the next $k$ lines contains a string of length $2$ giving two distinct lowercase English letters $x_i y_i$. Each letter appears in at most one pair.

## Output Format

- Print a single integer — the minimum number of deletions required.

## Constraints

- $1 \le |s| \le 10^5$
- $0 \le k \le 13$
- Every letter `'a'`–`'z'` appears in at most one forbidden pair, and the two letters in each pair are distinct.

## Sample Test Cases

### Sample 1

**Input:**
```text
ababa
1
ab
```

**Output:**
```text
2
```

**Explanation:**
The entire string consists of letters from the forbidden pair `{'a', 'b'}`. Deleting the two `'b'` characters leaves `"aaa"`, which contains neither `"ab"` nor `"ba"`.

### Sample 2

**Input:**
```text
aaba
1
ab
```

**Output:**
```text
1
```

**Explanation:**
Deleting the single `'b'` yields `"aaa"`, which is beautiful.

### Sample 3

**Input:**
```text
abxba
1
ab
```

**Output:**
```text
2
```

**Explanation:**
The non-forbidden character `'x'` splits the string into two independent forbidden runs: `"ab"` and `"ba"`. Deleting one character from each run (e.g., leaving `"axa"`) takes $1 + 1 = 2$ deletions.
