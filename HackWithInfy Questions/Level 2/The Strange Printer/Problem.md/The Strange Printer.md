# The Strange Printer

## Problem Statement

A printer prints a row of characters under two rules:
1. In one turn, it can print a sequence of the **same** character starting and ending at any contiguous range of positions.
2. Every new turn may overwrite characters printed earlier in that range.

Given a target string `S`, find the **minimum number of turns** needed to print `S` exactly.

For example, to print `"aba"`, the printer can first print `"aaa"` in turn 1, and then print `'b'` over the middle position in turn 2, taking `2` turns.

---

## Input Format

- **Line 1:** String `S`

---

## Output Format

- A single integer representing the minimum number of turns required to print `S`.

---

## Constraints

- $1 \le |S| \le 100$
- `S` consists of lowercase English letters (`'a'-'z'`).

---

## Examples

### Example 1
**Input:**
```text
aaabbb
```
**Output:**
```text
2
```
**Explanation:**
Turn 1 prints `"aaaaaa"` (or `"aaa"`), and Turn 2 prints `"bbb"` over the last 3 positions.

---

### Example 2
**Input:**
```text
aba
```
**Output:**
```text
2
```

---

### Example 3
**Input:**
```text
abcabc
```
**Output:**
```text
5
```
**Explanation:**
Turn 1 prints `"aaaaaa"` (`6` chars), Turn 2 prints `"b"` at index `1`, Turn 3 prints `"c"` at index `2`, Turn 4 prints `"b"` at index `4`, and Turn 5 prints `"c"` at index `5`.
