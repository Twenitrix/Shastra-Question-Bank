# Longest Increasing Subsequence

## Story

A financial analyst is tracking daily sensor readings over $N$ consecutive days, recorded as a sequence of integers $A_1, A_2, \dots, A_N$. To identify the strongest upward trend in the dataset without altering the chronological order, the analyst wants to select a subsequence of readings (by deleting zero or more elements while keeping the remaining elements in their original relative order) such that every chosen reading is **strictly greater** than the one before it.

Given the sequence $A$, find the maximum possible length of such a strictly increasing subsequence.

## Input Format

- The first line contains a single integer $N$ — the number of elements in the sequence.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$.

## Output Format

Print a single integer — the length of the longest strictly increasing subsequence.

## Constraints

- $1 \le N \le 10^5$
- $|A_i| \le 10^9$

## Sample Test Cases

### Sample 1

**Input**
```text
8
10 9 2 5 3 7 101 18
```

**Output**
```text
4
```

**Explanation**
One longest strictly increasing subsequence is `[2, 3, 7, 101]` (or `[2, 3, 7, 18]`, `[2, 5, 7, 18]`), which has length `4`. No strictly increasing subsequence has length `5` or more.

### Sample 2

**Input**
```text
4
5 5 5 5
```

**Output**
```text
1
```

**Explanation**
Because the subsequence must be **strictly** increasing ($A_{i_1} < A_{i_2} < \dots$), no two equal elements `5` can both be included. The longest valid subsequence has length `1`.

### Sample 3

**Input**
```text
1
3
```

**Output**
```text
1
```

**Explanation**
A single-element sequence `[3]` trivially forms a strictly increasing subsequence of length `1`.
