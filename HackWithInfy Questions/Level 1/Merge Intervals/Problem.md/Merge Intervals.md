# Merge Intervals

## Story

A server monitoring system logs $N$ active maintenance windows as closed time intervals $[L_i, R_i]$ ($1 \le i \le N$). Two intervals $[L_1, R_1]$ and $[L_2, R_2]$ (with $L_1 \le L_2$) are considered overlapping if they share at least one point in common—including touching at an endpoint ($R_1 = L_2$), i.e., $L_2 \le R_1$.

Whenever intervals overlap (directly or transitively), they must be consolidated into a single minimal covering interval $[\min L, \max R]$.

Compute the consolidated list of disjoint intervals, print the total number of merged intervals, and then output them sorted in ascending order of their start time.

---

## Input Format

- The first line contains a single integer $N$ — the number of intervals.
- Each of the next $N$ lines contains two space-separated integers $L_i$ and $R_i$ — the start and end times of the $i$-th interval.

---

## Output Format

- On the first line, print a single integer $C$ — the number of merged intervals.
- On each of the next $C$ lines, print two space-separated integers $L$ and $R$ — the merged intervals sorted in strictly increasing order of $L$.

---

## Constraints

- $1 \le N \le 10^5$
- $0 \le L_i \le R_i \le 10^9$ for all $1 \le i \le N$

---

## Sample Test Cases

### Sample 1

**Input**
```
4
1 3
2 6
8 10
15 18
```

**Output**
```
3
1 6
8 10
15 18
```

**Explanation**
Intervals $[1, 3]$ and $[2, 6]$ overlap since $2 \le 3$, so they merge into $[1, 6]$. The intervals $[8, 10]$ and $[15, 18]$ do not overlap with any other interval. Thus, $3$ merged intervals remain: $[1, 6]$, $[8, 10]$, and $[15, 18]$.

---

### Sample 2

**Input**
```
3
1 4
4 5
0 0
```

**Output**
```
2
0 0
1 5
```

**Explanation**
After sorting by start time, the intervals are $[0, 0]$, $[1, 4]$, and $[4, 5]$.
- $[0, 0]$ does not touch $[1, 4]$ ($0 < 1$).
- $[1, 4]$ and $[4, 5]$ touch at endpoint $4$ ($4 \le 4$), so they merge into $[1, 5]$.
Thus, the $2$ merged intervals are $[0, 0]$ and $[1, 5]$.

---

### Sample 3

**Input**
```
1
5 5
```

**Output**
```
1
5 5
```

**Explanation**
There is only a single degenerate interval $[5, 5]$, so the output consists of $1$ interval: `5 5`.
