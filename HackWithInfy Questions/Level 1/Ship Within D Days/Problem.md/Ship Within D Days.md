# Ship Within D Days

## Story

A coastal logistics hub dispatches cargo containers along a conveyor belt to a waiting freighter. There are $N$ packages lined up on the conveyor belt, where the $i$-th package has weight $W_i$. Because the conveyor belt feeds directly into the loading bay, the packages must be loaded onto the ship in the exact order they arrive—you cannot reorder or split any package.

The freighter departs once every day for $D$ consecutive days. Each day, the dock crew loads consecutive packages from the front of the remaining line onto the ship until adding the next package would exceed the ship's maximum weight capacity $C$. Every package must be shipped within $D$ days, which requires at least $C \ge \max(W_i)$ so that no single package is too heavy to load.

To minimize chartering costs, the logistics company wants to hire the smallest-capacity ship that can still deliver all $N$ packages within $D$ days. Determine this minimum required capacity.

## Input Format

- The first line contains two space-separated integers $N$ and $D$ — the number of packages and the number of days available.
- The second line contains $N$ space-separated integers $W_1, W_2, \dots, W_N$ — the weights of the packages in order.

## Output Format

Print a single integer — the minimum weight capacity of the ship required to deliver all packages within $D$ days.

## Constraints

- $1 \le D \le N \le 10^5$
- $1 \le W_i \le 10^4$

## Sample Test Cases

### Sample 1

**Input**
```text
10 5
1 2 3 4 5 6 7 8 9 10
```

**Output**
```text
15
```

**Explanation**
With a ship capacity of `15`, all `10` packages can be shipped in `5` days:
- Day 1: `1, 2, 3, 4, 5` (total weight `15`)
- Day 2: `6, 7` (total weight `13`)
- Day 3: `8` (total weight `8`)
- Day 4: `9` (total weight `9`)
- Day 5: `10` (total weight `10`)

If the capacity were `14`, we would need at least `6` days because `{1..4}` (`10`), `{5, 6}` (`11`), `{7}` (`7`), `{8}` (`8`), `{9}` (`9`), `{10}` (`10`) takes `6` days. Thus, `15` is the minimum valid capacity.

### Sample 2

**Input**
```text
5 1
3 2 2 4 1
```

**Output**
```text
12
```

**Explanation**
Since $D = 1$, all packages must be shipped together on the single day. The required capacity is the sum of all weights: $3 + 2 + 2 + 4 + 1 = 12$.

### Sample 3

**Input**
```text
3 3
9 8 7
```

**Output**
```text
9
```

**Explanation**
With $D = 3$ days for $3$ packages, each package can be shipped on its own day. The ship only needs to be strong enough to carry the heaviest single package, which has weight `9`.
