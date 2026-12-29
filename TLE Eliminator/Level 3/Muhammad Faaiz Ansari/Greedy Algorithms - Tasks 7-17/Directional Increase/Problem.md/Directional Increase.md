# Directional Increase

- **Source:** [Codeforces 1693A — Directional Increase](https://codeforces.com/problemset/problem/1693/A)
- **Time Limit:** 1 second
- **Memory Limit:** 256 megabytes

## Problem Statement

You start with an array of $n$ zeros and a pointer positioned at index $1$ (the first element).

In one operation, you may perform either of the following:

1. If the pointer is **not** at index $n$, **increment** the element at the pointer by $1$, and then move the pointer one position to the **right** ($i \to i + 1$).
2. If the pointer is **not** at index $1$, **decrement** the element at the pointer by $1$, and then move the pointer one position to the **left** ($i \to i - 1$).

Given a target array $a_1, a_2, \dots, a_n$, determine whether it is possible to make the array equal to $a$ after some finite number of operations (possibly zero), such that the pointer **ends back at index $1$**.

## Input Format

The first line contains a single integer $t$ ($1 \le t \le 10^4$) — the number of test cases.

For each test case:
- The first line contains a single integer $n$ ($1 \le n \le 2 \cdot 10^5$) — the length of the array.
- The second line contains $n$ integers $a_1, a_2, \dots, a_n$ ($-10^9 \le a_i \le 10^9$) — the target array.

It is guaranteed that the sum of $n$ over all test cases does not exceed $2 \cdot 10^5$.

## Output Format

For each test case, print `YES` if the target array can be reached with the pointer ending at index $1$, and `NO` otherwise.

## Sample Test Cases

### Sample Input 1
```text
7
2
1 -1
3
1 -1 0
4
2 -1 -1 0
4
1 0 -1 0
3
0 0 0
3
1 -2 1
4
1 -1 1 -1
```

### Sample Output 1
```text
YES
YES
YES
YES
YES
NO
NO
```

### Explanation
1. `[1, -1]`: Move right (`+1` at index 1), then move left (`-1` at index 2). Result `[1, -1]`, pointer at 1.
2. `[1, -1, 0]`: Same as above; index 3 is untouched.
3. `[2, -1, -1, 0]`: Move `1 -> 2 -> 3 -> 2 -> 1`, then `1 -> 2 -> 1`: increments are `[+2, +1, 0, 0]`, decrements are `[0, -2, -1, 0]`, sum is `[2, -1, -1, 0]`.
4. `[1, 0, -1, 0]`: Move `1 -> 2 -> 3 -> 2 -> 1`: increments `[+1, +1, 0, 0]` + decrements `[0, -1, -1, 0]` = `[1, 0, -1, 0]`.
5. `[0, 0, 0]`: Zero operations needed.
6. `[1, -2, 1]`: The prefix sum after index 2 is `1 + (-2) = -1 < 0`, which is impossible because the number of rightward moves across any edge cannot be negative.
7. `[1, -1, 1, -1]`: After the prefix sum hits `0` at index 2, the pointer has stopped traversing across the edge between index 2 and index 3. It cannot start a second disconnected positive segment at index 3.

## Constraints

- $1 \le t \le 10^4$
- $1 \le n \le 2 \cdot 10^5$
- $-10^9 \le a_i \le 10^9$
- $\sum n \le 2 \cdot 10^5$
