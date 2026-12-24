# Editorial: Three Stone Piles

## Difficulty
Easy

## Prerequisites
- Greedy Strategy / Case Analysis
- 64-bit Integer Arithmetic (`long`)

---

## Problem Summary
Given three piles of stones $A, B, C$ ($0 \le A, B, C \le 10^{18}$), repeatedly remove $1$ stone from each of two distinct non-empty piles. Find the maximum total number of moves.

---

## Brute-Force vs. Optimal Approach

### Greedy Simulation Approach (Too Slow)
At each step, greedily picking the two largest non-empty piles and decrementing each by $1$ is optimal (since reducing the largest pile prevents it from getting stranded alone at the end).
- However, since $A, B, C \le 10^{18}$, simulating one move at a time requires up to $1.5 \times 10^{18}$ steps — completely impossible within any time limit.

### Optimal $O(1)$ Mathematical Solution
First, sort the three pile sizes so that $a \le b \le c$.

Every move removes $2$ stones in total, so we can never exceed $\lfloor (a + b + c) / 2 \rfloor$ moves.
Also, if we ever empty piles $a$ and $b$, no second non-empty pile remains to pair with pile $c$, so we can never exceed $a + b$ moves.

This immediately gives an upper bound:
$$\text{moves} \le \min\left(a + b, \left\lfloor \frac{a + b + c}{2} \right\rfloor\right)$$

We now prove this bound is always achievable:

1. **Case 1: $a + b \le c$**
   - Every move pairs one stone from pile $a$ (or $b$) with one stone from pile $c$.
   - Since $c \ge a + b$, pile $c$ never runs out before $a$ and $b$ are both exhausted.
   - Total moves = $a + b = \min\left(a + b, \lfloor (a + b + c) / 2 \rfloor\right)$.

2. **Case 2: $a + b > c$**
   - While $a + b > c$ and $a > 0$, pair one stone from $a$ with one stone from $b$? Better: pair one stone from $a$ with $b$ until $a + b - 2k \le c$ (or equivalently, always pair the two largest piles).
   - Once $a + b$ reaches $c$ (or $c + 1$ when $a + b + c$ is odd):
     - If $a + b = c$, Case 1 yields $a + b = (a + b + c)/2$ more moves.
     - If $a + b = c + 1$ (e.g., $1, 1, 1$), we make $1$ move on $(a, b)$ to get $(0, 1, 1)$? Wait: from $(a, b, c)$ with $a+b = c+1$, make 1 move between $a$ and $b$ if $a \ge 1, b \ge 1$? Actually, if $a = 1, b = 1, c = 1$, taking from $a$ and $b$ leaves $(0, 0, 1)$ -> $1 = \lfloor 3/2 \rfloor$ moves! In general, pairing $a$ and $b$ leaves $(a-1) + (b-1) = c - 1$ stones in $a$ and $b$, which can all be paired with $c$ (leaving $1$ stone in $c$).
   - Thus we always pair all stones except at most $1$ leftover stone, giving $\lfloor (a + b + c) / 2 \rfloor$ moves!

Combining both cases gives the exact closed-form answer:
$$\text{ans} = \min\left(a + b, \frac{a + b + c}{2}\right)$$
using integer division.

---

## Overflow & Edge Cases
1. **64-bit Overflow Check:**
   Since $0 \le a, b, c \le 10^{18}$:
   $$a + b + c \le 3 \times 10^{18} < 9.223 \times 10^{18} = \text{Long.MAX\_VALUE}$$
   So `a + b + c` **never** overflows a signed 64-bit `long`! (Do NOT use 32-bit `int`.)
2. **Two or three zeros (`0 0 5`, `0 0 0`):** $a + b = 0 \implies \min(0, \dots) = 0$.
3. **One zero (`0 5 7`):** $a = 0, b = 5, c = 7 \implies \min(5, 6) = 5$.
4. **Equal piles (`3 3 3`):** $a + b = 6$, $(a+b+c)/2 = 4 \implies 4$.

---

## Dry Run on Sample 1
Input: `3 3 3`
1. Sort: `a = 3, b = 3, c = 3`.
2. `a + b = 6`.
3. `(a + b + c) / 2 = 9 / 2 = 4`.
4. `Math.min(6, 4) = 4`.

Output: `4`.

---

## Complexity Analysis
- **Time Complexity:** $O(1)$ — sorting 3 values and computing two additions, one division, and one minimum.
- **Space Complexity:** $O(1)$ — uses only constant scalar variables.

---

## Code Walk-Through (`Solution.java`)
1. Read `a`, `b`, `c` as `long` using `FastScanner`.
2. Sort them in-place so `a <= b <= c` using three conditional swaps.
3. Compute `long ans = Math.min(a + b, (a + b + c) / 2L);` and print `ans`.
