### Problem: Adjacent Duplicate Removal
**Difficulty:** Easy-Medium | **Tags:** Strings, Stack, Greedy

**Problem Statement**
A text-sanitization pipeline cleans incoming transmission strings $S$ consisting of lowercase English letters (`'a'`–`'z'`).

The sanitizer repeatedly performs **adjacent duplicate removal**: in one operation, it chooses any two adjacent identical characters in the current string and deletes both of them. Removing a pair may cause the characters immediately to its left and right to become adjacent, potentially forming new duplicate pairs. This process repeats until no two adjacent characters in the string are identical.

Your task is to determine the final cleaned string after all possible removals have been performed. If every character is deleted (leaving an empty string), print `EMPTY`.

**Input Format**
* A single line containing the string $S$.

**Output Format**
* Print a single line containing the final cleaned string, or `EMPTY` if all characters are removed.

**Constraints**
* $1 \le |S| \le 10^6$
* $S$ consists exclusively of lowercase English letters (`'a'`–`'z'`).

**Example 1**
**Input:**
```text
abbaca
```

**Output:**
```text
ca
```

**Explanation:**
* Start with `"abbaca"`.
* Remove `"bb"` $\to$ `"aaca"`.
* Remove `"aa"` $\to$ `"ca"`.
* No adjacent duplicates remain in `"ca"`, so the output is `ca`.

---

**Example 2**
**Input:**
```text
aabb
```

**Output:**
```text
EMPTY
```

**Explanation:**
* Start with `"aabb"`.
* Remove `"aa"` $\to$ `"bb"`.
* Remove `"bb"` $\to$ `""` (empty string).
* Since no characters remain, print `EMPTY`.

---

**Example 3**
**Input:**
```text
abcd
```

**Output:**
```text
abcd
```

**Explanation:**
No two adjacent characters are identical, so no removals occur and the output is `abcd`.
