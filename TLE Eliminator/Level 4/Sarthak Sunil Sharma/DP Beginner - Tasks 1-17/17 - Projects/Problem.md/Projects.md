### Problem 17: Projects
**Difficulty:** Medium | **Tags:** Dynamic Programming, Weighted Interval Scheduling, Binary Search

**Problem Statement**

There are `n` projects. For project `i`, you know its first day `a_i`, last day `b_i`, and reward `p_i`. Completing a project requires attending it on every day from `a_i` through `b_i`, inclusive. Select a set of projects such that no day is shared by two selected projects, and maximize the sum of their rewards.

**Input Format**
* The first line contains the number of projects `n`.
* Each of the next `n` lines contains three integers `a_i b_i p_i` (start day, end day, and reward).

**Output Format**
* Print the maximum obtainable total reward.

**Constraints**
* `1 <= n <= 200000`
* `1 <= a_i <= b_i <= 10^9`
* `1 <= p_i <= 10^9`

**Example**

**Input:**
```text
4
2 4 4
3 6 6
6 8 2
5 7 3
```

**Output:**
```text
7
```

**Explanation:**

Project 1 occupies days 2–4 and earns 4. Project 4 occupies days 5–7 and earns 3. They do not overlap, and give 7 in total. Project 2 cannot be combined with project 3 because both include day 6. Checking the other feasible choices gives no reward larger than 7.

**Source:** [Projects](https://cses.fi/problemset/task/1140)
