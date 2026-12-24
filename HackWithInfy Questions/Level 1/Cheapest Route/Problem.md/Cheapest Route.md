# Cheapest Route

## Story

A logistics company operates a transport network of $N$ cities numbered $1$ through $N$, connected by $M$ bidirectional highways. The $i$-th highway connects cities $U_i$ and $V_i$ and has a toll cost $W_i$. Multiple highways may exist between the same pair of cities, and a highway may even connect a city to itself.

A delivery truck starts in city $1$ and needs to reach city $N$ with the **minimum possible total toll cost**.

Find the minimum total toll cost from city $1$ to city $N$, or output `-1` if city $N$ cannot be reached from city $1$.

---

## Input Format

- The first line contains two space-separated integers $N$ and $M$ — the number of cities and the number of highways.
- Each of the next $M$ lines contains three space-separated integers $U_i$, $V_i$, and $W_i$ — a bidirectional highway between $U_i$ and $V_i$ with toll cost $W_i$.

---

## Output Format

Print a single integer — the minimum total toll cost from city $1$ to city $N$, or `-1` if no route exists.

---

## Constraints

- $1 \le N \le 10^5$
- $0 \le M \le 2 \times 10^5$
- $1 \le U_i, V_i \le N$
- $1 \le W_i \le 10^9$

---

## Sample Test Cases

### Sample 1

**Input**
```
5 6
1 2 2
1 3 4
2 3 1
2 4 7
3 5 3
4 5 1
```

**Output**
```
6
```

**Explanation**
The cheapest route from city $1$ to city $5$ is $1 \to 2 \to 3 \to 5$, with total cost $2 + 1 + 3 = 6$. (The direct path via $1 \to 3 \to 5$ costs $4 + 3 = 7$, and $1 \to 2 \to 4 \to 5$ costs $2 + 7 + 1 = 10$.)

---

### Sample 2

**Input**
```
3 1
1 2 5
```

**Output**
```
-1
```

**Explanation**
City $3$ has no connecting highways, so it is unreachable from city $1$. Thus, the output is `-1`.

---

### Sample 3

**Input**
```
1 0
```

**Output**
```
0
```

**Explanation**
The starting city $1$ is already the destination city $N = 1$, so the minimum cost is $0$.
