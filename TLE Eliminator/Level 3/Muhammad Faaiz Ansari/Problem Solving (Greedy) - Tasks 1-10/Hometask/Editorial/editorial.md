# Editorial — Hometask (Codeforces 154A)

## Key Intuition

The crucial constraint is: **every letter appears in at most one forbidden pair.**

That means the forbidden pairs are completely **disjoint**! If `'a'` and `'b'` form a forbidden pair, neither `'a'` nor `'b'` can conflict with any other letter in the alphabet.

Therefore, we can partition the string $s$ into maximal contiguous runs where each run consists of:
- A single non-forbidden character (requires `0` deletions), or
- Characters belonging to a single forbidden pair $\{x, y\}$.

Wait — can deleting an entire run ever cause two previously separated runs to collide?
No! Suppose a run $R_1$ of $\{x, y\}$ is separated from another run $R_2$ of $\{x, y\}$ by some character $z \notin \{x, y\}$.
- We never need to delete $z$, because $z$ belongs to a different disjoint pair (or no pair).
- Wait: **what if $z$ belongs to another forbidden pair $\{z, w\}$ and we delete ALL occurrences of $z$ in its run?**
  If we delete every $z$ in a run of $\{z, w\}$, we would leave at least one $w$ (Wait: a run of $\{z, w\}$ only disappears if it contained zero $w$'s — i.e., it was ALL $z$'s — in which case deleting ANY $z$ is completely pointless because there is no $w$ adjacent to it!).
  **In every non-trivial run containing both $z$ and $w$, at least one character (the majority character) ALWAYS survives!** So a separating run can *never* be completely emptied, and runs of $\{x, y\}$ separated by other letters remain permanently separated!

## Brute-Force vs. Optimal Approach

- **DP approach:** $O(26 \cdot n)$ tracking the last kept character (`dp[c]` = min deletions ending in char `c`). Works cleanly, too.
- **Optimal greedy scan ($O(n)$):** Simply scan each maximal contiguous run of a forbidden pair $\{c_1, c_2\}$, count `cnt1` (occurrences of `c1`) and `cnt2` (occurrences of `c2`), and add `min(cnt1, cnt2)` to the answer.

## Proof of Correctness

Within a maximal contiguous run of characters from a single forbidden pair $\{c_1, c_2\}$:
- Neither $c_1 c_2$ nor $c_2 c_1$ is allowed in the final string.
- Hence, all surviving characters in this run must be **identical** (all $c_1$'s or all $c_2$'s).
- To keep all $c_1$'s, we must delete all `cnt2` occurrences of $c_2$.
- To keep all $c_2$'s, we must delete all `cnt1` occurrences of $c_1$.
- The minimum number of deletions for this run is therefore $\min(\text{cnt1}, \text{cnt2})$.
- As shown above, since $\max(\text{cnt1}, \text{cnt2}) \ge 1$, **no non-empty run is ever completely erased**, so two separate runs of the same pair can never merge after optimal deletions in between.

## Dry Run (`s = "abxba", k = 1, pair = "ab"`)

1. `i = 0 ('a')`: partner is `'b'`. Maximal run of `{'a','b'}` is `"ab"` (`i = 0..1`).
   `cnt('a') = 1, cnt('b') = 1` → add `min(1, 1) = 1`.
2. `i = 2 ('x')`: `partner['x'] == -1` → skip (`i = 3`).
3. `i = 3 ('b')`: partner is `'a'`. Maximal run of `{'a','b'}` is `"ba"` (`i = 3..4`).
   `cnt('b') = 1, cnt('a') = 1` → add `min(1, 1) = 1`.
Total answer: `1 + 1 = 2`.

## Edge Cases

- `k = 0` → `0` deletions.
- `k = 13` → all 26 lowercase letters are paired.
- `|s| = 1` → `0` deletions.
- Reversed forbidden pair in input (e.g., `"za"` vs `"az"`) — both `partner[a] = b` and `partner[b] = a` are set symmetrically.
- Pure single-letter run of a paired character (e.g., `"aaaa"` with `"ab"`) → `min(4, 0) = 0`.
- Long alternating string `"abab...ab"` of length $10^5$ → `50000`.
- Skewed run (`99999` `'a'`s + `1` `'b'`) → `1`.

## Complexity Analysis

- **Time Complexity:** $O(|s| + k)$.
- **Space Complexity:** $O(1)$ auxiliary space (just `int[26]` for `partner`, aside from the input string).

## Code Walkthrough

1. Initialize `partner[0..25]` to `-1` and fill both directions for each of the `k` forbidden pairs.
2. Sweep `i` from `0` to `n - 1`.
3. If `partner[s[i] - 'a'] == -1`, advance `i` by 1.
4. Otherwise, scan forward counting `cnt1` and `cnt2` while the character stays in `{c1, c2}`, then add `Math.min(cnt1, cnt2)` to `ans`.
5. Print `ans`.
