### Problem 1: Primal Fear (VECTAR8)
**Difficulty:** Medium | **Tags:** Number Theory, Prime Numbers, Precomputation, Binary Search

**Problem Statement**

Changu and Mangu fear a special category of prime numbers. A positive integer belongs to this category if:
* It is prime.
* Its decimal representation contains no zero digit.
* Every non-empty suffix obtained by repeatedly removing its leftmost digit is also prime.

For each given integer `N`, determine how many such numbers are less than or equal to `N`.

**Input Format**
* The first line contains an integer `T`, the number of queries.
* Each of the next `T` lines contains one integer `N`.

**Output Format**
* For each query, print the number of special primes in the range `[1, N]` on a separate line.

**Constraints**
* `1 <= T <= 10^5`
* `1 <= N < 10^6`

**Example**

**Input:**
```text
3
2
3
4
```

**Output:**
```text
1
2
2
```

**Explanation:**

For `N = 2`, only 2 qualifies. For `N = 3`, both 2 and 3 qualify. Increasing the limit to 4 does not add a new qualifying prime, so the count remains 2.

**Source:** [SPOJ - VECTAR8 (Primal Fear)](https://www.spoj.com/problems/VECTAR8/)
