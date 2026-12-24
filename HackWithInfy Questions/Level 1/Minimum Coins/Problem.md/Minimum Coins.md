# Minimum Coins

## Story

An automated vending kiosk carries $N$ distinct types of tokens with denominations $C_1, C_2, \dots, C_N$, and holds an unlimited supply of each denomination. To dispense change for a customer, the kiosk needs to make an exact total amount $T$ using as few coins as possible.

Given the available coin denominations and the target sum $T$, find the minimum number of coins needed to form $T$. If it is impossible to form the exact amount $T$ using the given denominations, print `-1`.

## Input Format

- The first line contains two space-separated integers $N$ and $T$ — the number of coin denominations and the target amount.
- The second line contains $N$ space-separated integers $C_1, C_2, \dots, C_N$ — the values of the coin denominations.

## Output Format

Print a single integer — the minimum number of coins required to sum to $T$, or `-1` if no combination forms $T$.

## Constraints

- $1 \le N \le 100$
- $0 \le T \le 10^5$
- $1 \le C_i \le 10^5$

## Sample Test Cases

### Sample 1

**Input**
```text
3 11
1 2 5
```

**Output**
```text
3
```

**Explanation**
The target `11` can be formed as `5 + 5 + 1`, using `3` coins. No combination of `1` or `2` coins sums to `11`, so the minimum is `3`.

### Sample 2

**Input**
```text
2 3
2 4
```

**Output**
```text
-1
```

**Explanation**
Both available denominations (`2` and `4`) are even, so any sum formed using them is also even. It is impossible to form the odd target `3`, so the answer is `-1`.

### Sample 3

**Input**
```text
1 0
7
```

**Output**
```text
0
```

**Explanation**
To form a target sum of `0`, `0` coins are needed.
