# Minimum Bracket Insertions

## Problem Statement

A compiler syntax checker processes a string $S$ consisting solely of opening parentheses `'('` and closing parentheses `')'`.

A parenthesis string is **valid** if:
1. Every opening parenthesis `'('` has a corresponding closing parenthesis `')'`, and
2. Every prefix of the string contains at least as many `'('` characters as `')'` characters (i.e., brackets are properly nested and balanced).

You may insert any number of `'('` or `')'` characters at **any positions** in $S$ (including at the beginning, between existing characters, or at the end).

Find the **minimum number of bracket insertions** needed to make $S$ a valid parenthesis string.

## Input Format

- A single line containing a non-empty string $S$ consisting exclusively of the characters `'('` and `')'`.

## Output Format

Print a single integer — the minimum number of bracket insertions required to make $S$ valid.

## Constraints

- $1 \le |S| \le 10^6$
- Every character in $S$ is either `'('` or `')'`.

## Sample Test Cases

### Sample 1

**Input:**
```text
())(
```

**Output:**
```text
2
```

**Explanation:**
- Reading left to right:
  - `'('` opens a pair, matched by the first `')'` -> `"()"`.
  - The second `')'` has no preceding unmatched `'('`, so we insert `'('` before it -> `"()()"`.
  - The trailing `'('` has no closing bracket after it, so we insert `')'` at the end -> `"()()()"`.
- Total insertions = `2`.

### Sample 2

**Input:**
```text
(((
```

**Output:**
```text
3
```

**Explanation:**
- There are `3` unmatched opening brackets `'('`, so we must insert `3` closing brackets `')'` to obtain `"((()))"` (or `"()()()"`).
- Total insertions = `3`.

### Sample 3

**Input:**
```text
()()
```

**Output:**
```text
0
```

**Explanation:**
- `"()()"` is already valid, so `0` insertions are needed.
