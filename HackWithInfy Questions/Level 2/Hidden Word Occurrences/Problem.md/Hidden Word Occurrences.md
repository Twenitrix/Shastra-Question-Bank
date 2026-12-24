# Hidden Word Occurrences

## Problem Statement

A game designer hides a secret word `T` inside a long string `S` by deleting some characters of `S` without reordering the remaining characters. She wants to know in how many different ways the word `T` can be formed as a subsequence of `S`.

Two ways are considered different if they choose different sets of positions in `S`, even if the resulting characters are identical. Print the number of distinct ways modulo `1000000007` ($10^9 + 7$).

---

## Input Format

- **Line 1:** String `S`
- **Line 2:** String `T`

---

## Output Format

- A single integer representing the number of distinct occurrences of `T` as a subsequence of `S`, modulo `1000000007`.

---

## Constraints

- $1 \le |T| \le |S| \le 5000$
- `S` and `T` consist of English letters.

---

## Examples

### Example 1
**Input:**
```text
rabbbit
rabbit
```
**Output:**
```text
3
```
**Explanation:**
Any `2` of the `3` `'b'` characters in `"rabbbit"` can be chosen ($\binom{3}{2} = 3$ ways).

---

### Example 2
**Input:**
```text
aaaa
aa
```
**Output:**
```text
6
```
**Explanation:**
There are $\binom{4}{2} = 6$ ways to pick `2` `'a'` positions out of `4`.

---

### Example 3
**Input:**
```text
abc
d
```
**Output:**
```text
0
```
