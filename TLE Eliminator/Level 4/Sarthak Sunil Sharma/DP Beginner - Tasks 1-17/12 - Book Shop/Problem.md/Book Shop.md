### Problem 12: Book Shop
**Difficulty:** Medium | **Tags:** Dynamic Programming, 0-1 Knapsack

**Problem Statement**

A shop offers `n` books. Book `i` costs `h_i` and contains `s_i` pages. Select a subset of books with a combined cost of at most `x`, maximizing the total number of pages. Each individual book may be purchased at most once.

**Input Format**
* The first line contains the integers `n` and `x` (number of books and budget).
* The second line contains the prices `h_1, ..., h_n`.
* The third line contains the corresponding page counts `s_1, ..., s_n`.

**Output Format**
* Print the maximum number of pages obtainable within the budget.

**Constraints**
* `1 <= n <= 1000`
* `1 <= x <= 100000`
* `1 <= h_i <= 1000`
* `1 <= s_i <= 1000`

**Example**

**Input:**
```text
4 10
4 8 5 3
5 12 8 1
```

**Output:**
```text
13
```

**Explanation:**

Books 1 and 3 cost 9 in total and provide 13 pages. Book 2 alone provides 12 pages, and adding any other book to it exceeds the budget. The other affordable selections do not exceed 13 pages, so 13 is optimal.

**Source:** [Book Shop](https://cses.fi/problemset/task/1158)
