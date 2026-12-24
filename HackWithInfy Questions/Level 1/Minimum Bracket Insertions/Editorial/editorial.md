# Editorial: Minimum Bracket Insertions

## 1. Conceptual Overview

A parenthesis string is valid if and only if scanning from left to right:
1. The running balance `(count of '(') - (count of ')')` never drops below $0$ at any prefix, and
2. The final balance at the end of the string equals $0$.

Notice that if we have an unmatched `')'` at some prefix (balance would become $-1$), no future character to its right can fix it — the only way to repair it is to insert a `'('` strictly to its left. Similarly, any `'('` still unmatched at the end of the string can only be closed by inserting a `')'` to its right.

---

## 2. Brute-Force vs. Optimal Approach

### Suboptimal / Heavy Approaches
- **Dynamic Programming (Interval DP):** Computing `dp[l][r]` for minimum insertions on substring $S[l..r]$ takes $O(|S|^3)$ time and $O(|S|^2)$ memory — completely infeasible for $|S| = 10^6$.
- **Explicit Stack Simulation:** Pushing `'('` onto an explicit `char[]` or `ArrayDeque<Character>` stack and popping on `')'` takes $O(|S|)$ time, **but** requires $O(|S|)$ extra memory to store up to $10^6$ unmatched opening brackets.

### Optimal Approach (Greedy Balance Counters)
Because the stack only ever holds identical `'('` characters, we do not need an actual stack — a single integer counter `open` tracks its size!
Maintain two integer counters:
- `open`: number of currently unmatched `'('` characters.
- `insertions`: number of `'('` characters we must insert for unmatched `')'` characters encountered so far.

Scan each character `c` of $S$ from left to right:
- If `c == '('`: increment `open`.
- If `c == ')'`:
  - If `open > 0`, pair it with one unmatched `'('` (`open--`).
  - Else (`open == 0`), there is no available `'('` to its left, so we must insert one `'('` (`insertions++`).

At the end of $S$, `open` unmatched `'('` characters remain, each requiring one `')'` insertion. Therefore, the minimum total insertions is `insertions + open`.

- **Time Complexity:** $O(|S|)$ — single pass over the string.
- **Space Complexity:** $O(1)$ auxiliary space (just two integer counters).

---

## 3. Step-by-Step Intuition

1. Matching an existing `'('` with an existing `')'` whenever `open > 0` is always optimal: it eliminates two potential insertions at zero cost, and leaving `'('` unmatched for a later `')'` cannot reduce the number of unmatched brackets overall.
2. Whenever `open == 0` and we see `')'`, inserting a `'('` immediately (conceptually right before that `')'`) restores balance to `0` and costs `1` insertion, which is the theoretical lower bound for that surplus closing bracket.
3. At the end, every surviving `'('` in `open` has no `')'` after it in $S$, so each needs `1` inserted `')'`.

---

## 4. Edge Cases

1. **Single character:** `"("` -> `open = 1, insertions = 0` -> `1`; `")"` -> `open = 0, insertions = 1` -> `1`.
2. **Already valid:** `"((()))"` or `"()()"` -> `open = 0, insertions = 0` -> `0`.
3. **All opening or all closing:** `"((("` -> `3`; `")))"` -> `3`.
4. **Reversed pairs (`")("`):** `')'` increments `insertions` (`1`), `'('` increments `open` (`1`) -> `2`.
5. **Maximum length ($|S| = 10^6$):** Answer fits easily in `int` (at most $10^6$), and buffered I/O reads the input in milliseconds.

---

## 5. Dry Run on Sample 1

Input: `S = "())("`

Initialize `open = 0`, `insertions = 0`:
- `i = 0` (`'('`): `open = 1`, `insertions = 0`
- `i = 1` (`')'`): `open > 0` -> `open = 0`, `insertions = 0`
- `i = 2` (`')'`): `open == 0` -> `insertions = 1`
- `i = 3` (`'('`): `open = 1`, `insertions = 1`

Final Answer: `insertions + open = 1 + 1 = 2`.

---

## 6. Code Walk-Through

1. `FastScanner.nextToken()` reads the bracket string `s`.
2. Two integer variables `open = 0` and `insertions = 0` track unmatched `'('` and required `'('` insertions.
3. A single `for` loop iterates `i` from `0` to `s.length() - 1`, branching on `s.charAt(i) == '('`.
4. Print `insertions + open` via `PrintWriter` and flush.
