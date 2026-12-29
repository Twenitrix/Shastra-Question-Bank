# Weird Game

- **Source:** [Codeforces 293A — Weird Game](https://codeforces.com/problemset/problem/293/A)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 megabytes

## Problem Statement

Yaroslav (First player) and Andrey (Second player) play a game with two binary strings $s$ and $t$, each of length $2n$.

There are $2n$ indices numbered $1$ through $2n$, initially all unused. The players take turns alternately, with **First** moving first. On a player's turn, they pick any unused index $i$ and mark it as used:

- If **First** picks index $i$, First receives the digit $s_i$.
- If **Second** picks index $i$, Second receives the digit $t_i$.

After all $2n$ turns, each player holds $n$ digits. Both players may rearrange their $n$ digits into any order to form an $n$-digit binary number (leading zeros allowed). Both play **optimally** to maximize their own outcome (win if possible, else draw).

Determine who wins the game under optimal play:
- Print `First` if the first player wins.
- Print `Second` if the second player wins.
- Print `Draw` if the game ends in a tie.

## Input Format

- The first line contains an integer $n$.
- The second line contains a binary string $s$ of length $2n$.
- The third line contains a binary string $t$ of length $2n$.

## Output Format

- Print a single word: `First`, `Second`, or `Draw`.

## Constraints

- $1 \le n \le 10^6$
- $|s| = |t| = 2n$
- $s_i, t_i \in \{\text{'0'}, \text{'1'}\}$

## Sample Test Cases

### Sample 1

**Input:**
```text
2
0111
0001
```

**Output:**
```text
First
```

**Explanation:**
Position types `(s[i], t[i])`: `(0,0)`, `(1,0)`, `(1,0)`, `(1,1)`.
First picks the `(1,1)` index (score 1–0). Second picks a `(1,0)` index to deny First. First picks the remaining `(1,0)` index (score 2–0). Second picks `(0,0)`. Final digits give First `11` > Second `00`, so `First` wins.

### Sample 2

**Input:**
```text
3
110110
001001
```

**Output:**
```text
First
```

**Explanation:**
There are zero `(1,1)` positions, four `(1,0)` positions, and two `(0,1)` positions. First gets `3` ones and Second gets `1` one (`First` wins).

### Sample 3

**Input:**
```text
2
1100
1100
```

**Output:**
```text
Draw
```

**Explanation:**
There are two `(1,1)` positions and two `(0,0)` positions. Each player takes one `(1,1)` and one `(0,0)`, resulting in a tie (`Draw`).
