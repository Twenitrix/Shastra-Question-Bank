# Sheldon and Ice Pieces

- **Source:** [Codeforces 328B — Sheldon and Ice Pieces](https://codeforces.com/problemset/problem/328/B)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 megabytes

## Problem Statement

Sheldon loves freezing water into ice pieces shaped like single decimal digits (`'0'` through `'9'`). Today he has a bag of ice pieces represented by a digit string `s`, and he wants to form his favorite positive integer `t` as many times as possible.

Because ice pieces can be rotated and flipped upside down, two pairs of digits are completely interchangeable:
- Digits `'6'` and `'9'` can be used in place of each other.
- Digits `'2'` and `'5'` can be used in place of each other.

No other digits can be transformed into a different digit. Each ice piece in `s` can be used at most once.

Find the maximum number of complete copies of `t` that Sheldon can construct from the pieces in `s`.

## Input Format

- The first line contains a single integer `t` (`1 <= t <= 10000`) — Sheldon's favorite number.
- The second line contains a non-empty string `s` (`1 <= |s| <= 200`) consisting solely of decimal digits `'0'` through `'9'`, representing the available ice pieces.

## Output Format

Print a single integer — the maximum number of copies of `t` that Sheldon can build using the digits in `s`, where each piece is used at most once.

## Constraints

- `1 <= t <= 10000`
- `1 <= |s| <= 200`
- `s` contains only characters `'0'..'9'`.

## Samples

### Sample 1

**Input**
```text
42
2345
```

**Output**
```text
1
```

**Explanation**  
We need one `'4'` and one `'2'` (or `'5'`). From `"2345"` we have one `'4'` and two digits in `{2, 5}` (`'2'` and `'5'`). We are bottlenecked by `'4'`, so at most `1` copy can be formed.

### Sample 2

**Input**
```text
42
24569
```

**Output**
```text
1
```

**Explanation**  
We need one `'4'` and one digit from `{2, 5}`. Although `'2'` and `'5'` give us `2` usable copies for the `'2'` slot, we only have a single `'4'`, so the answer is `min(1 / 1, 2 / 1) = 1`.

### Sample 3

**Input**
```text
169
1196961
```

**Output**
```text
2
```

**Explanation**  
After merging `'9'` into `'6'`, `t = "169"` requires one `'1'` and two digits from `{6, 9}`. The string `"1196961"` contains three `'1'`s and four digits in `{6, 9}`, so we can form `min(3 / 1, 4 / 2) = 2` copies.
