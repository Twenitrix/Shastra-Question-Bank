### Problem 3: Dice Combinations
**Difficulty:** Medium | **Tags:** Dynamic Programming, Modular Arithmetic, Sliding Window

**Problem Statement**

Given a target integer `n`, count the ordered sequences of dice results whose sum is exactly `n`. Every roll contributes a value from 1 through 6, and the sequence must contain at least one roll. Sequences with a different ordering are considered different. Return the count modulo `10^9 + 7`.

**Input Format**
* The input consists of a single integer `n`.

**Output Format**
* Print the number of sequences with sum `n`, reduced modulo `10^9 + 7`.

**Constraints**
* `1 <= n <= 10^6`

**Example**

**Input:**
```text
3
```

**Output:**
```text
4
```

**Explanation:**

For a target of 3, the possible ordered sequences are `[1,1,1]`, `[1,2]`, `[2,1]` and `[3]`. The dynamic programming counts for sums 0, 1, 2 and 3 are 1, 1, 2 and 4, respectively.

**Source:** [Dice Combinations](https://cses.fi/problemset/task/1633)
