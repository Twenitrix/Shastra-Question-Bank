### Problem: Sort by Frequency
**Difficulty:** Easy-Medium | **Tags:** Sorting, Frequency Counting, Custom Comparator

**Problem Statement**
A university library is reorganizing its digital catalog of $N$ book circulation records. Each record is identified by an integer book code $A_i$.

To optimize shelf placement and quick lookup for popular titles, the head librarian wants all $N$ records reordered according to the following rules:
1. Book codes with a **higher frequency** in the catalog must appear **earlier**.
2. All occurrences of the same book code must be **grouped together** contiguously.
3. If two different book codes have the **same frequency**, the code with the **smaller numerical value** must appear first.

Given the array $A$ of $N$ book codes, print the reordered sequence.

**Input Format**
* The first line contains a single integer $N$, the number of book codes.
* The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$.

**Output Format**
* Print $N$ space-separated integers on a single line representing the reordered book codes.

**Constraints**
* $1 \le N \le 10^5$
* $1 \le A_i \le 10^9$

**Example 1**
**Input:**
```text
8
4 4 1 2 2 3 3 3
```

**Output:**
```text
3 3 3 2 2 4 4 1
```

**Explanation:**
The frequencies of the book codes are:
* `3`: frequency $3$
* `2`: frequency $2$
* `4`: frequency $2$
* `1`: frequency $1$

Sorting by descending frequency: `3` comes first ($3$ times). Between `2` and `4` (both appear $2$ times), `2 < 4`, so `2` precedes `4`. Finally, `1` appears $1$ time.
Result: `3 3 3 2 2 4 4 1`.

---

**Example 2**
**Input:**
```text
1
5
```

**Output:**
```text
5
```

**Explanation:**
There is only one book code `5` with frequency $1$, so the output is `5`.

---

**Example 3**
**Input:**
```text
6
2 1 2 1 3 3
```

**Output:**
```text
1 1 2 2 3 3
```

**Explanation:**
Book codes `1`, `2`, and `3` each have frequency $2$. Since all frequencies tie, they are ordered by ascending numerical value: `1`, then `2`, then `3`, giving `1 1 2 2 3 3`.
