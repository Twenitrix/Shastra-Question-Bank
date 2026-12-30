### Problem 21: By Elevator or Stairs?
**Difficulty:** Medium | **Tags:** Dynamic Programming, Shortest Paths, State Compression

**Problem Statement**

A building has `n` floors, numbered 1 through `n`. Between floors `i` and `i+1`, using the stairs takes `a_i` time units, and traveling by elevator takes `b_i`. These edge costs are the same in both directions. Each new elevator ride incurs an additional fixed overhead `c` regardless of how many floors are traveled during that ride.

Starting at floor 1, find the minimum total time to reach each floor independently. You may combine any number of stair segments and elevator rides.

**Input Format**
* The first line contains two integers `n` and `c`.
* The second line contains `n-1` stair times `a_1, ..., a_(n-1)`.
* The third line contains `n-1` elevator travel times `b_1, ..., b_(n-1)`.

**Output Format**
* Print `n` space-separated integers. The `i`th value is the minimum time to reach floor `i` from floor 1.

**Constraints**
* `2 <= n <= 200000`
* `1 <= c <= 1000`
* `1 <= a_i,b_i <= 1000`

**Example**

**Input:**
```text
10 2
7 6 18 6 16 18 1 17 17
6 9 3 10 9 1 10 1 5
```

**Output:**
```text
0 7 13 18 24 35 36 37 40 45
```

**Explanation:**

The minimum time for floor 1 is 0. Floor 2 costs 7 by stairs or 8 by elevator, so its answer is 7. At floor 3 the stair-only time is 13. Boarding at floor 3 and riding to floor 4 costs 2+3 more time units, giving 18, better than another stair segment. Continuing the two-state transitions for all floors yields the listed times.

**Source:** [By Elevator or Stairs?](https://codeforces.com/problemset/problem/1249/E)
