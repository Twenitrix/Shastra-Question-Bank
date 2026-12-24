# Decode the Alien Alphabet

## Problem Statement

Explorers found a dictionary of an unknown language that uses lowercase English letters in an unknown alphabetical order. The `N` words are listed in sorted order according to that unknown alphabet.

From this list, deduce the order of the letters that appear in the dictionary:
- If the information does not determine a unique order, print the **lexicographically smallest** valid order (when compared using the standard English alphabet `'a'..'z'`).
- If the list is contradictory, or if a longer word appears immediately before its own prefix, print `IMPOSSIBLE`.
- Letters that never appear in the dictionary are ignored.

---

## Input Format

- **Line 1:** Integer `N`
- **Next `N` lines:** `N` words consisting of lowercase English letters, one word per line

---

## Output Format

- A single string containing the deduced order of appearing letters, or `IMPOSSIBLE` if no valid order exists.

---

## Constraints

- $1 \le N \le 10^4$
- Total length of all words $\le 10^5$
- All words contain lowercase English letters (`'a'-'z'`) only.

---

## Examples

### Example 1
**Input:**
```text
5
wrt
wrf
er
ett
rftt
```
**Output:**
```text
wertf
```
**Explanation:**
Comparing consecutive words gives precedence constraints `t -> f`, `w -> e`, `r -> t`, and `e -> r`. The unique valid order is `"wertf"`.

---

### Example 2
**Input:**
```text
2
abc
ab
```
**Output:**
```text
IMPOSSIBLE
```
**Explanation:**
`"abc"` is longer than `"ab"` yet appears before its own prefix `"ab"`, which is invalid in any lexicographical ordering.

---

### Example 3
**Input:**
```text
3
z
x
z
```
**Output:**
```text
IMPOSSIBLE
```
**Explanation:**
Contradictory constraints require both `z < x` and `x < z`.
