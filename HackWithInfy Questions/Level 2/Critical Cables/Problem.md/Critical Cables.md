# Critical Cables

## Problem Statement

A data centre has `N` servers (`1` to `N`) joined by `M` two-way cables. There may be multiple parallel cables between the same pair of servers, and no cable connects a server to itself.

A cable is called **critical** (a bridge) if removing it increases the number of disconnected components in the network.

Find all critical cables. Print the total number of critical cables on the first line, followed by each critical cable as two server numbers `(smaller, larger)`, sorted in increasing lexicographical order.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `M`
- **Next `M` lines:** Two space-separated integers `U` and `V` describing a two-way cable

---

## Output Format

- **Line 1:** Integer `C` (number of critical cables)
- **Next `C` lines:** Two space-separated integers `a b` (`a < b`), sorted in increasing order by `a` then `b`

---

## Constraints

- $1 \le N \le 10^5$
- $0 \le M \le 2 \times 10^5$
- $1 \le U, V \le N$, $U \ne V$ (parallel edges allowed; no self-loops)

---

## Examples

### Example 1
**Input:**
```text
5 5
1 2
2 3
3 1
3 4
4 5
```
**Output:**
```text
2
3 4
4 5
```
**Explanation:**
Cables `(1, 2)`, `(2, 3)`, `(3, 1)` form a cycle so none is critical. Removing `(3, 4)` or `(4, 5)` splits the network into two components.

---

### Example 2
**Input:**
```text
4 4
1 2
2 3
3 4
4 1
```
**Output:**
```text
0
```

---

### Example 3
**Input:**
```text
2 2
1 2
1 2
```
**Output:**
```text
0
```
**Explanation:**
Two parallel cables connect servers `1` and `2`; removing either leaves them connected by the other.
