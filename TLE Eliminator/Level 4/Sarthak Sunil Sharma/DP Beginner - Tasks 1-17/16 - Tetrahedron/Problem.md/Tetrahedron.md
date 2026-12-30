### Problem 16: Tetrahedron
**Difficulty:** Medium | **Tags:** Dynamic Programming, Matrix Exponentiation, Graphs

**Problem Statement**

Consider the four vertices A, B, C and D of a tetrahedron, with an edge between each pair of different vertices. An ant starts at D and must traverse one edge on each step, so it cannot stay at its current vertex. Count the distinct walks of exactly `n` steps that end back at D. Return the answer modulo `1000000007`.

**Input Format**
* A single line contains the required walk length `n`.

**Output Format**
* Print the number of length-`n` walks from D to D, modulo `10^9 + 7`.

**Constraints**
* `1 <= n <= 10000000`

**Example**

**Input:**
```text
2
```

**Output:**
```text
3
```

**Explanation:**

On the first move, the ant can go to A, B or C. Its second move must return to D. These are the three possible two-step walks, so the answer is 3.

**Source:** [Tetrahedron](https://codeforces.com/problemset/problem/166/E)
