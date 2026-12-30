### Problem 19: Coins
**Difficulty:** Medium | **Tags:** Dynamic Programming, Probability, Floating-point Arithmetic

**Problem Statement**

An odd number `N` of independent coins are tossed once each. Coin `i` lands heads with probability `p_i` and tails with probability `1-p_i`. Find the probability that the resulting number of heads is strictly greater than the number of tails.

**Input Format**
* The first line contains the odd integer `N`.
* The second line contains the probabilities `p_1, ..., p_N`, each written to two decimal places.

**Output Format**
* Print the probability of a strict heads majority. The absolute error must not exceed `10^-9`.

**Constraints**
* `1 <= N <= 2999`
* `N` is odd.
* `0 < p_i < 1`, with two decimal places.

**Example**

**Input:**
```text
3
0.30 0.60 0.80
```

**Output:**
```text
0.612
```

**Explanation:**

A majority of three coins means either exactly two heads or all three heads. The four mutually exclusive winning outcomes are HHT, HTH, THH and HHH. Their probabilities are respectively 0.036, 0.096, 0.336 and 0.144. Adding them gives 0.612.

**Source:** [Coins](https://atcoder.jp/contests/dp/tasks/dp_i)
