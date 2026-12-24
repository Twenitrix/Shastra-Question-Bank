# How Many Fastest Routes

## Problem Statement

A delivery network has `N` depots (`1` to `N`) and `M` two-way roads, each with a positive travel time `W`. A courier travels from depot `1` to depot `N`.

The company wants:
1. The **shortest possible total travel time** from depot `1` to depot `N`.
2. The **number of different routes** achieving that shortest travel time modulo `1000000007` ($10^9 + 7$).

Two routes are considered different if they use a different sequence of roads (parallel roads between the same pair of depots count as distinct roads). Print the shortest time and the count separated by a single space, or `-1` if depot `N` is unreachable.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `M`
- **Next `M` lines:** Three space-separated integers `U`, `V`, and `W` denoting a two-way road between `U` and `V` with travel time `W`

---

## Output Format

- Two space-separated integers `<shortest_time> <ways>`, or `-1` if depot `N` cannot be reached from depot `1`.

---

## Constraints

- $1 \le N \le 10^5$
- $0 \le M \le 2 \times 10^5$
- $1 \le U, V \le N$
- $1 \le W \le 10^9$

---

## Examples

### Example 1
**Input:**
```text
4 5
1 2 1
1 3 1
2 4 1
3 4 1
2 3 5
```
**Output:**
```text
2 2
```
**Explanation:**
Shortest time is `2`, achieved by two routes: `1 -> 2 -> 4` and `1 -> 3 -> 4`.

---

### Example 2
**Input:**
```text
3 1
1 2 4
```
**Output:**
```text
-1
```

---

### Example 3
**Input:**
```text
1 0
```
**Output:**
```text
0 1
```
