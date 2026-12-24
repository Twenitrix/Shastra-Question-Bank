### Problem: Distinct Palindromic Subsequences
**Difficulty:** Hard | **Tags:** String DP, Interval DP, Palindromes

**Problem Statement**
A linguist studies a string `S`. A subsequence is obtained by deleting zero or more characters without changing the order of the rest. She wants to count the different non-empty palindromic subsequences, where two subsequences are the same if they are equal as strings, regardless of the positions used. Print the count modulo `1000000007`.

**Input Format**
* A single line containing the string `S`.

**Constraints**
* 1 ≤ |S| ≤ 1000

**Output Format**
Print one integer, the number of distinct non-empty palindromic subsequences modulo `1000000007`.

**Example**
**Input:**
```text
bccb
```
**Output:**
```text
6
```
**Explanation:**
The 6 distinct non-empty palindromic subsequences are "b", "c", "bb", "cc", "bcb", and "bccb".
