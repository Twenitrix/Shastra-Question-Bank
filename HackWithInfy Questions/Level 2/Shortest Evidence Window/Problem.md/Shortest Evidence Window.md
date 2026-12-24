# Shortest Evidence Window

## Problem Statement

A forensic analyst has a long log string `S` of recorded characters and a string `T` of characters she must find evidence for. She needs a contiguous substring of the log that contains every character of `T`, such that any character appearing $k$ times in `T` must appear at least $k$ times in the chosen substring.

Among all such contiguous substrings, she wants the **shortest** one; if several have the same shortest length, she picks the one that **starts earliest**.

Print that substring of the log, or `-1` if no contiguous part of `S` contains all the required characters.

---

## Input Format

- **Line 1:** String `S`
- **Line 2:** String `T`

---

## Output Format

- A single line containing the shortest contiguous substring of `S` satisfying the condition (or the earliest one in case of a tie), or `-1` if no valid substring exists.

---

## Constraints

- $1 \le |S|, |T| \le 10^6$
- Strings `S` and `T` contain English letters only (`'A'-'Z'` and `'a'-'z'`). Matching is **case-sensitive**.

---

## Examples

### Example 1
**Input:**
```text
ADOBECODEBANC
ABC
```
**Output:**
```text
BANC
```
**Explanation:**
Valid contiguous substrings containing `'A'`, `'B'`, and `'C'` include `"ADOBEC"` (length 6), `"CODEBA"` (length 6), and `"BANC"` (length 4). The shortest is `"BANC"`.

---

### Example 2
**Input:**
```text
a
aa
```
**Output:**
```text
-1
```
**Explanation:**
String `T` requires `'a'` to appear at least 2 times, but `S` has length 1. No valid window exists, so output `-1`.

---

### Example 3
**Input:**
```text
aaflslflsldkalskaaa
aaa
```
**Output:**
```text
aaa
```
**Explanation:**
The substring `"aaa"` at the end of `S` has length 3 and contains `'a'` three times, which is the shortest possible length.
