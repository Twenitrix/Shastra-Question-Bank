# Editorial — Zebras (Codeforces 950C)

## Key Intuition

Every valid zebra subsequence alternates `'0' -> '1' -> '0' -> ... -> '0'`. At any point while scanning the string $s$ from left to right, each partial subsequence built so far is in exactly one of two states:

- **Ends in `'0'` (`end0`)**: Can safely terminate here, or accept a `'1'` next.
- **Ends in `'1'` (`end1`)**: Incomplete! **Must** receive a `'0'` later to become a valid zebra.

Because all subsequences in `end0` are completely interchangeable for future `'1'`s, and all subsequences in `end1` are completely interchangeable for future `'0'`s, we can greedily attach every incoming character to any available subsequence in the opposite state.

## Brute-Force vs. Optimal Approach

- **Brute-force / backtracking:** Assigning each index $i \in \{1, \dots, n\}$ to a compatible subsequence branches exponentially ($O(n^n)$ in the worst case), completely infeasible for $n = 2 \times 10^5$.
- **Optimal greedy ($O(n)$):** Maintain two LIFO stacks of subsequence IDs:
  - `end0`: IDs of subsequences currently ending with `'0'`.
  - `end1`: IDs of subsequences currently ending with `'1'`.
  Store the actual index chains using primitive **array-based singly linked lists** (`head[]`, `tail[]`, `len[]`, `nxt[]`) to avoid object allocation and garbage-collection overhead.

## Step-by-Step Algorithm & Correctness Proof

Scan $i = 1, 2, \dots, n$ with character $c = s_{i-1}$:

1. **If `c == '0'`:**
   - If `end1` is non-empty, pop an ID `id` from `end1`, append `i` to it, and push `id` onto `end0`. (This immediately closes an incomplete subsequence ending in `'1'`.)
   - Otherwise, start a new subsequence `id = numSeq++` containing only `[i]` and push `id` onto `end0`.
2. **If `c == '1'`:**
   - If `end0` is empty, there is no subsequence ending in `'0'` to extend, and `'1'` cannot start a zebra. Therefore **no valid partition exists** — output `-1`.
   - Otherwise, pop an ID `id` from `end0`, append `i` to it, and push `id` onto `end1`.

After processing all $n$ characters:
- If `end1` is non-empty, at least one subsequence still ends in `'1'` and cannot be finished. Output `-1`.
- Otherwise, every subsequence starts with `'0'`, alternates `'0'` and `'1'`, and ends with `'0'`, partitioning $\{1, \dots, n\}$ exactly.

**Exchange argument (why greedy never gets stuck unnecessarily):**
At step $i$, let $Z = |\text{end0}|$ and $O = |\text{end1}|$. A prefix can only fail if a `'1'` arrives when $Z = 0$. When `'0'` arrives and $O > 0$, extending an `end1` subsequence reduces $O$ by 1 and increases $Z$ by 1; starting a new subsequence keeps $O$ unchanged and increases $Z$ by 1. Extending `end1` strictly dominates because it achieves the same $Z$ while strictly decreasing the future `'0'` debt $O$.

## Note on Determinism & Special Judge

Codeforces 950C uses a special judge that accepts **any** valid partition into zebra subsequences. Both `Solution.java` and `gen.java` use the exact same deterministic **LIFO stack** order (`end0[--sz0]`, `end1[--sz1]`) so generated test outputs match `Solution.java` token-by-token.

## Dry Run (`s = "0010100"`)

| $i$ | $s_i$ | Action | `end0` | `end1` | Subsequences |
|---|---|---|---|---|---|
| 1 | `0` | New seq 0 | `[0]` | `[]` | `0:[1]` |
| 2 | `0` | New seq 1 | `[0, 1]` | `[]` | `0:[1]`, `1:[2]` |
| 3 | `1` | Pop `end0` (1) | `[0]` | `[1]` | `0:[1]`, `1:[2,3]` |
| 4 | `0` | Pop `end1` (1) | `[0, 1]` | `[]` | `0:[1]`, `1:[2,3,4]` |
| 5 | `1` | Pop `end0` (1) | `[0]` | `[1]` | `0:[1]`, `1:[2,3,4,5]` |
| 6 | `0` | Pop `end1` (1) | `[0, 1]` | `[]` | `0:[1]`, `1:[2,3,4,5,6]` |
| 7 | `0` | New seq 2 | `[0, 1, 2]` | `[]` | `0:[1]`, `1:[2,3,4,5,6]`, `2:[7]` |

End state: `sz1 == 0`, so output `3`, followed by `1 1`, `5 2 3 4 5 6`, `1 7`.

## Edge Cases

- `"0"` → `1` / `1 1` (minimum valid input).
- `"1"`, `"01"`, `"10"`, `"111"` → `-1`.
- `"000111"` → `-1` (ends with `sz1 = 3`).
- `"0110"` → `-1` (`'1'` arrives when `sz0 = 0`).
- All `'0'`s of length $2 \times 10^5$ → $2 \times 10^5$ length-1 zebras.
- Single alternating zebra `"0101...0"` of length $199{,}999$ → `1` subsequence containing all indices.
- Large balanced input ending with `'1'` → caught by final `sz1 > 0` check.

## Complexity Analysis

- **Time Complexity:** $O(n)$ — each index is processed once and visited once when printing.
- **Space Complexity:** $O(n)$ — six primitive `int[]` arrays of size $n$ (or $n + 1$), zero heap churn.

## Code Walkthrough

1. Read binary string `s` using `FastScanner`.
2. Allocate `end0`, `end1`, `head`, `tail`, `len` of size `n`, and `nxt` of size `n + 1`.
3. Loop `i = 1..n`, updating the LIFO stacks and tail pointers (`nxt[tail[id]] = i; tail[id] = i; len[id]++`).
4. Immediately print `-1` on underflow (`sz0 == 0` when seeing `'1'`) or leftover incomplete chains (`sz1 > 0` at the end).
5. Output `numSeq` and walk each list from `head[id]` through `nxt[cur]` until `cur == 0`.
