### Problem 9: Grid Paths I
**Difficulty:** Medium | **Tags:** Dynamic Programming, Grids, Modular Arithmetic

**Problem Statement**

An `n × n` grid contains open cells and traps. Starting at its upper-left cell, count the distinct routes to its lower-right cell that use only rightward or downward moves and never enter a trap. A blocked starting or finishing cell makes the answer zero. Report the count modulo `10^9 + 7`.

**Input Format**
* The first line contains the grid size `n`.
* Each of the following `n` lines is a string of `n` characters. A dot (`.`) represents an open cell, and an asterisk (`*`) represents a trap.

**Output Format**
* Print the number of legal paths from the top-left cell to the bottom-right cell, modulo `10^9 + 7`.

**Constraints**
* `1 <= n <= 1000`
* Each grid character is either `.` or `*`.

**Example**

**Input:**
```text
4
....
.*..
...*
*...
```

**Output:**
```text
3
```

**Explanation:**

The number of paths reaching each cell is shown below, with blocked cells contributing zero paths:

```text
1 1 1 1
1 0 1 2
1 1 2 0
0 1 3 3
```

The final cell has three legal paths entering it, so the answer is 3.

**Source:** [Grid Paths I](https://cses.fi/problemset/task/1638)
