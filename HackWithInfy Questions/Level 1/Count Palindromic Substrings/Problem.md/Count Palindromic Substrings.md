# Count Palindromic Substrings

## Problem Statement

A string is called a **palindrome** if it reads the same forwards and backwards (for example, `"a"`, `"aba"`, and `"abba"` are palindromes, whereas `"ab"` is not).

Given a string $S$ consisting of lowercase English letters, count the **total number of palindromic substrings** in $S$.

Two substrings are considered distinct if they start at different indices or end at different indices, even if they contain the exact same characters.

---

## Input Format

- A single line containing the non-empty string $S$.

---

## Output Format

- Print a single integer: the total number of palindromic substrings of $S$.

---

## Constraints

- $1 \le |S| \le 5000$
- $S$ consists only of lowercase English letters (`a`–`z`).

---

## Sample Test Cases

### Sample 1

**Input:**
```text
aaa
```

**Output:**
```text
6
```

**Explanation:**
All substrings of `"aaa"` are palindromes:
- Length $1$: `"a"` (index $0$), `"a"` (index $1$), `"a"` (index $2$) $\rightarrow 3$
- Length $2$: `"aa"` (indices $0\dots 1$), `"aa"` (indices $1\dots 2$) $\rightarrow 2$
- Length $3$: `"aaa"` (indices $0\dots 2$) $\rightarrow 1$

Total = $3 + 2 + 1 = \mathbf{6}$.

---

### Sample 2

**Input:**
```text
abc
```

**Output:**
```text
3
```

**Explanation:**
Only the $3$ single-character substrings `"a"`, `"b"`, and `"c"` are palindromes, giving **3**.

---

### Sample 3

**Input:**
```text
abacaba
```

**Output:**
```text
12
```

**Explanation:**
The palindromic substrings of `"abacaba"` are:
- Length $1$ ($7$): `"a"`, `"b"`, `"a"`, `"c"`, `"a"`, `"b"`, `"a"`
- Length $3$ ($3$): `"aba"` ($0\dots 2$), `"aca"` ($2\dots 4$), `"aba"` ($4\dots 6$)
- Length $5$ ($1$): `"bacab"` ($1\dots 5$)
- Length $7$ ($1$): `"abacaba"` ($0\dots 6$)

Total = $7 + 3 + 1 + 1 = \mathbf{12}$.
