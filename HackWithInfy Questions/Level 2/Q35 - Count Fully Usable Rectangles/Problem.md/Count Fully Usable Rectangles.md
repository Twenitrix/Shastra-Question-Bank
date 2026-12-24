### Problem: Count Fully Usable Rectangles
**Difficulty:** Hard | **Tags:** Stack, Monotonic Stack, Matrix, Dynamic Programming

**Problem Statement**
Using the same kind of roof grid (`'1'` usable, `'0'` obstacle), the engineer now wants to know how many different rectangular sub-areas (any size, including single cells) consist entirely of usable cells. Two rectangles are different if their corner cells differ. Print the count.

**Input Format**
* The first line contains two integers `N` and `M`.
* The next `N` lines each contain a string of `M` characters (`'0'` or `'1'`).

**Constraints**
* 1 ≤ N, M ≤ 1000

**Output Format**
Print one integer, the total number of fully usable rectangles.

**Example**
**Input:**
```text
3 3
110
111
011
```
**Output:**
```text
19
```
**Explanation:**
Counting all 1x1, 1x2, 2x1, 1x3, 3x1, and 2x2 all-`'1'` sub-rectangles gives 19.
