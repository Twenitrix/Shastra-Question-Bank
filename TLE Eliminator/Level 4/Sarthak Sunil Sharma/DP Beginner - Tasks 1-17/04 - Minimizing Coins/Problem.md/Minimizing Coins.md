### Problem 4: Minimizing Coins
**Difficulty:** Medium | **Tags:** Dynamic Programming, Unbounded Knapsack, GCD

**Problem Statement**

You have an unlimited supply of coins of each of `n` different denominations. Find the smallest number of coins whose values add up to the target `x`. If the target cannot be reached exactly, report `-1`.

**Input Format**
* The first line contains the integers `n` and `x`, representing the number of available denominations and the target sum.
* The second line contains `n` distinct positive coin denominations `c_1, ..., c_n`.

**Output Format**
* Print the minimum number of coins needed for `x`, or `-1` when no combination is possible.

**Constraints**
* `1 <= n <= 100`
* `1 <= x <= 10^6`
* `1 <= c_i <= 10^6`
* The denominations are pairwise distinct.

**Example**

**Input:**
```text
3 11
1 5 7
```

**Output:**
```text
3
```

**Explanation:**

The best choice is two coins of value 5 and one coin of value 1, giving a total of 11 with three coins. No single coin equals 11 and no pair of the available denominations sums to 11, so three is optimal.

**Source:** [Minimizing Coins](https://cses.fi/problemset/task/1634)
