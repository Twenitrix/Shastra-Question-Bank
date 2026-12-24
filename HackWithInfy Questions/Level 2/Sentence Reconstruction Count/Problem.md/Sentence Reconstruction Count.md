# Sentence Reconstruction Count

## Problem Statement

A messaging app removed all spaces from a sentence, leaving one long string `S`. The app has a dictionary of `N` distinct words. A reconstruction is a way to cut `S` into consecutive pieces such that every piece is a dictionary word; words may be reused any number of times. Two reconstructions are different if the cut positions differ.

Count the total number of valid reconstructions modulo `1000000007` ($10^9 + 7$); print `0` if none exist.

---

## Input Format

- **Line 1:** String `S`
- **Line 2:** Integer `N` (number of distinct dictionary words)
- **Line 3:** `N` space-separated strings representing the dictionary words

---

## Output Format

- A single integer representing the number of valid reconstructions modulo `1000000007` (or `0` if none exist).

---

## Constraints

- $1 \le |S| \le 10^5$
- $1 \le N \le 10^4$
- Total length of all dictionary words $\le 10^5$
- All dictionary words are distinct. Strings consist of lowercase English letters (`'a'-'z'`).

---

## Examples

### Example 1
**Input:**
```text
catsanddog
5
cat cats and sand dog
```
**Output:**
```text
2
```
**Explanation:**
Valid reconstructions are `"cat sand dog"` and `"cats and dog"`.

---

### Example 2
**Input:**
```text
aaaa
2
a aa
```
**Output:**
```text
5
```
**Explanation:**
There are 5 ways: `a|a|a|a`, `a|a|aa`, `a|aa|a`, `aa|a|a`, and `aa|aa`.

---

### Example 3
**Input:**
```text
abc
1
d
```
**Output:**
```text
0
```
**Explanation:**
No dictionary word matches any prefix/substring of `"abc"`.
