### Problem 11: Knapsack 2
**Difficulty:** Medium | **Tags:** Dynamic Programming, 0-1 Knapsack, Value-Based DP

**Problem Statement**

There are `N` items. Item `i` has weight `w_i` and value `v_i`. Choose a subset of the items, using each item at most once, subject to the total weight being no greater than the knapsack capacity `W`. Determine the largest total value attainable.

**Input Format**
* The first line contains two integers `N` and `W`.
* Each of the next `N` lines contains the weight `w_i` and value `v_i` of one item.

**Output Format**
* Print the maximum sum of values achievable without exceeding the capacity.

**Constraints**
* `1 <= N <= 100`
* `1 <= W <= 10^9`
* `1 <= w_i <= W`
* `1 <= v_i <= 1000`
* All input values are integers.

**Example**

**Input:**
```text
3 8
3 30
4 50
5 60
```

**Output:**
```text
90
```

**Explanation:**

Selecting items 1 and 3 gives total weight `3+5=8` and total value `30+60=90`. Selecting items 1 and 2 gives value 80, while items 2 and 3 exceed the weight capacity. Taking all three also exceeds the capacity. Therefore 90 is optimal.

**Source:** [Knapsack 2](https://atcoder.jp/contests/dp/tasks/dp_e)
