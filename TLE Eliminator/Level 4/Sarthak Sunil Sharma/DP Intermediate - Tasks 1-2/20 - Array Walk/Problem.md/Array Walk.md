### Problem 20: Array Walk
**Difficulty:** Medium | **Tags:** Dynamic Programming, State Compression, Arrays

**Problem Statement**

For each query you are given an array of `n` positive integers. Start at its first element, initially scoring that element's value. Perform exactly `k` moves, each traveling one position to the right or left, without leaving the array. Whenever a position is reached, add its value to the score, even if it was visited before. At most `z` moves may go left, and two successive left moves are forbidden. Find the maximum possible score.

**Input Format**
* The first line contains the number of queries `t`.
* Each query begins with three integers `n k z`, the length, total moves, and maximum left moves.
* The following line contains the array `a_1, ..., a_n`.

**Output Format**
* For each query, print its maximum achievable score on a separate line.

**Constraints**
* `1 <= t <= 10000`
* `2 <= n <= 100000`
* `1 <= k <= n-1`
* `0 <= z <= min(5,k)`
* `1 <= a_i <= 10000`
* The total of all `n` values within one input file is at most 300000.

**Example**

**Input:**
```text
4
5 4 0
1 5 4 3 2
5 4 1
1 5 4 3 2
5 4 4
10 20 30 40 50
10 7 3
4 6 8 2 9 9 7 4 10 9
```

**Output:**
```text
15
19
150
56
```

**Explanation:**

* Query 1: Four right moves collect all values, totaling 15.
* Query 2: The moves R,R,L,R visit indices 1,2,3,2,3 and score 19.
* Query 3: Four right moves collect 150; leftward detours cannot improve on the increasing array.
* Query 4: The moves R,R,R,R,R,L,R collect the values 4,6,8,2,9,9,9,9 for a score of 56. The DP enumerates every legal state to confirm the optimum.

**Source:** [Array Walk](https://codeforces.com/problemset/problem/1389/B)
