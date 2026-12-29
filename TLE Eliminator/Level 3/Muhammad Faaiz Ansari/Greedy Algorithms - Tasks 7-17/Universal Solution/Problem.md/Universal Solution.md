# Universal Solution

- **Source:** [Codeforces 1380B — Universal Solution](https://codeforces.com/problemset/problem/1380/B)
- **Time Limit:** 2 seconds
- **Memory Limit:** 256 MB

## Problem Statement

Recently, you found a bot that plays "Rock-Paper-Scissors" with you. The bot has a fixed cyclic strategy given by a string $s$ of length $n$ consisting only of characters `'R'` (Rock), `'P'` (Paper), and `'S'` (Scissors).

Before the game starts, the bot chooses a starting position $i$ ($1 \le i \le n$) uniformly at random. Then, for $n$ consecutive rounds, the bot plays:

$$s_i,\; s_{i+1},\; \dots,\; s_n,\; s_1,\; \dots,\; s_{i-1}.$$

Before the game begins, you must commit to a fixed sequence of $n$ moves $c_1, c_2, \dots, c_n$ (each in `{'R', 'P', 'S'}`). Recall:
- `'R'` beats `'S'`
- `'P'` beats `'R'`
- `'S'` beats `'P'`

Find a sequence $c$ of length $n$ that **maximizes the expected number of wins** against the bot (averaged over all $n$ possible starting positions). If there are multiple optimal answers, any one is valid.

> **Note:** Our reference solution and test generator use deterministic tie-breaking prioritizing countering `'R'` (`'P'`) > `'P'` (`'S'`) > `'S'` (`'R'`).

## Input

- The first line contains an integer $t$ ($1 \le t \le 1000$) — the number of test cases.
- Each of the next $t$ lines contains a non-empty string $s$ ($1 \le |s| \le 2 \cdot 10^5$) consisting only of characters `'R'`, `'P'`, and `'S'`.

It is guaranteed that $\sum |s| \le 2 \cdot 10^5$ across all test cases.

## Output

For each test case, print a string $c$ of length $|s|$ consisting only of characters `'R'`, `'P'`, and `'S'` that maximizes the average number of wins over all cyclic starting shifts of $s$.

## Example

### Input
```text
3
R
S
RPS
```

### Output
```text
P
R
PPP
```

### Explanation

- For `s = "R"`, playing `"P"` wins 1 out of 1 round (average = 1.0).
- For `s = "S"`, playing `"R"` wins 1 out of 1 round (average = 1.0).
- For `s = "RPS"`, every cyclic shift plays `'R'`, `'P'`, and `'S'` once each, so any sequence wins an average of 1.0 round. `"PPP"` achieves this maximum (and matches our deterministic tie-breaking).

## Constraints

- $1 \le t \le 1000$
- $1 \le |s| \le 2 \cdot 10^5$
- $\sum |s| \le 2 \cdot 10^5$
- Each character of $s$ is one of `'R'`, `'P'`, `'S'`.
