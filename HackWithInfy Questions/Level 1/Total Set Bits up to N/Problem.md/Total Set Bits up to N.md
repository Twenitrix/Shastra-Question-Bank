### Problem: Total Set Bits up to N
**Difficulty:** Medium | **Tags:** Bit Manipulation, Math, Binary Counting

**Problem Statement**
A low-level hardware profiler analyzes how many `1`-bits (set bits) appear in memory address registers when counters increment sequentially from $1$ up to a target limit $N$.

To benchmark multiple register configurations, you are given $Q$ independent queries. In each query, given a positive integer $N$, compute the **total number of set bits** (`1`s) across the binary representations of all integers from $1$ to $N$ inclusive:

$$\sum_{x=1}^{N} \text{popcount}(x)$$

**Input Format**
* The first line contains a single integer $Q$, the number of queries.
* Each of the next $Q$ lines contains a single integer $N$.

**Output Format**
* Print $Q$ lines, each containing a single integer: the total count of set bits in the binary representations of $1, 2, \dots, N$.

**Constraints**
* $1 \le Q \le 10^5$
* $1 \le N \le 10^9$

**Example 1**
**Input:**
```text
3
1
5
10
```

**Output:**
```text
1
7
17
```

**Explanation:**
* For $N = 1$: `1` (`1`) $\to 1$ set bit.
* For $N = 5$:
  * $1 = \text{001}_2$ (1)
  * $2 = \text{010}_2$ (1)
  * $3 = \text{011}_2$ (2)
  * $4 = \text{100}_2$ (1)
  * $5 = \text{101}_2$ (2)
  Total $= 1 + 1 + 2 + 1 + 2 = 7$.
* For $N = 10$: the binary representations of $1 \dots 10$ contain $1 + 1 + 2 + 1 + 2 + 2 + 3 + 1 + 2 + 2 = 17$ set bits.

---

**Example 2**
**Input:**
```text
1
1
```

**Output:**
```text
1
```

**Explanation:**
Only the integer $1$ ($\text{1}_2$) is counted, which has $1$ set bit.

---

**Example 3**
**Input:**
```text
2
7
8
```

**Output:**
```text
12
13
```

**Explanation:**
* For $N = 7$: integers $1 \dots 7$ have $1 + 1 + 2 + 1 + 2 + 2 + 3 = 12$ set bits.
* For $N = 8$: adding $8 = \text{1000}_2$ contributes $1$ additional set bit, giving $12 + 1 = 13$.
