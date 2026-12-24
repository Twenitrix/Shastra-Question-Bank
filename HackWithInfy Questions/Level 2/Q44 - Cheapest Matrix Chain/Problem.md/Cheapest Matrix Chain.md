### Problem: Cheapest Matrix Chain
**Difficulty:** Hard | **Tags:** Interval DP, Matrix Chain Multiplication

**Problem Statement**
A graphics engine must multiply a chain of `N` matrices `M1 x M2 x ... x MN`. The `i`-th matrix has dimensions `d[i-1]` by `d[i]`, so the list `d` has `N+1` numbers. Multiplying a `p` by `q` matrix with a `q` by `r` matrix costs `p*q*r` scalar multiplications. Matrix multiplication is associative, so the engine may choose any parenthesisation. Print the minimum total number of scalar multiplications.

**Input Format**
* The first line contains an integer `N`.
* The second line contains `N+1` space-separated integers `d0 d1 ... dN`.

**Constraints**
* 1 ≤ N ≤ 400
* 1 ≤ di ≤ 100

**Output Format**
Print one integer, the minimum number of scalar multiplications.

**Example**
**Input:**
```text
4
10 30 5 60 10
```
**Output:**
```text
5000
```
**Explanation:**
Parenthesising as `(M1 x M2) x (M3 x M4)` yields `10*30*5 + 5*60*10 + 10*5*10 = 1500 + 3000 + 500 = 5000` scalar multiplications.
