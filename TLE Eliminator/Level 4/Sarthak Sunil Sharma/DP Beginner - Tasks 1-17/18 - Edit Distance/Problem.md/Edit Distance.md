### Problem 18: Edit Distance
**Difficulty:** Medium | **Tags:** Dynamic Programming, Strings, Levenshtein Distance

**Problem Statement**

Given two nonempty strings consisting of uppercase English letters, find the smallest number of single-character edits needed to change the first string into the second. In one edit, a character may be inserted, deleted or replaced by another character. Each operation has unit cost.

**Input Format**
* The first line contains string `a`, of length `n`.
* The second line contains string `b`, of length `m`.

**Output Format**
* Print the minimum edit distance between the strings.

**Constraints**
* `1 <= n,m <= 5000`
* All characters belong to the range A–Z.

**Example**

**Input:**
```text
LOVE
MOVIE
```

**Output:**
```text
2
```

**Explanation:**

Replace the initial L in LOVE with M to get MOVE. Then insert I before E to form MOVIE. Two operations suffice. A single operation cannot both increase the length and change the first character, so the minimum is 2.

**Source:** [Edit Distance](https://cses.fi/problemset/task/1639)
