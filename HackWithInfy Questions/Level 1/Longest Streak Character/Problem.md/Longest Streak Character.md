# Longest Streak Character

## Problem Statement

A quality-control sensor monitors an automated assembly line and logs the status code of each item passing through as a single lowercase English letter (`a`–`z`), forming a continuous string $S$ of length $|S|$.

Engineering wants to identify the longest uninterrupted sequence (streak) of identical status codes recorded consecutively in $S$. If two or more characters tie for the maximum streak length, report the one whose winning streak **starts earliest** in the log $S$.

Print the winning character and the length of its longest consecutive streak, separated by a single space.

## Input Format

- A single line containing a non-empty string $S$ consisting solely of lowercase English letters (`a`–`z`).

## Output Format

Print the character of the longest consecutive streak and its length, separated by a single space.

## Constraints

- $1 \le |S| \le 10^6$
- $S$ consists only of lowercase English letters (`a`–`z`).

## Sample Test Cases

### Sample 1

**Input:**
```text
aabbbcc
```

**Output:**
```text
b 3
```

**Explanation:**
- The consecutive streaks in `aabbbcc` are:
  - `'a'` of length `2` (indices `0..1`)
  - `'b'` of length `3` (indices `2..4`)
  - `'c'` of length `2` (indices `5..6`)
- The longest streak has length `3` for character `'b'`.

### Sample 2

**Input:**
```text
abc
```

**Output:**
```text
a 1
```

**Explanation:**
- Every character has a maximum consecutive streak of length `1`: `'a'` at index `0`, `'b'` at index `1`, and `'c'` at index `2`.
- Breaking ties by the earliest starting position selects `'a'`.

### Sample 3

**Input:**
```text
zzzzzzaaaaaa
```

**Output:**
```text
z 6
```

**Explanation:**
- `'z'` forms a consecutive streak of length `6` starting at index `0`.
- `'a'` forms a consecutive streak of length `6` starting at index `6`.
- Since both streaks have length `6`, the earliest starting streak (`'z'`) is chosen.
