### Problem 13: Two Arrays
**Difficulty:** Medium | **Tags:** Combinatorics, Stars and Bars, Modular Exponentiation

**Problem Statement**

Given `n` and `m`, count pairs of length-`m` arrays `a` and `b` satisfying all of the following:
* Every element lies between 1 and `n`, inclusive.
* Array `a` is nondecreasing.
* Array `b` is nonincreasing.
* For each index `i`, `a_i <= b_i`.

Print the number of different pairs modulo `10^9 + 7`.

**Input Format**
* One line contains two integers `n` and `m`.

**Output Format**
* Print the number of valid pairs of arrays, modulo `10^9 + 7`.

**Constraints**
* `1 <= n <= 1000`
* `1 <= m <= 10`

**Example**

**Input:**
```text
2 2
```

**Output:**
```text
5
```

**Explanation:**

The five possible nondecreasing sequences of length four over {1,2} are `1111`, `1112`, `1122`, `1222` and `2222`. Splitting each after two elements and reversing its second half gives a distinct valid pair of arrays. Therefore the count is 5.

**Source:** [Two Arrays](https://codeforces.com/problemset/problem/1288/C)
