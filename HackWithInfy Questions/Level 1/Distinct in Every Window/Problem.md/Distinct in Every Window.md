# Distinct in Every Window

## Problem Statement

You are given an array $A$ consisting of $N$ integers $A_1, A_2, \dots, A_N$, along with an integer $K$ representing a window size.

Consider every contiguous subarray (window) of length $K$ moving from left to right across the array:
$$[A_1, \dots, A_K], \quad [A_2, \dots, A_{K+1}], \quad \dots, \quad [A_{N-K+1}, \dots, A_N]$$

For each of the $N - K + 1$ windows, determine the number of **distinct** integer values present inside that window.

---

## Input Format

- The first line contains two space-separated integers $N$ and $K$.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$.

---

## Output Format

- Print $N - K + 1$ space-separated integers on a single line, where the $i$-th integer is the count of distinct values in the $i$-th window from left to right.

---

## Constraints

- $1 \le K \le N \le 2 \times 10^5$
- $1 \le A_i \le 10^9$

---

## Sample Test Cases

### Sample 1

**Input:**
```text
7 3
1 2 1 3 4 2 3
```

**Output:**
```text
2 3 3 3 3
```

**Explanation:**
The $7 - 3 + 1 = 5$ windows of size $K = 3$ are:
1. `[1, 2, 1]` $\rightarrow$ distinct values `{1, 2}` $\rightarrow$ **2**
2. `[2, 1, 3]` $\rightarrow$ distinct values `{1, 2, 3}` $\rightarrow$ **3**
3. `[1, 3, 4]` $\rightarrow$ distinct values `{1, 3, 4}` $\rightarrow$ **3**
4. `[3, 4, 2]` $\rightarrow$ distinct values `{2, 3, 4}` $\rightarrow$ **3**
5. `[4, 2, 3]` $\rightarrow$ distinct values `{2, 3, 4}` $\rightarrow$ **3**

---

### Sample 2

**Input:**
```text
4 4
5 5 5 5
```

**Output:**
```text
1
```

**Explanation:**
There is only one window `[5, 5, 5, 5]`, which contains only **1** distinct value (`5`).

---

### Sample 3

**Input:**
```text
5 1
1 2 3 4 5
```

**Output:**
```text
1 1 1 1 1
```

**Explanation:**
Every window of length $1$ contains a single element, so each window has **1** distinct value.
