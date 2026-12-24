### Problem: Staircase with 1, 2 or 3 Steps
**Difficulty:** Easy-Medium | **Tags:** Dynamic Programming, Precomputation, Modular Arithmetic

**Problem Statement**
An autonomous warehouse robot starts at step $0$ (the ground floor) and needs to climb a staircase to reach step $N$ at the top.

In a single move, the robot's actuator allows it to climb **1 step**, **2 steps**, or **3 steps** upward. Two sequences of moves are considered distinct if they differ in the order or size of steps taken (for example, `1 + 2` and `2 + 1` are different ways).

You are given $Q$ independent queries, each specifying a staircase height $N$. For each query, compute the total number of distinct ways the robot can reach step $N$, modulo $10^9 + 7$ (`1000000007`).

**Input Format**
* The first line contains a single integer $Q$, the number of queries.
* Each of the next $Q$ lines contains a single integer $N$.

**Output Format**
* Print $Q$ lines, each containing a single integer: the number of distinct ways to climb $N$ steps modulo $1000000007$.

**Constraints**
* $1 \le Q \le 10^5$
* $1 \le N \le 10^6$

**Example 1**
**Input:**
```text
3
1
4
10
```

**Output:**
```text
1
7
274
```

**Explanation:**
* For $N = 1$: `[1]` $\to$ **1** way.
* For $N = 4$: the 7 ways are `[1,1,1,1]`, `[1,1,2]`, `[1,2,1]`, `[2,1,1]`, `[2,2]`, `[1,3]`, `[3,1]` $\to$ **7** ways.
* For $N = 10$: there are **274** distinct step sequences.

---

**Example 2**
**Input:**
```text
2
2
3
```

**Output:**
```text
2
4
```

**Explanation:**
* For $N = 2$: `[1,1]` and `[2]` $\to$ **2** ways.
* For $N = 3$: `[1,1,1]`, `[1,2]`, `[2,1]`, `[3]` $\to$ **4** ways.

---

**Example 3**
**Input:**
```text
1
30
```

**Output:**
```text
53798080
```

**Explanation:**
Following the recurrence $\text{ways}(n) = \text{ways}(n-1) + \text{ways}(n-2) + \text{ways}(n-3)$ up to $N = 30$, we obtain `53798080` modulo `1000000007`.
