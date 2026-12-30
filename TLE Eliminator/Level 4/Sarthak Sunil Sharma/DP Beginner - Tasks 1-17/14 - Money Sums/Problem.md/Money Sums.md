### Problem 14: Money Sums
**Difficulty:** Medium | **Tags:** Dynamic Programming, Subset Sum, 0-1 Knapsack

**Problem Statement**

You are given `n` coins, each with a positive value. A coin can be used at most once even if several coins have the same value. Determine all distinct positive sums that can be formed by choosing a subset of the coins, and list those sums in increasing order.

**Input Format**
* The first line contains the number of coins `n`.
* The second line contains the coin values `x_1, ..., x_n`.

**Output Format**
* On the first line print the number `k` of different achievable positive sums.
* On the second line print these `k` sums in strictly increasing order, separated by spaces.

**Constraints**
* `1 <= n <= 100`
* `1 <= x_i <= 1000`

**Example**

**Input:**
```text
4
4 2 5 2
```

**Output:**
```text
9
2 4 5 6 7 8 9 11 13
```

**Explanation:**

Starting at sum zero, adding coin 4 allows sums {0,4}. Adding the first 2 produces {0,2,4,6}. Adding 5 produces {0,2,4,5,6,7,9,11}. Adding the final coin 2 produces {0,2,4,5,6,7,8,9,11,13}. Remove zero (the empty subset) to obtain nine positive sums.

**Source:** [Money Sums](https://cses.fi/problemset/task/1745)
