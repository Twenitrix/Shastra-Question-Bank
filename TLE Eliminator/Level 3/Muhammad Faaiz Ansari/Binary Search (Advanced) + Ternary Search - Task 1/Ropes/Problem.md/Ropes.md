# Ropes

- **Source:** [Codeforces EDU — Binary Search, Step 2, Problem B: Ropes](https://codeforces.com/edu/course/2/lesson/6/2/practice/contest/283932/problem/B)
- **Time Limit:** 1 second
- **Memory Limit:** 256 megabytes

## Problem Statement

There are `n` ropes, where the `i`-th rope has integer length `a_i`. You want to cut **at least `k` pieces** of the exact same positive real length `L` from these ropes.

You may cut multiple pieces from the same rope, and leftover remnants from a rope are discarded — you **cannot** glue two ropes or remnants together.

Find the maximum possible piece length `L` such that at least `k` equal pieces of length `L` can be cut.

## Input Format

- The first line contains two integers `n` and `k` (`1 <= n <= 10^4`, `1 <= k <= 10^7`) — the number of ropes and the required number of pieces.
- The next `n` lines each contain a single integer `a_i` (`1 <= a_i <= 10^7`) — the length of the `i`-th rope.

## Output Format

Print a single real number — the maximum possible length of each piece. Your answer is accepted if its absolute or relative error does not exceed `10^-6`. Printing with `10` decimal places ensures ample precision.

## Constraints

- `1 <= n <= 10^4`
- `1 <= k <= 10^7`
- `1 <= a_i <= 10^7`

## Samples

### Sample 1

**Input**
```text
4 11
802
743
457
539
```

**Output**
```text
200.5000000000
```

**Explanation**  
With length `L = 200.5`:
- `floor(802 / 200.5) = 4`
- `floor(743 / 200.5) = 3`
- `floor(457 / 200.5) = 2`
- `floor(539 / 200.5) = 2`

Total pieces = `4 + 3 + 2 + 2 = 11 >= 11`. Any strictly larger length yields at most `10` pieces.

### Sample 2

**Input**
```text
1 10000000
1
```

**Output**
```text
0.0000001000
```

**Explanation**  
Cutting the single rope of length `1` into `10^7` equal pieces yields pieces of length `1 / 10^7 = 10^-7`.
