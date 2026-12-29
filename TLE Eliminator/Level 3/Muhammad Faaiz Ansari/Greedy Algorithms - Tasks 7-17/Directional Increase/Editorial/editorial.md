# Editorial: Directional Increase (Codeforces 1693A)

## Intuition

Think of the pointer movement as a walk on the line graph $1 - 2 - 3 - \dots - n$ that starts and ends at vertex $1$.

For each edge $(i, i + 1)$ ($1 \le i \le n - 1$), let:
- $r_i$ be the number of times the pointer moves **right** across edge $(i, i+1)$ (which adds $+1$ to $a_i$).
- $l_i$ be the number of times the pointer moves **left** across edge $(i, i+1)$ (which adds $-1$ to $a_{i+1}$).

Because the pointer **starts and ends at index $1$**, every time it crosses edge $(i, i+1)$ to the right, it must eventually cross it back to the left! Therefore:

$$r_i = l_i \ge 0 \quad \text{for every } 1 \le i \le n - 1$$

Now express every element of $a$ in terms of $r_i$:
- $a_1 = r_1$
- $a_2 = r_2 - r_1$
- $a_3 = r_3 - r_2$
- $\dots$
- $a_k = r_k - r_{k-1}$
- $a_n = -r_{n-1}$

Summing the first $i$ equations telescopes cleanly into the **prefix sum**:

$$P_i = \sum_{j=1}^{i} a_j = r_i \quad (1 \le i \le n - 1), \qquad P_n = \sum_{j=1}^{n} a_j = 0$$

So the prefix sums literally tell us **how many times each edge is crossed**!

---

## Brute-Force vs Optimal Approach

- **Brute Force:** Simulating pointer walks is completely infeasible for $n = 2 \cdot 10^5$ and $|a_i| \le 10^9$.
- **Optimal Approach:** Compute running prefix sums `pref` in a single pass and check the exact necessary and sufficient conditions:
  1. **Non-negativity:** Every $P_i \ge 0$ (cannot traverse an edge a negative number of times).
  2. **Final sum is zero:** $P_n = 0$ (pointer returns to index $1$).
  3. **Connectivity (no non-zero tail after zero):** Once $P_i = 0$ for some $i$, all subsequent prefix sums $P_{i+1}, \dots, P_n$ must also be $0$ (if edge $(i, i+1)$ is traversed $0$ times, the pointer can **never** enter vertices $i+1, \dots, n$).

---

## Step-by-Step Proof

1. **Necessity:**
   - As derived above, $r_i = P_i$ for $1 \le i \le n - 1$ and $P_n = 0$.
   - Since $r_i$ is a count of moves, $P_i \ge 0$ for all $i$.
   - If $P_i = 0$, then $r_i = l_i = 0$, meaning edge $(i, i+1)$ is never crossed. Because the graph is a path and the pointer starts at vertex $1 \le i$, it can never reach any vertex $j > i$, so $r_j = P_j = 0$ for all $j > i$.

2. **Sufficiency (constructive proof):**
   - Suppose $P_1, P_2, \dots, P_k > 0$ and $P_{k+1} = \dots = P_n = 0$ (with $k = 0$ meaning the array is all zeros, requiring $0$ moves).
   - We can realize $r_1 = P_1, \dots, r_k = P_k$ by induction on $k$ (or by a simple Eulerian tour / DFS on the multigraph with $r_i$ rightward and $r_i$ leftward directed edges between $i$ and $i+1$):
     - Every vertex has in-degree equal to out-degree ($r_i + r_{i-1}$ each, setting $r_0 = r_k = 0$).
     - Because $r_1, \dots, r_k \ge 1$, the subgraph on vertices $\{1, 2, \dots, k+1\}$ is strongly connected!
     - By Euler's theorem, there exists a closed directed trail starting and ending at vertex $1$ that uses every edge $(i \to i+1)$ exactly $r_i$ times and every edge $(i+1 \to i)$ exactly $r_i$ times.
   - Following this closed trail produces the exact array $a$ and leaves the pointer at vertex $1$.

---

## Dry-Run Example

- `a = [2, -1, -1, 0]`:
  - `pref`: `2, 1, 0, 0`. Never negative, hits `0` at index 3, stays `0` $\implies$ `YES`.
- `a = [1, 0, -1, 0]`:
  - `pref`: `1, 1, 0, 0`. Never negative, hits `0` at index 3, stays `0` $\implies$ `YES`.
- `a = [1, -1, 1, -1]`:
  - `pref`: `1, 0 (seenZero=true), 1 (FAIL!), 0` $\implies$ `NO`.
- `a = [1, -2, 1]`:
  - `pref`: `1, -1 (FAIL!), 0` $\implies$ `NO`.
- `a = [0]`:
  - `pref`: `0`. Never negative, ends at `0` $\implies$ `YES`.

---

## Edge-Case Analysis

1. **Integer overflow:** With $n = 2 \cdot 10^5$ and $|a_i| = 10^9$, the prefix sum can reach $\pm 2 \cdot 10^{14}$, which overflows 32-bit `int`. Always use `long`.
2. **Array of length $n = 1$:** Only `[0]` is `YES`; any non-zero single element is `NO`.
3. **All zeros:** `pref` hits `0` immediately at index 1 and stays `0` forever $\implies$ `YES`.
4. **Do not stop reading early:** When an invalid condition is detected mid-array, keep reading the remaining integers of the current test case before proceeding to the next test case!
5. **Zeros *inside* `a` are fine!** Notice `[1, 0, -1, 0]` has `a[1] == 0`, which is **valid** because `pref[1] == 1 > 0`. The condition is on the **prefix sums**, not on individual elements `a[i]`.

---

## Complexity Analysis

- **Time Complexity:** $O(n)$ per test case, $O(\sum n)$ overall.
- **Space Complexity:** $O(1)$ auxiliary space (streaming prefix sum without storing the array).

---

## Code Walk-Through

In `Solution.java`:
- Fast byte-buffered `FastScanner` reads `t`, then for each test case streams all `n` integers as `long`.
- Tracks `long pref = 0L`, `boolean seenZero = false`, and `boolean ok = true`.
- Updates `pref += fs.nextLong()`, checks `pref < 0L` and `seenZero && pref != 0L`, and sets `seenZero = true` when `pref == 0L`.
- Appends `"YES\n"` iff `ok && pref == 0L`, else `"NO\n"`.
