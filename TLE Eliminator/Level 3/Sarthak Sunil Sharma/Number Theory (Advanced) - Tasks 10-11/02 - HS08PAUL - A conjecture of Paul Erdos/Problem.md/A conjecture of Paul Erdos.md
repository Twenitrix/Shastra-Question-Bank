### Problem 2: A conjecture of Paul Erdős (HS08PAUL)
**Difficulty:** Medium | **Tags:** Number Theory, Sieve of Eratosthenes, Precomputation, Binary Search

**Problem Statement**

For each positive integer `n`, count how many different primes at most `n` can be expressed as `x^2 + y^4`, where `x` and `y` are integers. A prime must be counted just once, even if more than one pair of integers represents it.

**Input Format**
* The first line contains the number of queries `T`.
* Each of the next `T` lines contains an integer `n`.

**Output Format**
* For every query, print the count of qualifying primes up to and including `n`, one answer per line.

**Constraints**
* `1 <= T <= 10000`
* `1 <= n < 10000000`

**Example**

**Input:**
```text
4
1
2
10
9999999
```

**Output:**
```text
0
1
2
13175
```

**Explanation:**

There is no prime up to 1. The only qualifying prime up to 2 is `2 = 1^2 + 1^4`. For 10, both 2 and `5 = 2^2 + 1^4` qualify, but 7 does not. At the largest legal limit, there are 13,175 distinct qualifying primes.

**Source:** [A conjecture of Paul Erdős (HS08PAUL)](https://www.spoj.com/problems/HS08PAUL/)
