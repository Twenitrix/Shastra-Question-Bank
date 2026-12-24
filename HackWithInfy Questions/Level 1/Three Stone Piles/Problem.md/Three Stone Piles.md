# Three Stone Piles

## Problem Statement

There are three piles of stones containing $A$, $B$, and $C$ stones respectively.

In a single **move**, you choose **two different non-empty piles** and remove $1$ stone from each of them (removing a total of $2$ stones per move). You continue making moves until fewer than two piles remain non-empty (at which point no valid move is possible).

Determine the **maximum number of moves** you can perform.

---

## Input Format

- A single line containing three space-separated integers $A$, $B$, and $C$.

---

## Output Format

- Print a single integer: the maximum number of moves possible.

---

## Constraints

- $0 \le A, B, C \le 10^{18}$

---

## Sample Test Cases

### Sample 1

**Input:**
```text
3 3 3
```

**Output:**
```text
4
```

**Explanation:**
One optimal sequence of $4$ moves is:
1. Take from piles $1$ and $2$: `(3, 3, 3)` $\rightarrow$ `(2, 2, 3)`
2. Take from piles $1$ and $3$: `(2, 2, 3)` $\rightarrow$ `(1, 2, 2)`
3. Take from piles $2$ and $3$: `(1, 2, 2)` $\rightarrow$ `(1, 1, 1)`
4. Take from piles $1$ and $2$: `(1, 1, 1)` $\rightarrow$ `(0, 0, 1)`

Now only one pile is non-empty, so we stop after **4** moves.

---

### Sample 2

**Input:**
```text
10 1 1
```

**Output:**
```text
2
```

**Explanation:**
- Move 1: Take from pile $1$ and pile $2$ $\rightarrow$ `(9, 0, 1)`.
- Move 2: Take from pile $1$ and pile $3$ $\rightarrow$ `(8, 0, 0)`.

Only one pile remains non-empty, so the maximum number of moves is **2**.

---

### Sample 3

**Input:**
```text
0 0 5
```

**Output:**
```text
0
```

**Explanation:**
Only one pile is initially non-empty, so **0** moves can be made.
