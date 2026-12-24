# Digital Root Steps

## Problem Statement

A numerology engine reduces any non-negative integer $N$ down to a single-digit **digital root** by repeatedly replacing the number with the sum of its decimal digits.

In one **step**, you compute the sum of all decimal digits of the current number and replace the number with that sum. You continue performing steps until the remaining number has only a single digit (i.e., is strictly less than $10$).

Given a non-negative integer $N$, determine the exact number of digit-summing steps required until a single digit remains. If $N$ is already a single-digit number ($0 \le N \le 9$), $0$ steps are required.

---

## Input Format

- A single line containing the non-negative integer $N$ (without leading zeros, except for $N = 0$ itself).
- Because $N$ can have up to $100{,}001$ digits, read $N$ as a string or character stream in languages without native arbitrary-precision integers.

---

## Output Format

- Print a single integer: the number of digit-summing steps required to reduce $N$ to a single digit.

---

## Constraints

- $0 \le N \le 10^{100000}$

---

## Sample Test Cases

### Sample 1

**Input:**
```text
987
```

**Output:**
```text
2
```

**Explanation:**
- Step 1: $9 + 8 + 7 = 24$
- Step 2: $2 + 4 = 6$
- $6$ is a single digit, so the process stops after **2** steps.

---

### Sample 2

**Input:**
```text
5
```

**Output:**
```text
0
```

**Explanation:**
- $5$ is already a single-digit number, so **0** steps are needed.

---

### Sample 3

**Input:**
```text
99999999999
```

**Output:**
```text
3
```

**Explanation:**
- Step 1: $9 \times 11 = 99$
- Step 2: $9 + 9 = 18$
- Step 3: $1 + 8 = 9$
- $9$ is a single digit, so the process stops after **3** steps.
