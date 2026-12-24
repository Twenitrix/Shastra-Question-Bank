# Single Points of Failure

## Problem Statement

In a communication network of `N` routers (`1` to `N`) and `M` two-way links, a router is called a **single point of failure** (articulation point) if shutting it down (removing the router together with all of its incident links) splits the remaining routers into **more** disconnected groups than existed before.

Find all single points of failure. Print how many there are on the first line, and on the next line (**only if there is at least one**) print their router numbers in increasing order separated by spaces.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `M`
- **Next `M` lines:** Two space-separated integers `U` and `V` denoting a two-way link between routers `U` and `V`

---

## Output Format

- **Line 1:** Integer `C` (number of critical routers)
- **Line 2 (only if `C > 0`):** `C` space-separated integers representing the critical router numbers in strictly increasing order

---

## Constraints

- $1 \le N \le 10^5$
- $0 \le M \le 2 \times 10^5$
- $1 \le U, V \le N$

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
```
**Explanation:**
Removing router `3` splits `{1, 2}` from `{4, 5}`, and removing router `4` splits `{1, 2, 3}` from `{5}`.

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
3 2
1 2
2 3
```
**Output:**
```text
1
2
```
