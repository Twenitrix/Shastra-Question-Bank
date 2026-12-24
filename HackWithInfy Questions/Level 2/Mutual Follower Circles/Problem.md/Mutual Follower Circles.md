# Mutual Follower Circles

## Problem Statement

On a social platform with `N` users (`1` to `N`), there are `M` directed "follows" relations `U -> V` (meaning user `U` follows user `V`).

A **circle** (Strongly Connected Component) is a maximal set of users such that every user in the circle can reach every other user in the circle by following a directed chain of follow relations (a single user alone also forms a circle).

Print the total **number of circles** and the **size of the largest circle**, separated by a single space.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `M`
- **Next `M` lines:** Two space-separated integers `U` and `V` denoting a directed edge `U -> V`

---

## Output Format

- Two space-separated integers `<num_circles> <largest_circle_size>`.

---

## Constraints

- $1 \le N \le 10^5$
- $0 \le M \le 3 \times 10^5$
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
3 3
```
**Explanation:**
The circles are `{1, 2, 3}` (size `3`), `{4}` (size `1`), and `{5}` (size `1`), giving `3` circles with max size `3`.

---

### Example 2
**Input:**
```text
3 0
```
**Output:**
```text
3 1
```

---

### Example 3
**Input:**
```text
2 2
1 2
2 1
```
**Output:**
```text
1 2
```
