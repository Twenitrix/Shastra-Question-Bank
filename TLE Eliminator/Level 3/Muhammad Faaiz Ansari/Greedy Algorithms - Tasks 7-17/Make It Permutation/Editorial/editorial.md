# Editorial: Make It Permutation (Codeforces 1810C)

## Intuition

A permutation of length $k$ ($k \ge 1$) contains each integer in $\{1, 2, \dots, k\}$ **exactly once** and no other integers.

Two immediate observations simplify the entire problem:
1. **Duplicates are never useful.** Every duplicate copy of a value must eventually be deleted at cost $c$ each. We can pay that cost upfront and keep only the sorted **distinct** elements $b_0 < b_1 < \dots < b_{m-1}$.
2. **The optimal target length $k$ is either $1$ (delete everything and insert $1$) or equals some retained element $b_i$.** Why? If you chose some $k$ that is **not** in $b$ (and $k > 1$), then reducing $k$ to $k - 1$ saves $d$ coins (one fewer insertion) without forcing any extra deletion. So shrinking $k$ never hurts until $k$ hits an existing retained element $b_i$ (or hits $1$ when no elements are retained).

---

## Brute-Force vs Optimal Approach

- **Brute Force:** Iterating over all possible $k \in [1, \max(a)]$ is impossible because $a_i$ can be up to $10^9$.
- **Optimal Approach:**
  1. Sort `a` (shuffled first to defeat dual-pivot quicksort hacks on Java `int[]`).
  2. Deduplicate into strictly increasing `b[0..m-1]`.
  3. Let `dupCost = (long)(n - m) * c`.
  4. Initialize `ans = (long)n * c + d` (the cost of deleting all $n$ elements and inserting `1`).
  5. For each $i \in [0, m - 1]$, consider setting $k = b_i$:
     - Keep `b[0..i]` (that is $i + 1$ distinct integers in $[1, b_i]$).
     - Delete the larger distinct elements `b[i+1..m-1]`: $(m - 1 - i)$ deletions, costing $(m - 1 - i) \cdot c$.
     - Insert all missing integers in $[1, b_i]$: $(b_i - (i + 1))$ insertions, costing $(b_i - (i + 1)) \cdot d$.
     - Update `ans = Math.min(ans, dupCost + deletions + insertions)`.

---

## Step-by-Step Proof

1. **Order doesn't matter:** Only the multiset of values matters because we can insert anywhere and delete any element.
2. **All duplicate copies must be deleted:** A permutation has distinct elements, so if value $v$ occurs $f_v$ times, at least $f_v - 1$ copies must be deleted. Removing them first adds `dupCost = (n - m) * c` to every valid plan.
3. **Never delete an element smaller than $k$:** Suppose the final permutation is $\{1, \dots, k\}$ and some distinct value $x \in b$ with $x \le k$ is deleted. Then $x$ must be reinserted later to complete $\{1, \dots, k\}$, wasting $c + d > 0$. Therefore, we keep **every** distinct element $\le k$ and delete **every** distinct element $> k$.
4. **Candidate values of $k$:**
   - If we keep $0$ elements from $b$, the minimum non-empty permutation is $\{1\}$ ($k = 1$), costing `n * c + d`. (Note: if $b_0 = 1$, keeping $b_0$ is strictly cheaper by $c + d$.)
   - If we keep $i + 1 \ge 1$ elements $b_0, \dots, b_i$, then $k \ge b_i$. Any $k > b_i$ requires inserting all integers in $(b_i, k]$ for no benefit, so the optimal choice for keeping $b_0..b_i$ is exactly $k = b_i$.
5. **Non-negativity of insertions:** Since $b_0 \ge 1$ and $b_0 < b_1 < \dots < b_{m-1}$ are integers, $b_i \ge i + 1$ always holds. Thus $b_i - (i + 1) \ge 0$.

---

## Dry-Run Example

Test case: `n = 5, c = 2, d = 10, a = [1, 2, 3, 5, 6]`.
- Sorted distinct: `b = [1, 2, 3, 5, 6]`, `m = 5`, `dupCost = 0`.
- Baseline (delete all, insert `1`): `ans = 5 * 2 + 10 = 20`.
- Loop over `i`:
  - `i = 0 (b[0]=1)`: del `4 * 2 = 8`, ins `(1-1)*10 = 0` $\implies 8$.
  - `i = 1 (b[1]=2)`: del `3 * 2 = 6`, ins `(2-2)*10 = 0` $\implies 6$.
  - `i = 2 (b[2]=3)`: del `2 * 2 = 4`, ins `(3-3)*10 = 0` $\implies 4$.
  - `i = 3 (b[3]=5)`: del `1 * 2 = 2`, ins `(5-4)*10 = 10` $\implies 12$.
  - `i = 4 (b[4]=6)`: del `0 * 2 = 0`, ins `(6-5)*10 = 10` $\implies 10$.
- Minimum cost: `4`.

---

## Edge-Case Analysis

1. **64-bit integer overflow:** When $b_i = 10^9$ and $d = 10^9$, `(b[i] - (i + 1)) * d` reaches $10^{18}$. Plus `dupCost` and deletions up to $10^5 \cdot 10^9 = 10^{14}$. Maximum total cost is $\approx 1.0002 \cdot 10^{18}$, which fits safely in signed 64-bit `long` (max $\approx 9.22 \cdot 10^{18}$). Cast factors to `long` **before** multiplying.
2. **Non-empty permutation requirement:** If `a = [10^9]`, `c = 10, d = 1`, we cannot return `10` (deleting everything leaves an empty array!). Our baseline `(long)n * c + d = 11` properly accounts for inserting `1`.
3. **Already a permutation:** `i = m - 1` yields `0` deletions and `0` insertions $\implies$ cost `0`.
4. **Java quicksort anti-hash hack:** `Arrays.sort(int[])` uses dual-pivot quicksort, which has worst-case $O(n^2)$ inputs. A fast deterministic Fisher-Yates shuffle using SplitMix64 guarantees expected $O(n \log n)$ performance.

---

## Complexity Analysis

- **Time Complexity:** $O(n \log n)$ per test case due to sorting; deduplication and scanning take $O(n)$. Overall $O(\sum n \log n)$.
- **Space Complexity:** $O(n)$ (reused static arrays of size `100005` avoid repeated allocations across test cases).

---

## Code Walk-Through

In `Solution.java`:
- Reads `n`, `c`, `d` and the `n` integers into reusable array `a`.
- Shuffles `a[0..n-1]` deterministically with `splitMix64`, then sorts with `Arrays.sort(a, 0, n)`.
- Deduplicates `a` into `b[0..m-1]`.
- Computes `dupCost` and baseline `ans = (long)n * c + d`.
- Scans each `i` from `0` to `m - 1`, updating `ans` with `dupCost + (long)(m - 1 - i) * c + (long)(b[i] - (i + 1)) * d`.
- Outputs all test case answers with a single buffered write.
