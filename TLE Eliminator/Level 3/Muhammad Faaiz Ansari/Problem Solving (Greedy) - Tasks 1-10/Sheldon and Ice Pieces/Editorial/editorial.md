# Editorial: Sheldon and Ice Pieces

- **Problem:** [Codeforces 328B — Sheldon and Ice Pieces](https://codeforces.com/problemset/problem/328/B)
- **Difficulty / Topic:** Greedy, Frequency Counting, Implementation
- **Time Complexity:** `O(|t| + |s|)`
- **Space Complexity:** `O(1)`

## Intuition

We want to build as many complete copies of the decimal digit string `t` as possible from the multiset of available digits `s`. The order of pieces in `s` does not matter at all — only **how many** pieces of each digit we have.

Two pairs of digits are interchangeable:
- `'6'` and `'9'` represent the exact same physical piece shape.
- `'2'` and `'5'` represent the exact same physical piece shape.

Therefore, we can canonicalize every character into a single representative digit before counting:
- Map `'9'` -> `6`
- Map `'5'` -> `2`
- Leave every other digit `d` as `d`

Now the problem becomes a pure **bottleneck resource** problem: for each canonical digit `d` required by `t`, if one copy of `t` needs `need[d]` pieces and we have `avail[d]` pieces, that digit alone allows at most `floor(avail[d] / need[d])` copies.

## Brute-Force vs. Optimal Approach

- **Naive / Brute-Force Simulation:** Repeatedly scan `s` to cross off one piece matching each digit of `t` (allowing `'2'/'5'` and `'6'/'9'` matches) until some required digit runs out. This takes `O(copies * |t| * |s|)` in the worst case and is unnecessarily complex to track used flags.
- **Optimal Frequency Counting:** Normalize both strings into canonical buckets of size `10`, count `need[10]` and `avail[10]`, and take `min(avail[d] / need[d])` over all `d` with `need[d] > 0`. This runs in a single linear pass `O(|t| + |s|)` with constant extra memory.

## Proof of Correctness

1. The equivalence relation induced by rotations partitions `{0, ..., 9}` into `8` disjoint classes: `{0}, {1}, {2, 5}, {3}, {4}, {6, 9}, {7}, {8}`.
2. A piece in class `C` can satisfy **any** requirement for a digit in class `C`, and **no** requirement outside class `C`.
3. Thus the classes are completely independent. To construct `k` copies of `t`, it is necessary and sufficient that for every class `C`:
   `k * need[C] <= avail[C]`.
4. Over all classes with `need[C] > 0`, this is equivalent to:
   `k <= floor(avail[C] / need[C])`.
5. The maximum feasible integer `k` is therefore:
   `min { floor(avail[C] / need[C]) | need[C] > 0 }`.
6. Since `t >= 1`, at least one digit satisfies `need[d] > 0`, so the minimum is always finite and non-negative.

## Dry-Run Example

Consider `t = "42"`, `s = "24569"`:
1. Normalize `t`: `'4' -> 4`, `'2' -> 2`.
   - `need[2] = 1`, `need[4] = 1` (all others `0`).
2. Normalize `s`: `'2' -> 2`, `'4' -> 4`, `'5' -> 2`, `'6' -> 6`, `'9' -> 6`.
   - `avail[2] = 2`, `avail[4] = 1`, `avail[6] = 2`.
3. Check every `d` with `need[d] > 0`:
   - `d = 2`: `avail[2] / need[2] = 2 / 1 = 2`.
   - `d = 4`: `avail[4] / need[4] = 1 / 1 = 1`.
4. Minimum is `min(2, 1) = 1`. Answer: `1`.

## Edge Cases

- **Missing digit:** `t = "1", s = "0"` -> `avail[1] = 0`, `ans = 0`.
- **Cross-pair equivalence only:** `t = "2", s = "5"` -> `1`; `t = "6", s = "9"` -> `1`.
- **Multiple digits in the same class:** `t = "25", s = "2255"` -> `need[2] = 2`, `avail[2] = 4` -> `4 / 2 = 2`.
- **Class with surplus that doesn't help:** `t = "42", s = "2222225555554"` -> bottlenecked by `'4'` -> `1`.
- **Maximum input:** `t = "10000"`, `|s| = 200` (40 `'1'`s and 160 `'0'`s) -> exact fit `min(40/1, 160/4) = 40`.

## Complexity Analysis

- **Time Complexity:** `O(|t| + |s|)` — one pass over `t`, one pass over `s`, and a fixed loop over `10` digits.
- **Space Complexity:** `O(1)` auxiliary space beyond input storage (two arrays of length `10`).

## Code Walk-Through

1. `FastScanner` reads `t` and `s` as raw tokens (handling EOF cleanly).
2. `normalize(char ch)` maps `'9'` to `6`, `'5'` to `2`, and any other digit `ch` to `ch - '0'`.
3. Populate `need[]` from `t` and `avail[]` from `s`.
4. Compute `ans = min(avail[d] / need[d])` for every `d` in `[0, 9]` with `need[d] > 0`.
5. Output `ans` via `PrintWriter`.
