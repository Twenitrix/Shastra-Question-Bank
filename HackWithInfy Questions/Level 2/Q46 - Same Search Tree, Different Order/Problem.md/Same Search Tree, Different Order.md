### Problem: Same Search Tree, Different Order
**Difficulty:** Hard | **Tags:** Trees, Binary Search Tree, Combinatorics, DP

**Problem Statement**
A permutation of `N` distinct integers is inserted one by one into an initially empty binary search tree. The company wants to know how many different permutations of the same numbers (including the original one) produce exactly the same tree shape and values. Print this count modulo `1000000007`.

**Input Format**
* The first line contains an integer `N`.
* The second line contains `N` space-separated distinct integers `A1..AN`.

**Constraints**
* 1 ≤ N ≤ 1000

**Output Format**
Print one integer, the number of permutations producing the same BST modulo `1000000007`.

**Example**
**Input:**
```text
5
3 4 5 1 2
```
**Output:**
```text
6
```
**Explanation:**
The root must be `3`, the left subtree `{1, 2}` has 1 order (`1, 2`), the right subtree `{4, 5}` has 1 order (`4, 5`), and interleaving the two subtrees of size 2 gives `C(4, 2) = 6` valid insertion sequences.
