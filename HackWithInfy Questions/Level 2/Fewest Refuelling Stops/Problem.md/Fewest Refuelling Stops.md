# Fewest Refuelling Stops

## Problem Statement

A truck starts at position `0` on a straight highway with `F` litres of fuel, and one litre lets it travel one kilometre. Its destination is `T` kilometres away.

There are `N` fuel stations along the way; station `i` is at position $P_i$ (given in increasing order) and sells exactly $G_i$ litres, all of which are added to the tank if the truck stops there. The tank has unlimited capacity, and the truck may stop at a station only when it can physically reach it with the fuel on board. Arriving with exactly `0` fuel left at a station or at the destination is allowed.

Print the minimum number of stops needed to reach the destination, or `-1` if it cannot be reached.

---

## Input Format

- **Line 1:** Three space-separated integers `T`, `F`, and `N`
- **Next `N` lines:** Two space-separated integers $P_i$ and $G_i$

---

## Output Format

- A single integer representing the minimum number of refuelling stops, or `-1` if impossible.

---

## Constraints

- $1 \le T, F \le 10^9$
- $0 \le N \le 500$
- $1 \le P_i < T$ (in increasing order)
- $1 \le G_i \le 10^9$

---

## Examples

### Example 1
**Input:**
```text
100 10 4
10 60
20 30
30 30
60 40
```
**Output:**
```text
2
```
**Explanation:**
Start with 10L $\to$ reach station at 10 km (`0L` left), refuel `+60L` (stop 1) $\to$ reach 60 km (`10L` left), refuel `+40L` (stop 2) $\to$ reach destination at 100 km (`10L` left).

---

### Example 2
**Input:**
```text
1 1 0
```
**Output:**
```text
0
```

---

### Example 3
**Input:**
```text
100 1 1
10 100
```
**Output:**
```text
-1
```
