### Problem 5: Coin Combinations I
**Difficulty:** Medium | **Tags:** Dynamic Programming, Ordered Counting, Modular Arithmetic

**Problem Statement**

Given distinct positive coin denominations and a target `x`, count the ordered sequences of coins that sum to `x`. A denomination can be used any number of times. Different orders are counted separately. Output the count modulo `10^9 + 7`.

**Input Format**
* The first line contains the integers `n` and `x`, representing the number of available denominations and the target sum.
* The second line contains `n` distinct positive coin denominations `c_1, ..., c_n`.

**Output Format**
* Print the number of ordered coin sequences with total `x` modulo `10^9 + 7`.

**Constraints**
* `1 <= n <= 100`
* `1 <= x <= 10^6`
* `1 <= c_i <= 10^6`
* The denominations are pairwise distinct.

**Example**

**Input:**
```text
3 9
2 3 5
```

**Output:**
```text
8
```

**Explanation:**

For target 9, there are three permutations of the multiset containing 2, 2 and 5; one sequence containing three 3s; and four permutations of the multiset containing 2, 2, 2 and 3. That gives `3 + 1 + 4 = 8` ordered sequences.

**Source:** [Coin Combinations I](https://cses.fi/problemset/task/1635)
