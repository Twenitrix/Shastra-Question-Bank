# Alarm Clock

- **Source:** [Codeforces 898D — Alarm Clock](https://codeforces.com/problemset/problem/898/D)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 megabytes

## Problem Statement

Every night Vitalya sets $n$ alarm clocks to make sure he wakes up on time. The $i$-th alarm clock rings at minute $a_i$. All alarm times $a_1, a_2, \dots, a_n$ are **distinct**.

Vitalya wakes up if there exists **any** contiguous segment of $m$ consecutive minutes (i.e., $[t, t + m - 1]$ for some integer $t$) during which at least $k$ alarm clocks ring.

You want Vitalya to sleep through all his alarms. Find the **minimum** number of alarm clocks you must turn off so that no segment of $m$ consecutive minutes contains $k$ or more ringing alarm clocks.

## Input Format

- The first line contains three integers $n$, $m$, and $k$ — the number of alarm clocks, the window length in minutes, and the wake-up threshold.
- The second line contains $n$ distinct integers $a_1, a_2, \dots, a_n$ — the minutes at which the alarm clocks ring.

## Output Format

- Print a single integer — the minimum number of alarm clocks to turn off.

## Constraints

- $1 \le k \le n \le 2 \times 10^5$
- $1 \le m \le 10^6$
- $1 \le a_i \le 10^6$ for all $1 \le i \le n$
- All $a_i$ are pairwise distinct.

## Sample Test Cases

### Sample 1

**Input:**
```text
3 3 2
3 5 1
```

**Output:**
```text
1
```

**Explanation:**
The alarms ring at minutes $1, 3, 5$. The only 3-minute window containing at least $2$ alarms is $[1, 3]$ (minutes $1$ and $3$). Turning off the alarm at minute $3$ leaves alarms at $\{1, 5\}$, which are $4$ minutes apart, so no 3-minute window has $\ge 2$ alarms.

### Sample 2

**Input:**
```text
5 10 3
12 8 18 25 1
```

**Output:**
```text
0
```

**Explanation:**
Sorted times are $[1, 8, 12, 18, 25]$. Every 10-minute interval contains at most $2 < 3$ alarms, so no alarm needs to be turned off.

### Sample 3

**Input:**
```text
6 3 2
1 2 3 4 5 6
```

**Output:**
```text
4
```

**Explanation:**
Any two kept alarms must differ by at least $m = 3$. We can keep at most $2$ alarms (e.g., $\{1, 4\}$), so we must turn off $6 - 2 = 4$ alarms (e.g., $\{2, 3, 5, 6\}$).
