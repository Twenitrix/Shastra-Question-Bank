# Secrets

- **Source:** [Codeforces 333A — Secrets](https://codeforces.com/problemset/problem/333/A)
- **Time Limit:** 1 second
- **Memory Limit:** 256 megabytes

## Problem Statement

Gerald has come up with a secret whose value is a positive integer `n`. To buy the secret, a buyer must pay using coins whose denominations are powers of `3`: `1, 3, 9, 27, ..., 3^k` (for any integer `k >= 0`), with an unlimited supply of each denomination.

The payment must satisfy three conditions:
1. The total value of the coins used is at least `n`.
2. **No coin used has a denomination that divides `n`** (for example, if `n` is divisible by `1`, `3`, and `9`, then coins of denominations `1`, `3`, and `9` cannot be used).
3. The payment is minimal in the sense that **removing any single coin** from the payment leaves the total strictly less than `n`.

Determine the **maximum** possible number of coins that can be used in such a valid payment.

## Input Format

- The only line contains a single integer `n` (`1 <= n <= 10^17`).

## Output Format

Print a single integer — the maximum number of coins in a valid payment for `n`.

## Constraints

- `1 <= n <= 10^17`

## Samples

### Sample 1

**Input**
```text
1
```

**Output**
```text
1
```

**Explanation**  
The smallest power of `3` that does not divide `1` is `3^1 = 3`. One coin of denomination `3` gives a total of `3 >= 1`, and removing it leaves `0 < 1`. No valid payment can use more than `1` coin.

### Sample 2

**Input**
```text
4
```

**Output**
```text
2
```

**Explanation**  
`3^0 = 1` divides `4`, while `3^1 = 3` does not divide `4`. Using two coins of denomination `3` gives a total of `6 >= 4`, and removing either coin leaves `3 < 4`. Using a single coin of `9` uses only `1` coin. The maximum number of coins is `2`.

### Sample 3

**Input**
```text
6
```

**Output**
```text
1
```

**Explanation**  
Both `1` and `3` divide `6`, so the smallest allowed coin is `9`. One coin of `9` pays `9 >= 6`, and removing it leaves `0 < 6`. Hence the answer is `1`.
