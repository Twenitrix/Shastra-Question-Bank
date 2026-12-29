# Editorial — Bear and Different Names (Codeforces 771B)

## Key Intuition

We need to assign names to $n \le 50$ soldiers so that every contiguous window of length $k$ has all distinct names iff its note is `"YES"`.

Because $n \le 50$, we can pre-generate **50 completely distinct, valid 2-letter names**:
```text
Aa, Ab, Ac, ..., Az, Ba, Bb, ..., Bx
```
Notice that `'A' + i / 26` is uppercase (`'A'` or `'B'`), `'a' + i % 26` is lowercase (`'a'`–`'z'`), length is `2` (within `[1, 10]`), and all 50 names are unique.

Now build the array left to right!

## Brute-Force vs. Optimal Approach

- **Brute force / constraint search:** Trying names with backtracking can explode exponentially on large `n = 50`.
- **Optimal constructive greedy ($O(n)$):** Assign the first $k - 1$ soldiers distinct fresh names (`names[0..k-2]`). Then process each window `i = 0..n-k` (covering indices `[i, i + k - 1]`):
  - If note `i` is `"YES"`: assign a **brand-new unused name** `names[i + k - 1]`.
  - If note `i` is `"NO"`: copy `ans[i]` into `ans[i + k - 1]`.

## Step-by-Step Proof of Correctness

We prove by induction on window `i` that every processed window `[0, i + k - 1]` satisfies its note:

- **Base case:** Indices `0..k-2` are all assigned distinct names from `names[0..k-2]`.
- **Inductive step for window `i` (`[i, i + k - 1]`):**
  - **Case `"NO"`:** We set `ans[i + k - 1] = ans[i]`. Both indices lie inside `[i, i + k - 1]`, so the window explicitly contains a duplicate. **Satisfied!**
  - **Case `"YES"`:** We set `ans[i + k - 1] = names[i + k - 1]`, which has never been used before, so it cannot collide with anything in `[i, i + k - 2]`.
    *Wait — could two earlier elements inside `[i, i + k - 2]` already be equal?*
    Suppose `ans[p] == ans[q]` with `i <= p < q <= i + k - 2`. Because every copy only copies from distance **exactly $k - 1$** (`ans[j + k - 1] = ans[j]`), any two equal elements in the sequence must be at distance **at least $k - 1$** from each other!
    Wait: can `q - p >= k - 1` when `i <= p < q <= i + k - 2`?
    No! Because the maximum possible gap inside `[i, i + k - 2]` is:
    $$q - p \le (i + k - 2) - i = k - 2 < k - 1.$$
    WAIT — could an earlier copy at distance $k - 1$ create a chain where `ans[q] == ans[p]` for `q - p < k - 1`?
    Let's check carefully! Suppose `ans[0] = Aa`, window `0` (`NO`) sets `ans[k-1] = Aa`, window `1` (`NO`) sets `ans[k] = Ab`. Every window `[j, j + k - 1]` contains an element at distance `k - 1` from `j`. Whenever we copy `ans[j + k - 1] = ans[j]`, window `j` had note `"NO"`, and for a **later** window `i` with `"YES"`, we have `i >= j + 1`.
    If `i >= j + 1`, then `j <= i - 1 < i` — meaning the original index `j` has **already slid out** of window `[i, i + k - 1]`!
    Wait: what if `j` itself had been copied from `j - (k - 1)`? The gap between `j + k - 1` and `j - (k - 1)` is `2(k-1) >= k`. The ONLY pair of equal elements within distance `<= k - 1` created by copying at `j + k - 1` is `(j, j + k - 1)`, which **always** exits the window together as soon as `i >= j + 1`.
    More formally, **invariant:** *Every pair of equal elements in `ans[0..m]` has indices differing by at least $k - 1$, and moreover no window of length $k - 1$ ever contains two equal elements!*
    Let's verify that invariant holds when we set `ans[i + k - 1] = ans[i]`:
    - Check window `[i + 1, i + k - 1]` (length $k - 1$): could `ans[i]` equal any element `ans[r]` with `i + 1 <= r <= i + k - 2`?
      If it did, then both `i` and `r` would lie in the length-$(k-1)$ window `[i, i + k - 2]`, **contradicting the inductive hypothesis!**
    Therefore, copying `ans[i]` into `ans[i + k - 1]` preserves the invariant for `[i + 1, i + k - 1]`. Hence **whenever any future window `i` says `"YES"`, its prefix `[i, i + k - 2]` of length $k - 1$ is strictly guaranteed to contain $k - 1$ pairwise distinct names!** Adding the fresh name `names[i + k - 1]` makes all $k$ names distinct! QED.

## Note on Determinism & Special Judge

Codeforces 771B accepts **any** valid name assignment. Both `Solution.java` and `gen.java` use the deterministic sequence `names[i] = "" + (char)('A' + i / 26) + (char)('a' + i % 26)`.

## Dry Run (`n = 8, k = 3, notes = [NO, NO, YES, YES, YES, NO]`)

- Init: `ans[0] = Aa, ans[1] = Ab`
- `i = 0 (NO)`: `ans[2] = ans[0] = Aa` → window `[Aa, Ab, Aa]` (NO ✓)
- `i = 1 (NO)`: `ans[3] = ans[1] = Ab` → window `[Ab, Aa, Ab]` (NO ✓)
- `i = 2 (YES)`: `ans[4] = Ae` → window `[Aa, Ab, Ae]` (YES ✓)
- `i = 3 (YES)`: `ans[5] = Af` → window `[Ab, Ae, Af]` (YES ✓)
- `i = 4 (YES)`: `ans[6] = Ag` → window `[Ae, Af, Ag]` (YES ✓)
- `i = 5 (NO)`: `ans[7] = ans[5] = Af` → window `[Af, Ag, Af]` (NO ✓)

## Edge Cases

- `n = 2, k = 2` (`YES` → `Aa Ab`, `NO` → `Aa Aa`).
- `n = 26` and `n = 27` with all `YES` — crosses the `'A' + i / 26` wrap from `Az` to `Ba`.
- All `NO` with `k = 2` → `Aa Aa ... Aa`.
- All `YES` with `n = 50` → uses all 50 generated names (`Aa`..`Bx`).
- Long blocks of `NO` immediately followed by `YES` — protected by the invariant on every $(k-1)$-window.

## Complexity Analysis

- **Time Complexity:** $O(n)$.
- **Space Complexity:** $O(n)$.

## Code Walkthrough

1. Build `names[0..49]` using `(char)('A' + i / 26)` and `(char)('a' + i % 26)`.
2. Copy `names[0..k-2]` into `ans[0..k-2]`.
3. For `i = 0..n-k`, set `ans[i + k - 1]` to `names[i + k - 1]` on `"YES"`, or `ans[i]` on `"NO"`.
4. Output `ans` space-separated.
