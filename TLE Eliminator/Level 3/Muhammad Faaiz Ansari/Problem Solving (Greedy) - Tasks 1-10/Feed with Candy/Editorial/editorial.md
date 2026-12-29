# Editorial: Feed with Candy

- **Problem:** [Codeforces 436A — Feed with Candy](https://codeforces.com/problemset/problem/436/A)
- **Difficulty / Topic:** Greedy, Exchange Argument, Simulation
- **Time Complexity:** `O(n^2)`
- **Space Complexity:** `O(n)`

## Intuition

Om Nom must alternate between candy types `0` and `1`, so there are only **two** possible choices for the type sequence:
1. `0, 1, 0, 1, 0, ...` (start with type `0`)
2. `1, 0, 1, 0, 1, ...` (start with type `1`)

Once the starting type is fixed, at every step `k` we know the exact required candy type `curType`. Among all uneaten candies of type `curType` that are currently reachable (`h_i <= curH`), **which one should we eat?**

Intuitively, we should always pick the reachable candy with the **largest mass `m_i`**, because:
- It immediately maximizes our new jump height `curH + m_i`,
- It unlocks the largest possible superset of future candies, and
- Any other candy we could have picked right now stays available to be eaten later!

## Brute-Force vs. Optimal Approach

- **Brute-Force / Backtracking:** Trying every valid sequence of reachable alternating candies takes exponential time `O(n!)`, impossible for `n = 2000`.
- **Optimal Greedy Simulation:** Run two independent simulations (starting with type `0` and starting with type `1`). At each step, scan all `n` candies in `O(n)` time to pick the unused candy of `curType` with `h_i <= curH` maximizing `m_i`. Since at most `n` candies can be eaten, each simulation takes `O(n^2)`. Return `Math.max(sim0, sim1)`.

## Proof of Correctness (Exchange Argument)

Fix the starting type. Suppose there exists an optimal sequence `O = (o_1, o_2, ..., o_L)` that eats `L` candies, and let `G = (g_1, g_2, ...)` be our greedy sequence.

Let `k` be the first step where `g_k != o_k`. Since both sequences ate the exact same candies in steps `1 .. k-1`, they have the same current jump height `H` and require the same candy type `T`.
- By the greedy choice, `g_k` is reachable at height `H`, has type `T`, is unused, and satisfies `m(g_k) >= m(o_k)`.

There are two cases:
1. **`g_k` does not appear later in `O`:**  
   Replace `o_k` with `g_k` in `O`. For every subsequent step `j > k`, the jump height is at least as large as before (since `m(g_k) >= m(o_k)`), so every `o_j` remains reachable. The sequence length stays `L`.
2. **`g_k` appears later in `O` at some position `p > k`:**  
   Swap `o_k` and `o_p (= g_k)` in `O`.
   - Between positions `k` and `p - 1`, jump height increases (or stays equal) because `m(g_k) >= m(o_k)`, so all intermediate candies remain reachable.
   - At position `p`, we now eat `o_k`, whose height was already `<= H <= newH`, so it is certainly reachable!
   - After position `p`, the exact same set of candies has been eaten, so the jump height is identical to before.
   - Both `o_k` and `o_p` have type `T` (they occur at positions of the same parity in the alternating sequence, or wait — what if `p - k` is odd? Impossible! In a strictly alternating sequence, two candies of the same type `T` must be separated by an **even** number of steps!).
   - Thus the modified sequence is still strictly alternating and valid of length `L`.

Repeating this exchange argument transforms `O` into `G` without reducing its length, proving that the greedy algorithm is optimal for a fixed starting type. Taking the maximum over both starting types yields the global optimum.

## Dry-Run Example

Sample 2: `n = 5, x = 2`, candies:
- `(0, 2, 4)`, `(1, 3, 1)`, `(0, 8, 3)`, `(0, 20, 10)`, `(1, 5, 5)`

**Start with type `0`:**
1. `curH = 2, type = 0`: reachable `{idx 0 (m=4)}`. Eat `idx 0`. `curH = 6`, `eaten = 1`.
2. `curH = 6, type = 1`: reachable `{idx 1 (m=1), idx 4 (m=5)}`. Pick max mass `idx 4`. `curH = 11`, `eaten = 2`.
3. `curH = 11, type = 0`: reachable `{idx 2 (m=3)}`. Eat `idx 2`. `curH = 14`, `eaten = 3`.
4. `curH = 14, type = 1`: reachable `{idx 1 (m=1)}`. Eat `idx 1`. `curH = 15`, `eaten = 4`.
5. `curH = 15, type = 0`: only `idx 3 (h=20)` remains — unreachable. Stop with `4`.

**Start with type `1`:**
1. `curH = 2, type = 1`: none reachable (heights `3` and `5`). Stop with `0`.

Answer: `max(4, 0) = 4`.

## Edge Cases

- **`n = 1`:** Returns `1` if `h_0 <= x`, else `0`.
- **All candies of the same type:** At most `1` candy can be eaten (if any has `h_i <= x`), otherwise `0`.
- **No candy reachable initially:** Returns `0`.
- **Exact height boundary (`h_i == curH`):** Allowed (`<=`, not `<`).
- **Large jump height accumulation:** Max `curH <= 2000 + 2000 * 2000 = 4,002,000`, which comfortably fits in a 32-bit signed `int`.
- **Starting type sensitivity:** Cases where starting with type `1` strictly beats starting with type `0` (and vice versa).

## Complexity Analysis

- **Time Complexity:** `O(n^2)` — two simulations, each performing at most `n` steps of an `O(n)` scan. For `n = 2000`, that is at most `~4 * 10^6` simple comparisons (well under 1 second).
- **Space Complexity:** `O(n)` — arrays `t, h, m` and `boolean[] used`.

## Code Walk-Through

1. Read `n`, `x`, and arrays `t[n]`, `h[n]`, `m[n]`.
2. Call `simulate(n, x, 0, t, h, m)` and `simulate(n, x, 1, t, h, m)`.
3. Inside `simulate`, maintain `used[]`, `curH`, `curType`, and `eaten`.
4. Repeat: scan all candies for an unused candy matching `curType` with `h[i] <= curH` maximizing `m[i]`. If none found, break; else mark used, add `bestMass` to `curH`, flip `curType ^= 1`, increment `eaten`.
5. Print the maximum of the two runs.
