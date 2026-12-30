### Problem 6: Orac and Models
**Difficulty:** Medium | **Tags:** Dynamic Programming, Divisibility, Number Theory

**Problem Statement**

There are `n` models, numbered from 1 through `n`, and model `i` has size `s_i`. Select a non-empty subsequence of models, keeping their original index order. For every consecutive pair of selected indices `i < j`, both of the following conditions must hold:
* `j` is a multiple of `i`.
* `s_i < s_j`.

For each query, determine the largest possible number of models in a valid selection. A single model is always a valid selection.

**Input Format**
* The first line contains the number of queries `t`.
* For each query, read an integer `n` on its own line.
* The next line contains the `n` sizes `s_1, ..., s_n`.

**Output Format**
* For every query, print the maximum length of a valid selected subsequence, one answer per line.

**Constraints**
* `1 <= t <= 100`
* `1 <= n <= 100000`
* `1 <= s_i <= 10^9`
* The sum of all `n` values within one input file is at most `100000`.

**Example**

**Input:**
```text
4
4
5 3 4 6
7
1 4 2 3 6 4 9
5
5 4 3 2 1
1
9
```

**Output:**
```text
2
3
1
1
```

**Explanation:**

* Query 1: Select indices 2 and 4; 4 is divisible by 2 and the sizes increase from 3 to 6. No chain of three indices satisfies both conditions.
* Query 2: Indices 1, 3 and 6 have sizes 1, 2 and 4; both divisibility checks pass. No longer chain is possible.
* Query 3: Every later size is smaller, so the answer is 1.
* Query 4: The single available model is valid.

**Source:** [Orac and Models](https://codeforces.com/problemset/problem/1350/B)
