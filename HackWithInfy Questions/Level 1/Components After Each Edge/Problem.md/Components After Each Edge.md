# Components After Each Edge

## Story

A telecom provider is connecting $N$ isolated villages numbered $1$ through $N$. Initially, there are no fiber-optic cables, so each village forms its own connected component (totaling $N$ components).

One by one, $M$ bidirectional cables are installed. The $i$-th cable directly links village $U_i$ and village $V_i$ (redundant cables between already-connected villages or self-loops $U_i = V_i$ may occur).

Immediately after each cable is installed, report the current number of connected components among the $N$ villages.

---

## Input Format

- The first line contains two space-separated integers $N$ and $M$ — the number of villages and the number of cables installed.
- Each of the next $M$ lines contains two space-separated integers $U_i$ and $V_i$ — the endpoints of the $i$-th cable.

---

## Output Format

Print $M$ space-separated integers on a single line, where the $i$-th integer is the number of connected components after installing the first $i$ cables.

---

## Constraints

- $1 \le N, M \le 2 \times 10^5$
- $1 \le U_i, V_i \le N$ for all $1 \le i \le M$

---

## Sample Test Cases

### Sample 1

**Input**
```
5 4
1 2
3 4
2 3
1 4
```

**Output**
```
4 3 2 2
```

**Explanation**
Initially there are $5$ components: $\{1\}, \{2\}, \{3\}, \{4\}, \{5\}$.
1. Edge `(1, 2)` merges $\{1\}$ and $\{2\}$ $\implies 4$ components.
2. Edge `(3, 4)` merges $\{3\}$ and $\{4\}$ $\implies 3$ components.
3. Edge `(2, 3)` merges $\{1, 2\}$ and $\{3, 4\}$ $\implies 2$ components.
4. Edge `(1, 4)`: $1$ and $4$ are already in $\{1, 2, 3, 4\}$, so no merge occurs $\implies 2$ components.

---

### Sample 2

**Input**
```
3 2
1 2
1 2
```

**Output**
```
2 2
```

**Explanation**
The first cable connects $1$ and $2$, reducing components from $3$ to $2$. The second cable is a duplicate between $1$ and $2$, so the component count remains $2$.

---

### Sample 3

**Input**
```
4 1
2 3
```

**Output**
```
3
```

**Explanation**
After installing the single cable `(2, 3)`, the components are $\{1\}, \{2, 3\}, \{4\}$, which is $3$ components.
