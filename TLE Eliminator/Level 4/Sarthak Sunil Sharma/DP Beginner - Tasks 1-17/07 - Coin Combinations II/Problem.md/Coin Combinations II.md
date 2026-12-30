### Problem 7: Coin Combinations II
**Difficulty:** Medium | **Tags:** Dynamic Programming, Unbounded Knapsack, Modular Arithmetic

**Problem Statement**

Given distinct positive coin denominations and a target `x`, count the different multisets of coins having total value `x`. Each denomination can be used as many times as necessary. Changing the order of the same coins does not create a new combination. Report the count modulo `10^9 + 7`.

**Input Format**
* The first line contains the integers `n` and `x`, representing the number of available denominations and the target sum.
* The second line contains `n` distinct positive coin denominations `c_1, ..., c_n`.

**Output Format**
* Print the number of unordered coin combinations with total `x` modulo `10^9 + 7`.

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
3
```

**Explanation:**

There are three distinct multisets: `{2,2,5}`, `{3,3,3}` and `{2,2,2,3}`. Rearranging the coins within a multiset does not change the combination, so the answer is 3.

**Source:** [Coin Combinations II](https://cses.fi/problemset/task/1636)
