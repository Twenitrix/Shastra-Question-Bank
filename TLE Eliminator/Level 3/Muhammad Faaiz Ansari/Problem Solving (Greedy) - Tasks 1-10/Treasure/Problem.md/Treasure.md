# Treasure

- **Source:** [Codeforces 494A — Treasure](https://codeforces.com/problemset/problem/494/A)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 megabytes

## Problem Statement

Malek found a string `s` consisting of opening brackets `'('`, closing brackets `')'`, and at least one special character `'#'`.

He wants to replace each `'#'` character with one or more closing brackets `')'` (at least `1` closing bracket per `'#'`) so that the resulting string is a valid (regular) bracket sequence. A string of `'('` and `')'` is a valid bracket sequence if:
1. Every prefix contains at least as many `'('` as `')'`, and
2. The total number of `'('` equals the total number of `')'`.

If such a replacement exists, output the number of `')'` characters to substitute for each `'#'` in left-to-right order. If there are multiple valid answers, you may print any of them. Otherwise, print `-1`.

## Input Format

- A single line containing the string `s` (`1 <= |s| <= 10^5`). Every character in `s` is `'('`, `')'`, or `'#'`, and `s` contains at least one `'#'`.

## Output Format

- If no valid replacement exists, print a single line containing `-1`.
- Otherwise, print `k` lines (where `k` is the number of `'#'` characters in `s`), where the `i`-th line contains a positive integer representing the number of `')'` characters replacing the `i`-th `'#'` from left to right.

## Constraints

- `1 <= |s| <= 10^5`
- `s` consists only of `'('`, `')'`, and `'#'`.
- At least one `'#'` is present in `s`.

## Samples

### Sample 1

**Input**
```text
(((#)((#
```

**Output**
```text
1
3
```

**Explanation**  
Replacing the first `'#'` with `)` and the second `'#'` with `)))` produces `((())(()))`, which has `5` opening brackets, `5` closing brackets, and never drops below balance `0`.

### Sample 2

**Input**
```text
((#))(
```

**Output**
```text
-1
```

**Explanation**  
`open = 3`, `close = 2`, `hashes = 1`, so the only `'#'` must become `1` closing bracket. However, simulating the prefix balance gives `1, 2, 1, 0, -1, 0`, which dips below `0` at position `5`. Hence no valid sequence exists.

### Sample 3

**Input**
```text
(((#)(#
```

**Output**
```text
1
2
```

**Explanation**  
`open = 4`, `close = 1`, `hashes = 2`, so `lastVal = 4 - 1 - 1 = 2`. Replacing the first `'#'` with `)` and the second with `))` gives `((())())`, which is a valid bracket sequence.
