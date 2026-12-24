# Rotate and Query

## Problem Statement

An amusement park operates a giant circular Ferris wheel with $N$ passenger cabins arranged in clockwise order and initially numbered from $1$ to $N$. Cabin $i$ carries $A_i$ passengers.

Before opening for inquiries, the operator rotates the entire Ferris wheel **clockwise (to the right) by $K$ positions**, meaning the last $K$ cabins wrap around to the front of the sequence (equivalently, every cabin shifts $K$ steps forward modulo $N$).

After the rotation is complete, the ride attendant receives $Q$ queries. Each query specifies a 1-indexed position $P$ in the rotated arrangement and asks how many passengers are seated in the cabin currently at position $P$.

Answer all $Q$ queries in order.

## Input Format

- The first line contains three space-separated integers $N$, $K$, and $Q$ — the number of cabins, the number of right-rotation steps, and the number of queries.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$ — the passenger counts in the original cabin order.
- The third line contains $Q$ space-separated integers $P_1, P_2, \dots, P_Q$ — the 1-indexed query positions in the rotated arrangement (in general, queries may also span multiple whitespace-separated lines).

## Output Format

Print a single line containing $Q$ space-separated integers — the passenger count at each queried position $P_1, P_2, \dots, P_Q$ after rotating right by $K$ positions.

## Constraints

- $1 \le N, Q \le 10^5$
- $0 \le K \le 10^{18}$
- $1 \le A_i \le 10^9$ for all $1 \le i \le N$
- $1 \le P_j \le N$ for all $1 \le j \le Q$

## Sample Test Cases

### Sample 1

**Input:**
```text
5 2 3
1 2 3 4 5
1 2 5
```

**Output:**
```text
4 5 3
```

**Explanation:**
- Rotating `[1, 2, 3, 4, 5]` right by `2` positions moves the last `2` cabins (`4, 5`) to the front: `[4, 5, 1, 2, 3]`.
- Position `1` -> `4`
- Position `2` -> `5`
- Position `5` -> `3`

### Sample 2

**Input:**
```text
4 8 2
9 8 7 6
1 4
```

**Output:**
```text
9 6
```

**Explanation:**
- Rotating an array of length $4$ right by $K = 8$ places is equivalent to rotating by $8 \bmod 4 = 0$ places, leaving `[9, 8, 7, 6]` unchanged.
- Position `1` -> `9`, position `4` -> `6`.

### Sample 3

**Input:**
```text
1 1000000000 1
42
1
```

**Output:**
```text
42
```

**Explanation:**
- With only $1$ cabin, rotating by any $K$ places keeps `[42]` unchanged. Position `1` -> `42`.
