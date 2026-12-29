# Editorial — Weird Game (Codeforces 293A)

## Key Intuition

Because both players may **rearrange** their final $n$ binary digits arbitrarily before comparing the resulting $n$-digit binary numbers, a player always sorts their digits in descending order (all `'1'`s first, then all `'0'`s).

Thus, the binary number comparison simplifies completely to **comparing the total count of `'1'`s each player collects**!

Every index $i \in \{1, \dots, 2n\}$ belongs to one of four types based on `(s[i], t[i])`:
- `11`: `'1'` for First, `'1'` for Second (`c11` indices).
- `10`: `'1'` for First, `'0'` for Second (`c10` indices).
- `01`: `'0'` for First, `'1'` for Second (`c01` indices).
- `00`: `'0'` for both (`c00` indices — worthless for score).

## Optimal Greedy Strategy & Proof

Consider how much each move changes the score difference $D = p_1 - p_2$ (First wants to maximize $D$; Second wants to minimize $D$):

| Choice | First takes it ($\Delta D$) | Second takes it ($\Delta D$) |
|---|---|---|
| `11` | $+1$ (and denies Second $+1$ → relative swing $+2$) | $-1$ (and denies First $+1$ → relative swing $-2$) |
| `10` | $+1$ | $0$ (denies First $+1$ → relative swing $-1$) |
| `01` | $0$ (denies Second $+1$ → relative swing $+1$) | $-1$ |
| `00` | $0$ | $0$ |

More rigorously, let $A$ be the sum of `s[i]` over all remaining indices and $B$ be the sum of `t[i]` over all remaining indices. At every turn, choosing index `i` leaves the opponent with whatever remains, and the exact value of grabbing position `i` is proportional to **`s[i] + t[i]`**!
- `11`: `s[i] + t[i] = 2` — **strictly best for both players!**
- `10` and `01`: `s[i] + t[i] = 1` — **equally valuable for both players!** (Taking your own `1` gives `+1` to you; taking opponent's `1` takes `-1` from them — identical $+1$ change to the relative advantage vs. skipping it!)
- `00`: `s[i] + t[i] = 0` — always taken last.

## Closed-Form O(1) Solution (after counting in O(n))

1. First, all `c11` positions are exhausted alternately (First starts):
   - `p1 = (c11 + 1) / 2`
   - `p2 = c11 / 2`
   - `turn = c11 & 1` (`0` = First's turn next, `1` = Second's turn next).
2. Next, both players alternate picking from `c10` and `c01` (they are completely equivalent in swing value):
   - First pairs off with Second for `min(c10, c01)` pairs (each player's net gain is equal, so `p1 - p2` is unchanged, and `turn` stays the same!).
   - Wait — verify that! Taking a `10` gives First `+1` and Second `0`; taking a `01` gives Second `+1` and First `0`. So every pair of `(one 10, one 01)` gives `+1` to First and `+1` to Second regardless of who picks which!
   - If `c10 > c01`, let `rem = c10 - c01`. Only `rem` positions of type `10` remain (with `turn` to move):
     - If `turn == 0` (First moves first): First gets `ceil(rem / 2) = (rem + 1) / 2`.
     - If `turn == 1` (Second moves first): Second denies the first one, so First gets `floor(rem / 2) = rem / 2`.
     - Unified: `p1 += (rem + 1 - turn) / 2`.
   - If `c01 > c10`, let `rem = c01 - c10`. Only `rem` positions of type `01` remain (with `turn` to move):
     - If `turn == 0` (First moves first): First denies the first one, so Second gets `floor(rem / 2) = rem / 2`.
     - If `turn == 1` (Second moves first): Second gets `ceil(rem / 2) = (rem + 1) / 2`.
     - Unified: `p2 += (rem + turn) / 2`.
3. Finally, compare `p1` and `p2`:
   - `p1 > p2` → `First`
   - `p2 > p1` → `Second`
   - `p1 == p2` → `Draw`

## Dry Run (`n = 2, s = "0111", t = "0001"`)

- Position pairs: `(0,0), (1,0), (1,0), (1,1)` → `c11 = 1, c10 = 2, c01 = 0`.
- After `c11`: `p1 = 1, p2 = 0, turn = 1`.
- Since `c10 > c01`: `rem = 2`, `p1 += (2 + 1 - 1) / 2 = 1` → `p1 = 2, p2 = 0`.
- Result: `First`.

## Edge Cases

- All 16 possible inputs for `n = 1` (`00..11` × `00..11`).
- All zeros (`c11 = c10 = c01 = 0`) → `Draw`.
- All ones (`c11 = 2n`) → `Draw` (since `2n` is even).
- Odd `c11` with `c01 = c10 + 1` → First starts `11` ahead by 1, Second gets first pick of `01` and ties → `Draw`!
- Even `c11` with `c01 = c10 + 1` → First denies the extra `01` → `Draw`!
- Even `c11` with `c01 = c10 + 2` → Second grabs 1 extra `01` → `Second`!
- Maximum constraint `n = 10^6` (strings of length `2 * 10^6`).

## Complexity Analysis

- **Time Complexity:** $O(n)$ to count `(c11, c10, c01)` across the $2n$ characters, then $O(1)$ to compute the winner.
- **Space Complexity:** $O(n)$ to store input strings `s` and `t`.

## Code Walkthrough

1. Read `n`, `s`, and `t` using `FastScanner`.
2. Count `c11`, `c10`, and `c01` across `i = 0..2n-1`.
3. Compute `p1`, `p2`, and `turn` after all `c11` moves, then apply the exact closed-form adjustment for `|c10 - c01|`.
4. Output `First`, `Second`, or `Draw`.
