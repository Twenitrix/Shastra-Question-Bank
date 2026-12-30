### Problem 8: Removing Digits
**Difficulty:** Medium | **Tags:** Dynamic Programming, Digit Manipulation

**Problem Statement**

Start with a positive integer `n`. During one operation, choose a nonzero decimal digit that appears in the current value and subtract that digit from it. Determine the minimum number of operations required to reach zero. Subtracting a zero digit has no effect and can never improve an optimal solution.

**Input Format**
* The input contains one integer `n`.

**Output Format**
* Print the smallest number of subtraction operations needed to reach 0.

**Constraints**
* `1 <= n <= 10^6`

**Example**

**Input:**
```text
27
```

**Output:**
```text
5
```

**Explanation:**

One shortest sequence is `27 -> 20 -> 18 -> 10 -> 9 -> 0`. The subtracted digits are 7, 2, 8, 1 and 9, each present in the number immediately before the subtraction. Five operations are sufficient, and the DP recurrence establishes that no shorter sequence reaches zero.

**Source:** [Removing Digits](https://cses.fi/problemset/task/1637)
