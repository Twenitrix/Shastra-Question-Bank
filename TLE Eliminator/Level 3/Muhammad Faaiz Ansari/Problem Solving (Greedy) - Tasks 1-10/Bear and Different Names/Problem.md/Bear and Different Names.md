# Bear and Different Names

- **Source:** [Codeforces 771B — Bear and Different Names](https://codeforces.com/problemset/problem/771/B)
- **Time Limit:** 1 second
- **Memory Limit:** 256 megabytes

## Problem Statement

Limak is an army commander observing $n$ soldiers lined up in a single row from left to right. He wants to assign each soldier a name such that:

- Every name has length between $1$ and $10$ inclusive.
- The first character of each name is an uppercase English letter (`'A'`–`'Z'`).
- All remaining characters (if any) are lowercase English letters (`'a'`–`'z'`).

Limak defines a contiguous group of $k$ soldiers to be **effective** if all $k$ soldiers in that group have **pairwise distinct** names.

There are $n - k + 1$ contiguous groups of length $k$. For each group $i$ ($1 \le i \le n - k + 1$, covering soldiers $i, i+1, \dots, i+k-1$), you are given a note $s_i$:

- `"YES"` if the group is effective (all $k$ names are distinct).
- `"NO"` if the group is **not** effective (at least two soldiers in the group share the same name).

Construct any valid sequence of $n$ soldier names consistent with all notes. It is guaranteed that at least one valid assignment exists.

## Input Format

- The first line contains two integers $n$ and $k$ — the number of soldiers and the group length.
- The second line contains $n - k + 1$ space-separated strings $s_1, s_2, \dots, s_{n-k+1}$, each equal to `"YES"` or `"NO"`.

## Output Format

- Print $n$ space-separated valid names matching all $n - k + 1$ notes.

*(Note: Any valid sequence of names is accepted by Codeforces' special judge. Our reference solution and test outputs use the deterministic 2-letter naming scheme `Aa, Ab, ..., Az, Ba, ...`.)*

## Constraints

- $2 \le k \le n \le 50$
- $s_i \in \{\text{"YES"}, \text{"NO"}\}$ for all $1 \le i \le n - k + 1$

## Sample Test Cases

### Sample 1

**Input:**
```text
8 3
NO NO YES YES YES NO
```

**Output:**
```text
Aa Ab Aa Ab Ae Af Ag Af
```

**Explanation:**
Checking every window of size $k = 3$:
- `[Aa, Ab, Aa]` → duplicate `Aa` → `NO`
- `[Ab, Aa, Ab]` → duplicate `Ab` → `NO`
- `[Aa, Ab, Ae]` → all distinct → `YES`
- `[Ab, Ae, Af]` → all distinct → `YES`
- `[Ae, Af, Ag]` → all distinct → `YES`
- `[Af, Ag, Af]` → duplicate `Af` → `NO`

### Sample 2

**Input:**
```text
9 8
YES NO
```

**Output:**
```text
Aa Ab Ac Ad Ae Af Ag Ah Ab
```

**Explanation:**
- First window of length $8$: `Aa, Ab, Ac, Ad, Ae, Af, Ag, Ah` (all distinct → `YES`).
- Second window of length $8$: `Ab, Ac, Ad, Ae, Af, Ag, Ah, Ab` (duplicate `Ab` → `NO`).

### Sample 3

**Input:**
```text
3 2
NO NO
```

**Output:**
```text
Aa Aa Aa
```

**Explanation:**
Every adjacent pair shares the name `Aa`, satisfying both `NO` constraints.
