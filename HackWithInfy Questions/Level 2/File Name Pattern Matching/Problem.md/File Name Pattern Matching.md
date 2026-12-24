# File Name Pattern Matching

## Problem Statement

A file manager supports patterns made of lowercase letters, `'?'`, and `'*'`:
- A lowercase letter matches only itself.
- `'?'` matches **exactly one** arbitrary character.
- `'*'` matches **any sequence** of characters, including an empty sequence.

The pattern must match the **entire** file name, not just a part of it. Given a file name `S` and a pattern `P`, print `YES` if the pattern matches the whole name, otherwise `NO`.

---

## Input Format

- **Line 1:** String `S` (the file name)
- **Line 2:** String `P` (the pattern)

---

## Output Format

- A single line containing `YES` or `NO`.

---

## Constraints

- $1 \le |S|, |P| \le 5000$
- `S` consists of lowercase English letters (`'a'-'z'`).
- `P` consists of lowercase English letters (`'a'-'z'`), `'?'`, and `'*'`.

---

## Examples

### Example 1
**Input:**
```text
adceb
*a*b
```
**Output:**
```text
YES
```
**Explanation:**
The first `'*'` matches `""`, `'a'` matches `'a'`, the second `'*'` matches `"dce"`, and `'b'` matches `'b'`.

---

### Example 2
**Input:**
```text
acdcb
a*c?b
```
**Output:**
```text
NO
```

---

### Example 3
**Input:**
```text
abc
***
```
**Output:**
```text
YES
```
