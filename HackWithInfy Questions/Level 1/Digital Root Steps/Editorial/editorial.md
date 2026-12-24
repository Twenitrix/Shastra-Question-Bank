# Editorial: Digital Root Steps

## Difficulty
Easy

## Prerequisites
- String / Character Stream I/O
- Basic Modular Arithmetic & Digit Extraction

---

## Problem Summary
Given a non-negative integer $N$ ($0 \le N \le 10^{100000}$), repeatedly replace $N$ with the sum of its decimal digits until $N < 10$. Output the total number of replacements performed.

---

## Brute-Force vs. Optimal Approach

### Naive (Big-Integer) Approach
In languages with arbitrary-precision integers (such as Python `int` or Java `BigInteger`), one might parse the entire $100{,}001$-digit number into a `BigInteger` and repeatedly compute `n % 10` and `n / 10` on that `BigInteger`.
- Converting a $10^5$-digit decimal string into binary `BigInteger` representation and repeatedly dividing by $10$ takes $O(|N|^2)$ time with standard big-integer division, which can easily exceed the time limit for $|N| = 100{,}001$.

### Optimal Approach: First-Step String/Stream Reduction + Integer Loop
Notice two crucial facts:
1. **If $N$ already has length $1$** (i.e. $0 \le N \le 9$), the answer is immediately `0`.
2. **After just 1 digit-summing step**, the largest possible $N \le 10^{100000}$ has $100{,}000$ digits of `'9'` ($10^{100000} - 1$), whose digit sum is at most:
   $$9 \times 100{,}000 = 900{,}000$$
   This fits comfortably inside a standard 32-bit `int` (and 64-bit `long`).

Therefore:
- We only need to process the huge input **once** as a stream of ASCII digits (or a `String`), summing `c - '0'` into a `long` variable `sum` while counting its length `len`.
- If `len == 1`, we output `0`.
- Otherwise, we start with `steps = 1` (accounting for the initial digit sum), and then run a tiny `while (sum >= 10)` loop that extracts digits using `% 10` and `/ 10` until `sum < 10`.

---

## Intuition & Maximum Possible Steps
Once `sum <= 900,000`:
- After step 2, the sum of digits of any number $\le 900{,}000$ is at most $8 + 9 \times 5 = 53$ (for `899999`).
- After step 3, the sum of digits of any number $\le 53$ is at most $4 + 9 = 13$ (for `49`).
- After step 4, the sum of digits of any number $\le 13$ is at most $1 + 3 = 4 < 10$.

Thus, even for $N = 10^{100000}$, the process **always** terminates in at most **4 steps**!

---

## Edge Cases
1. **$N = 0$ (or any single-digit $0 \dots 9$):** Length is `1`, so output must be `0`.
2. **$N = 10$ or $N = 10^{100000}$:** First sum is `1 < 10`, yet length is $> 1$, so it took `1` step (not `0`!).
3. **Numbers needing 4 steps:** For example, a number whose digits sum to $199{,}999$:
   $$\text{Input} \xrightarrow{1} 199{,}999 \xrightarrow{2} 46 \xrightarrow{3} 10 \xrightarrow{4} 1$$
4. **Input buffer size:** $N = 10^{100000}$ has $100{,}001$ characters. A buffered reader must never assume a small fixed token buffer (like 1024 bytes).

---

## Dry Run on Sample 1
Input: `987`
1. Stream digits: `'9'`, `'8'`, `'7'` $\implies$ `len = 3`, `sum = 9 + 8 + 7 = 24`.
2. Since `len > 1`, `steps = 1`.
3. `sum = 24 >= 10`:
   - Next digit sum: `24 % 10 + (24 / 10) % 10 = 4 + 2 = 6`.
   - `sum = 6`, `steps = 2`.
4. `sum = 6 < 10`: loop ends.
5. Output: `2`.

---

## Complexity Analysis
- **Time Complexity:** $O(|N|)$, where $|N| \le 100{,}001$ is the number of digits of $N$. The subsequent `while (sum >= 10)` loop executes at most $3$ outer iterations and at most $10$ inner divisions.
- **Space Complexity:** $O(1)$ auxiliary space beyond the fixed $64\text{ KB}$ input buffer, because digits are summed on the fly without storing the full string in memory.

---

## Code Walk-Through (`Solution.java`)
1. `FastScanner` reads raw bytes into a `byte[1 << 16]` buffer.
2. `skipWhitespace()` skips any leading spaces/newlines and locates the first digit of $N$.
3. We loop while the current byte is a digit (`c >= '0' && c <= '9'`), accumulating `sum += (c - '0')` and `len++`.
4. If `len <= 1`, print `0`. Otherwise, initialize `steps = 1`, repeatedly reduce `sum` while `sum >= 10`, and print `steps`.
