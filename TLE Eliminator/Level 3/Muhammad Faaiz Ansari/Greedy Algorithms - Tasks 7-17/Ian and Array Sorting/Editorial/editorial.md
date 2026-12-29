# Editorial: Ian and Array Sorting (Codeforces 1815A)

## Intuition

Trying to directly track the values of $a_i$ is awkward because adding $+1$ or $-1$ to a pair $(a_i, a_{i+1})$ can move elements arbitrarily far into positive or negative territory. Whenever an operation adds the same value to two adjacent elements, **look at the adjacent differences**:

$$d_i = a_{i+1} - a_i \quad (1 \le i \le n - 1)$$

The array is non-decreasing if and only if every $d_i \ge 0$.

Now observe how a single operation on pair $(i, i+1)$ with delta $v \in \{+1, -1\}$ affects the difference array:
- $d_{i-1}$ increases by $+v$ (if $i > 1$),
- $d_i$ is **unchanged** (both $a_i$ and $a_{i+1}$ change by $v$),
- $d_{i+1}$ decreases by $-v$ (if $i < n - 1$).

This instantly decouples the problem into **odd-indexed** and **even-indexed** differences!

---

## Brute-Force vs Optimal Approach

- **Brute Force / Search:** Searching over sequences of $+1/-1$ operations on pairs is infeasible since elements can grow without bound and $n$ reaches $3 \cdot 10^5$.
- **Optimal Approach:** Classify the problem by the parity of $n$:
  - If $n$ is **odd**, the answer is always `YES`.
  - If $n$ is **even**, compute the alternating sum of differences:
    $$\text{altSum} = \sum_{k=0}^{n/2 - 1} (a_{2k+1} - a_{2k}) = d_1 + d_3 + \dots + d_{n-1}$$
    (using 0-based indexing). The answer is `YES` if and only if $\text{altSum} \ge 0$.

---

## Step-by-Step Proof

1. **Independence of parity groups:** Every interior operation on $(i, i+1)$ ($2 \le i \le n-2$) adds $+v$ to $d_{i-1}$ and $-v$ to $d_{i+1}$. Note that $(i-1)$ and $(i+1)$ have the same parity. Therefore, value can be transferred freely between any two differences of the same parity without disturbing any other difference.

2. **Boundary operations:**
   - Operating on $(1, 2)$ changes **only** $d_2$ by $-v$ (there is no $d_0$).
   - Operating on $(n-1, n)$ changes **only** $d_{n-2}$ by $+v$ (there is no $d_n$).

3. **Case 1: $n$ is odd.**
   - $d_2$ is even, so operating on $(1, 2)$ can freely change the sum of all **even-indexed** differences $d_2, d_4, \dots, d_{n-1}$.
   - $n - 2$ is **odd**, so operating on $(n-1, n)$ can freely change the sum of all **odd-indexed** differences $d_1, d_3, \dots, d_{n-2}$.
   - Constructively, we can sweep left-to-right or right-to-left: for $i = 2, 4, \dots, n-1$, apply operations on $(i-1, i)$ to make $d_{i-1} \ge 0$ (or simply add enough to $d_1, d_3, \dots, d_{n-2}$ from the right boundary and to $d_2, d_4, \dots, d_{n-1}$ from the left boundary). Hence every odd-length array can be made non-decreasing: answer is always `YES`.

4. **Case 2: $n$ is even.**
   - Both boundary indices $2$ and $n - 2$ are **even**.
   - Therefore, **no** operation can change the sum of odd-indexed differences:
     $$S_{\text{odd}} = d_1 + d_3 + \dots + d_{n-1}$$
   - **Necessity:** If all $d_i \ge 0$, then in particular $S_{\text{odd}} \ge 0$.
   - **Sufficiency:** Assume $S_{\text{odd}} \ge 0$.
     - First, sweep left to right on odd indices $d_1, d_3, \dots, d_{n-3}$: whenever $d_{2k-1} < 0$, apply interior operations on $(2k, 2k+1)$ to push the deficit into $d_{2k+1}$. After the sweep, $d_1, d_3, \dots, d_{n-3} \ge 0$, and $d_{n-1}$ equals the remaining sum, which is guaranteed $\ge 0$ because $S_{\text{odd}} \ge 0$ and the other odd differences can even be set to exactly $0$.
     - Next, use the left boundary operation $(1, 2)$ to freely adjust $d_2$ and push enough value across all even differences $d_2, d_4, \dots, d_{n-2}$ so that every even difference is also $\ge 0$.
   - Thus, for even $n$, the answer is `YES` iff $S_{\text{odd}} \ge 0$.

---

## Dry-Run Example

Consider $n = 4$, $a = [2, 1, 4, 3]$ (0-based: `a[0]=2, a[1]=1, a[2]=4, a[3]=3`):
- $n$ is even.
- $d_1 = a_1 - a_0 = 1 - 2 = -1$
- $d_3 = a_3 - a_2 = 3 - 4 = -1$
- `altSum` $= (-1) + (-1) = -2 < 0$ $\implies$ `NO`.

Consider $n = 4$, $a = [1, 3, 5, 7]$:
- $n$ is even.
- `altSum` $= (3 - 1) + (7 - 5) = 2 + 2 = 4 \ge 0$ $\implies$ `YES`.

Consider $n = 4$, $a = [5, 1, 1, 5]$:
- `altSum` $= (1 - 5) + (5 - 1) = -4 + 4 = 0 \ge 0$ $\implies$ `YES`.
  - Operations: add `+4` to `(a_2, a_3)` $\implies [5, 5, 5, 5]$, which is non-decreasing!

---

## Edge-Case Analysis

1. **Integer overflow:** With $n = 3 \cdot 10^5$ and alternating $[1, 10^9, 1, 10^9, \dots]$, `altSum` reaches $\pm 1.5 \cdot 10^{14}$, which overflows 32-bit `int`. Always use 64-bit `long`.
2. **Minimum length $n = 2$:** Reduces directly to checking `a[1] >= a[0]`.
3. **Odd length input consumption:** Even though the answer for odd $n$ is immediately `YES`, you **must** still read all $n$ integers from stdin before moving to the next test case.
4. **Boundary `altSum == 0`:** Valid (`YES`), because $d_1 = d_3 = \dots = d_{n-1} = 0$ is non-decreasing.

---

## Complexity Analysis

- **Time Complexity:** $O(n)$ per test case, $O(\sum n)$ overall.
- **Space Complexity:** $O(1)$ auxiliary space (streaming input without even storing the array).

---

## Code Walk-Through

In `Solution.java`:
- A byte-buffered `FastScanner` handles up to $3 \cdot 10^5$ integers cleanly without `Scanner` overhead.
- For each test case, we stream all `n` numbers as `long`.
- For even indices `i` with `i + 1 < n`, we subtract `val` from `altSum`; for odd indices `i`, we add `val` to `altSum`. (When `n` is odd, the last element at `i = n - 1` is ignored since it has no pair.)
- Finally, if `(n & 1) == 1 || altSum >= 0L`, we append `"YES\n"`, else `"NO\n"`.
- Everything is flushed once via `BufferedOutputStream` + `PrintWriter`.
