# Longest Well-Formed Stretch

## Problem Statement

A compiler receives a string `S` made only of `'('` and `')'`. A contiguous piece (substring) of the string is called **well-formed** if every opening bracket in it is matched with a later closing bracket inside the same piece, with proper nesting, and no bracket is left unmatched.

The compiler wants to report the length of the **longest well-formed contiguous piece**. If there is none, report `0`.

---

## Input Format

- **Line 1:** String `S` containing only `'('` and `')'`

---

## Output Format

- A single integer representing the length of the longest well-formed contiguous substring (or `0` if none exists).

---

## Constraints

- $1 \le |S| \le 3 \times 10^6$
- `S` consists solely of characters `'('` and `')'`.

---

## Examples

### Example 1
**Input:**
```text
(()
```
**Output:**
```text
2
```
**Explanation:**
The longest well-formed contiguous substring is `"()"`, which has length `2`.

---

### Example 2
**Input:**
```text
)()())
```
**Output:**
```text
4
```
**Explanation:**
The longest well-formed contiguous substring is `"()()"`, spanning indices `1` to `4`, which has length `4`.

---

### Example 3
**Input:**
```text
))((
```
**Output:**
```text
0
```
**Explanation:**
No non-empty contiguous substring is well-formed, so the output is `0`.
