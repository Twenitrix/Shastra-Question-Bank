### Problem 10: Boredom
**Difficulty:** Medium | **Tags:** Dynamic Programming, Frequency Counting, House Robber

**Problem Statement**

Alex has a list of `n` positive integers. Selecting an occurrence with value `v` awards `v` points and removes that occurrence along with all remaining occurrences of values `v-1` and `v+1`. Alex can repeat this operation while elements remain. Find the greatest total score he can obtain.

**Input Format**
* The first line contains the number of integers `n`.
* The next line contains the `n` integers `a_1, ..., a_n`.

**Output Format**
* Print the maximum obtainable total score.

**Constraints**
* `1 <= n <= 100000`
* `1 <= a_i <= 100000`

**Example**

**Input:**
```text
9
1 2 1 3 2 2 2 2 3
```

**Output:**
```text
10
```

**Explanation:**

The list contains two 1s, five 2s and two 3s. Choosing value 2 removes all 1s and 3s, so collecting all five 2s earns 10 points. Alternatively, the values 1 and 3 can be collected together for `2*1 + 2*3 = 8` points. The maximum is 10.

**Source:** [Boredom](https://codeforces.com/problemset/problem/455/A)
