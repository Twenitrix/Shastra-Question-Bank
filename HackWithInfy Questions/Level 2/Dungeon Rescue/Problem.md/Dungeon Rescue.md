# Dungeon Rescue

## Problem Statement

A knight starts in the top-left room `(0, 0)` of an `N` by `M` dungeon and must rescue the princess in the bottom-right room `(N - 1, M - 1)`. At each step, the knight can move only **right** or **down**.

Each room contains an integer value:
- A **negative** integer represents a monster that reduces the knight's health by that amount.
- `0` means an empty room.
- A **positive** integer represents a potion that increases the knight's health by that amount.

The knight's health must stay strictly positive (`>= 1`) at all times, including upon starting and immediately after applying the effects of the starting and ending rooms.

Print the **minimum initial integer health** required so that the knight can reach the princess alive along some valid path.

---

## Input Format

- **Line 1:** Two space-separated integers `N` and `M`
- **Next `N` lines:** `M` space-separated integers representing the dungeon rooms

---

## Output Format

- A single integer representing the minimum initial health needed (`>= 1`).

---

## Constraints

- $1 \le N, M \le 1000$
- $|\text{value}| \le 1000$

---

## Examples

### Example 1
**Input:**
```text
3 3
-2 -3 3
-5 -10 1
10 30 -5
```
**Output:**
```text
7
```
**Explanation:**
Following `Right -> Right -> Down -> Down` with initial health `7`: `7 - 2 = 5 -> 5 - 3 = 2 -> 2 + 3 = 5 -> 5 + 1 = 6 -> 6 - 5 = 1 >= 1`.

---

### Example 2
**Input:**
```text
1 1
5
```
**Output:**
```text
1
```

---

### Example 3
**Input:**
```text
1 3
-1 -1 -1
```
**Output:**
```text
4
```
