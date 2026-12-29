# Movie Critics

- **Source:** [Codeforces 250C — Movie Critics](https://codeforces.com/problemset/problem/250/C)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 megabytes

## Problem Statement

A movie festival shows $n$ movies in sequence. Each movie belongs to one of $k$ genres numbered $1$ through $k$. Every genre $1, 2, \dots, k$ appears at least once in the schedule $a_1, a_2, \dots, a_n$.

The **stress** of a movie sequence $c_1, c_2, \dots, c_L$ is the number of adjacent pairs with different genres, i.e., the number of indices $i$ ($1 \le i < L$) such that $c_i \neq c_{i+1}$.

You may choose **exactly one** genre $x$ ($1 \le x \le k$) and remove **all** movies of genre $x$ from the sequence (preserving the relative order of all remaining movies).

Find the genre $x$ whose removal minimizes the stress of the remaining sequence. If multiple genres achieve the same minimum stress, output the **smallest** such genre number.

## Input Format

- The first line contains two integers $n$ and $k$ — the number of movies and the number of genres.
- The second line contains $n$ integers $a_1, a_2, \dots, a_n$ — the genre of each movie in order.

## Output Format

- Print a single integer — the smallest genre number $x$ ($1 \le x \le k$) whose complete removal minimizes the resulting stress.

## Constraints

- $1 \le k \le n \le 10^5$
- $1 \le a_i \le k$ for all $1 \le i \le n$
- Every integer from $1$ to $k$ appears in $a$ at least once.

## Sample Test Cases

### Sample 1

**Input:**
```text
10 3
1 1 2 3 2 3 3 1 1 3
```

**Output:**
```text
3
```

**Explanation:**
After compressing consecutive identical genres, the block sequence is `[1, 2, 3, 2, 3, 1, 3]` (initial stress = $6$):
- Removing genre `1` leaves `[2, 3, 2, 3, 3]` → stress `3` (reduction `3`).
- Removing genre `2` leaves `[1, 3, 3, 1, 3]` → stress `3` (reduction `3`).
- Removing genre `3` leaves `[1, 2, 2, 1]` → stress `2` (reduction `4`).

Genre `3` achieves the minimum stress (`2`).

### Sample 2

**Input:**
```text
3 3
1 2 3
```

**Output:**
```text
1
```

**Explanation:**
Removing any single genre reduces the stress from `2` to `1`. The smallest genre number is `1`.

### Sample 3

**Input:**
```text
7 4
1 2 4 2 3 2 1
```

**Output:**
```text
2
```

**Explanation:**
Removing genre `2` leaves `[1, 4, 3, 1]` (stress drops from `6` to `3`, reduction `3`). Every other genre reduces the stress by only `2`.
