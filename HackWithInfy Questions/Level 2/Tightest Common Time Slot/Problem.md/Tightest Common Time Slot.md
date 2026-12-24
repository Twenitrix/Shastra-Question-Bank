# Tightest Common Time Slot

## Problem Statement

`K` departments each publish a list of free time slots (represented as integers). A meeting organiser wants to choose a closed time interval `[L, R]` such that every department has at least one of its free slots inside `[L, R]`.

Among all valid intervals, she wants the **narrowest** one (smallest $R - L$). If several valid intervals have the same minimum width, she picks the one with the **smaller `L`**.

Print `L` and `R` separated by a single space.

---

## Input Format

- **Line 1:** Integer `K` (number of departments)
- **Next `K` lines:** Integer `M` (number of slots for this department) followed by `M` space-separated integers representing the department's free time slots

---

## Output Format

- Two space-separated integers `L R`.

---

## Constraints

- $2 \le K \le 3500$
- $1 \le \sum M \le 10^5$ (with $M \ge 1$ for every department)
- $|\text{slot}| \le 10^5$

---

## Examples

### Example 1
**Input:**
```text
3
5 4 10 15 24 26
4 0 9 12 20
4 5 18 22 30
```
**Output:**
```text
20 24
```
**Explanation:**
The interval `[20, 24]` contains `24` (dept 1), `20` (dept 2), and `22` (dept 3). Its width is $24 - 20 = 4$, which is the narrowest possible.

---

### Example 2
**Input:**
```text
2
1 5
1 5
```
**Output:**
```text
5 5
```

---

### Example 3
**Input:**
```text
2
3 1 2 3
3 4 5 6
```
**Output:**
```text
3 4
```
**Explanation:**
Width is $4 - 3 = 1$, containing `3` from dept 1 and `4` from dept 2.
