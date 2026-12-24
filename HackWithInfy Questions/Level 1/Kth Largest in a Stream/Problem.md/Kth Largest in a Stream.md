# Kth Largest in a Stream

## Story

A competitive gaming platform tracks live match scores arriving in a stream. There are $N$ scores $A_1, A_2, \dots, A_N$ arriving one by one, and a fixed rank threshold $K$.

After each score $A_i$ arrives, the leaderboard system must report the **$K$-th highest score** among all scores seen so far ($A_1, \dots, A_i$). Duplicate scores are counted separately according to multiplicity (for example, in the multiset $\{5, 5, 3\}$, the $1$-st highest is $5$, the $2$-nd highest is $5$, and the $3$-rd highest is $3$).

If fewer than $K$ scores have arrived so far (i.e., $i < K$), print `-1` for that arrival.

---

## Input Format

- The first line contains two space-separated integers $N$ and $K$ — the total number of scores in the stream and the target rank.
- The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$ — the scores in arrival order.

---

## Output Format

Print $N$ space-separated integers on a single line: the $i$-th integer is `-1` if $i < K$, or the $K$-th largest score among $A_1, \dots, A_i$ if $i \ge K$.

---

## Constraints

- $1 \le K \le N \le 2 \times 10^5$
- $-10^{15} \le A_i \le 10^{15}$ for all $1 \le i \le N$

---

## Sample Test Cases

### Sample 1

**Input**
```
6 3
4 5 8 2 9 1
```

**Output**
```
-1 -1 4 4 5 5
```

**Explanation**
- After `4`: fewer than $3$ elements $\implies$ `-1`
- After `5`: fewer than $3$ elements $\implies$ `-1`
- After `8`: sorted descending `[8, 5, 4]`, $3$-rd largest is `4`
- After `2`: sorted descending `[8, 5, 4, 2]`, $3$-rd largest is `4`
- After `9`: sorted descending `[9, 8, 5, 4, 2]`, $3$-rd largest is `5`
- After `1`: sorted descending `[9, 8, 5, 4, 2, 1]`, $3$-rd largest is `5`

---

### Sample 2

**Input**
```
3 3
1 1 1
```

**Output**
```
-1 -1 1
```

**Explanation**
Equal scores count separately. After the first two arrivals there are fewer than $3$ scores, so `-1` is output. After the third `1` arrives, the three scores `[1, 1, 1]` give `1` as the $3$-rd largest.

---

### Sample 3

**Input**
```
4 1
3 1 4 1
```

**Output**
```
3 3 4 4
```

**Explanation**
Here $K = 1$, so after each arrival we output the running maximum: `3`, `3`, `4`, `4`.
