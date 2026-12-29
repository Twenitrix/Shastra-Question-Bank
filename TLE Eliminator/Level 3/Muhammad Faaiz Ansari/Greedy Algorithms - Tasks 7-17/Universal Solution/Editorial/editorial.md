# Editorial — Universal Solution (CF 1380B)

## Problem Restatement

Given a string $s$ of length $n$ over `{'R', 'P', 'S'}`, choose a string $c$ of length $n$ over `{'R', 'P', 'S'}` to maximize:

$$\mathbb{E}[\text{wins}] = \frac{1}{n} \sum_{i=0}^{n-1} \sum_{j=0}^{n-1} \text{win}(c_j,\; s_{(i+j) \bmod n}).$$

## Intuition

Look closely at any **single** position $j$ of our chosen string $c$. As the bot's starting position $i$ ranges over all $n$ shifts $0, 1, \dots, n-1$, the index $(i + j) \bmod n$ visits **every single character of $s$ exactly once**.

Therefore, our choice of $c_j$ does not interact with any other position $c_k$ ($k \ne j$) at all! The moves $c_0, c_1, \dots, c_{n-1}$ are completely independent.

## Brute-Force vs. Optimal Approach

- **Brute Force:** Try all $3^n$ move strings $c$ and evaluate average wins over $n$ shifts — $O(n^2 \cdot 3^n)$, impossible.
- **Optimal Approach:**
  1. Count the occurrences of `'R'`, `'P'`, and `'S'` in $s$ (`r`, `p`, `sc`).
  2. Find the most frequent move in $s$.
  3. Let `ans` be the move that beats it (`'P'` beats `'R'`, `'S'` beats `'P'`, `'R'` beats `'S'`).
  4. Output `ans` repeated $n$ times.

## Step-by-Step Proof (Linearity of Expectation)

Swap the order of summation in the expected wins formula:

$$\mathbb{E}[\text{wins}] = \frac{1}{n} \sum_{j=0}^{n-1} \left( \sum_{i=0}^{n-1} \text{win}(c_j,\; s_{(i+j) \bmod n}) \right) = \frac{1}{n} \sum_{j=0}^{n-1} \text{count}\big(\text{beaten}(c_j)\big),$$

where $\text{beaten}(\text{'P'}) = \text{'R'}$, $\text{beaten}(\text{'S'}) = \text{'P'}$, and $\text{beaten}(\text{'R'}) = \text{'S'}$.

Each term $\text{count}(\text{beaten}(c_j))$ is independently maximized by choosing $c_j$ to counter the most frequent character in $s$, yielding the global maximum expected wins:

$$\max_{c} \mathbb{E}[\text{wins}] = \max(r, p, sc).$$

Note that on Codeforces' special judge, **any** tie-breaking (and in fact any per-position mix of equally optimal counters) is accepted. To guarantee deterministic token-by-token equality between `Solution.java` and `gen.java`, our implementation breaks ties in the order:
- counter `'R'` (`'P'`) first,
- then counter `'P'` (`'S'`),
- then counter `'S'` (`'R'`).

That is:
```java
char ans = 'P';
int best = r;
if (p > best) { best = p; ans = 'S'; }
if (sc > best) { ans = 'R'; }
```

## Dry Run

`s = "RRPSS"`:
- Counts: `r = 2`, `p = 1`, `sc = 2`.
- Start: `ans = 'P'`, `best = 2`.
- `p = 1 > 2`? False.
- `sc = 2 > 2`? False.
- Output: `"PPPPP"` (beats `'R'`, expected wins = `2.0`).

## Edge Cases

1. **Single-character strings:** `"R"` → `"P"`, `"P"` → `"S"`, `"S"` → `"R"`.
2. **All ties:** `"RPS"` → `r=1, p=1, sc=1` → `"PPP"`.
3. **Two-way ties:** `"RP"` → `"PP"`, `"PS"` → `"SS"`, `"RS"` → `"PP"`.
4. **Monochromatic strings:** All `'R'` → all `'P'`, all `'P'` → all `'S'`, all `'S'` → all `'R'`.
5. **Maximum constraints:** Single string of length $2 \cdot 10^5$, or $t = 1000$ strings of length $200$.

## Complexity Analysis

- **Time Complexity:** $O(\sum |s|)$.
- **Space Complexity:** $O(\max |s|)$ for input/output buffers.

## Code Walk-Through

1. Read `t` and each string `s` as raw bytes via `FastScanner`.
2. Count `'R'`, `'P'`, `'S'` frequencies in one pass.
3. Determine `ans` using the deterministic `R > P > S` counter priority.
4. Allocate `char[] buf = new char[s.length]`, fill with `ans`, and print via `PrintWriter`.
