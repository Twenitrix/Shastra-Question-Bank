# Merged Card Decks

## Problem Statement

Two players each hold a deck of cards represented as strings `A` and `B`. A third string `C` claims to represent the sequence in which the cards were dealt onto the table: at each step, the next card dealt must be the front-most unused card from either deck `A` or deck `B`, and players may alternate in any order.

`C` is valid only if all cards of both decks are used **exactly once** and the relative order of cards inside each deck is preserved. Print `YES` if `C` can be formed as such an interleaving of `A` and `B`, otherwise `NO`.

---

## Input Format

- **Line 1:** String `A`
- **Line 2:** String `B`
- **Line 3:** String `C`

---

## Output Format

- A single line containing `YES` or `NO`.

---

## Constraints

- $0 < |A|, |B| \le 1000$
- $1 \le |C| \le 2000$

---

## Examples

### Example 1
**Input:**
```text
aabcc
dbbca
aadbbcbcac
```
**Output:**
```text
YES
```
**Explanation:**
`C` interleaves `"aa" (A) + "dbbc" (B) + "bc" (A) + "a" (B) + "c" (A)` (`"aabcc"` and `"dbbca"`).

---

### Example 2
**Input:**
```text
aabcc
dbbca
aadbbbaccc
```
**Output:**
```text
NO
```

---

### Example 3
**Input:**
```text
a
b
ab
```
**Output:**
```text
YES
```
