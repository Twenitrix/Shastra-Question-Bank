# Easy Assembly

- **Source:** [Codeforces 1773E — Easy Assembly](https://codeforces.com/problemset/problem/1773/E)
- **Time Limit:** 3 seconds
- **Memory Limit:** 1024 megabytes

## Problem Statement

You are given $n$ towers built from rectangular blocks. Each block has a unique positive integer size. The $i$-th tower consists of $k_i$ blocks listed **from top to bottom**: $b_{i,1}, b_{i,2}, \dots, b_{i,k_i}$.

All block sizes across all towers are **pairwise distinct**.

You want to rearrange all blocks into a **single** tower whose block sizes strictly increase from top to bottom (i.e., sorted in ascending order from top to bottom).

You can perform two types of operations:

1. **Split:** Take any tower with at least two blocks and split it between two adjacent blocks into two towers (preserving the internal top-to-bottom order of each part).
2. **Combine:** Take any two towers and place one entirely on top of the other (preserving the internal top-to-bottom order of each tower).

Find the minimum number of **splits** and the minimum number of **combines** needed to build the single target tower. Note that you first minimize the number of splits, and among solutions minimizing splits, find the number of combines (in fact, any valid sequence with $s$ splits uses $n + s - 1$ combines).

## Input Format

The first line contains a single integer $n$ ($1 \le n \le 10^4$) — the number of towers.

Each of the next $n$ lines describes one tower:
- An integer $k_i$ ($k_i \ge 1$) — the number of blocks in the $i$-th tower,
- Followed by $k_i$ integers $b_{i,1}, b_{i,2}, \dots, b_{i,k_i}$ ($1 \le b_{i,j} \le 10^9$) — the block sizes from top to bottom.

All block sizes across all towers are distinct, and $\sum_{i=1}^{n} k_i \le 10^4$.

## Output Format

Print two space-separated integers: `s c` — the minimum number of splits and the minimum number of combines.

## Sample Test Cases

### Sample Input 1
```text
3
3 1 2 5
2 3 4
1 6
```

### Sample Output 1
```text
1 3
```

### Explanation 1
The target single tower from top to bottom is `[1, 2, 3, 4, 5, 6]`.
- Split tower `[1, 2, 5]` between `2` and `5` into `[1, 2]` and `[5]` (1 split).
- Combine `[1, 2]` + `[3, 4]` + `[5]` + `[6]` into `[1, 2, 3, 4, 5, 6]` (3 combines).

### Sample Input 2
```text
2
2 2 1
2 4 3
```

### Sample Output 2
```text
2 3
```

### Explanation 2
The target tower is `[1, 2, 3, 4]`.
- Split `[2, 1]` into `[2]` and `[1]` (1 split).
- Split `[4, 3]` into `[4]` and `[3]` (1 split).
- Combine `[1]`, `[2]`, `[3]`, `[4]` into `[1, 2, 3, 4]` (3 combines).

## Constraints

- $1 \le n \le 10^4$
- $k_i \ge 1$
- $1 \le b_{i,j} \le 10^9$
- All $b_{i,j}$ are pairwise distinct
- $\sum_{i=1}^{n} k_i \le 10^4$
