### Problem 15: Candies
**Difficulty:** Medium | **Tags:** Dynamic Programming, Prefix Sums, Sliding Window, Modular Arithmetic

**Problem Statement**

There are `N` distinguishable children and exactly `K` identical candies to distribute. Child `i` can receive any integer amount from zero through `a_i`. Count all distributions in which every candy is assigned and no child exceeds their limit. Two distributions differ if at least one child receives a different amount. Return the count modulo `10^9 + 7`.

**Input Format**
* The first line contains two integers `N` and `K`.
* The second line contains the limits `a_1, ..., a_N`.

**Output Format**
* Print the count of valid distributions modulo `10^9 + 7`.

**Constraints**
* `1 <= N <= 100`
* `0 <= K <= 100000`
* `0 <= a_i <= K`
* All input values are integers.

**Example**

**Input:**
```text
3 4
1 2 3
```

**Output:**
```text
5
```

**Explanation:**

The allowed allocation triples are `(0,1,3)`, `(0,2,2)`, `(1,0,3)`, `(1,1,2)` and `(1,2,1)`. Each adds up to four candies and respects the three children's limits, so the answer is five.

**Source:** [Candies](https://atcoder.jp/contests/dp/tasks/dp_m)
