### Problem: First Missing Positive
**Difficulty:** Medium | **Tags:** Arrays, Hashing, In-Place Cyclic Placement

**Problem Statement**
During a major tech conference, an automated gate scanner logs the integer ticket numbers of $N$ attendees in the order they arrive: $A_1, A_2, \dots, A_N$.

Because of a synchronization glitch in the scanner firmware, the log may contain duplicate ticket entries, zero, or negative error codes alongside valid positive ticket IDs. Valid guest tickets are numbered sequentially starting from $1$ ($1, 2, 3, \dots$).

To audit which guest badge was never scanned, you need to determine the **smallest positive integer** ($ \ge 1 $) that does not appear anywhere in the recorded array $A$.

**Input Format**
* The first line contains a single integer $N$, the number of recorded ticket numbers.
* The second line contains $N$ space-separated integers $A_1, A_2, \dots, A_N$.

**Output Format**
* Print a single integer: the smallest positive integer missing from $A$.

**Constraints**
* $1 \le N \le 10^6$
* $-10^9 \le A_i \le 10^9$

**Example 1**
**Input:**
```text
5
3 4 -1 1 7
```

**Output:**
```text
2
```

**Explanation:**
The recorded positive integers are $1, 3, 4, 7$.
Checking positive integers in order:
* $1$ is present in the array.
* $2$ is not present in the array.
Therefore, the smallest missing positive integer is **2**.

---

**Example 2**
**Input:**
```text
3
1 2 3
```

**Output:**
```text
4
```

**Explanation:**
All integers from $1$ to $3$ ($1, 2, 3$) are present.
The next positive integer, $4$, is missing, so the answer is **4**.

---

**Example 3**
**Input:**
```text
4
7 8 9 11
```

**Output:**
```text
1
```

**Explanation:**
Every element in the array is greater than $1$, so the smallest positive integer $1$ is missing. Thus, the answer is **1**.
