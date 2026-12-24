### Problem: Interview Slot Assignment
**Difficulty:** Hard | **Tags:** Bipartite Matching, Graph, Max Flow, Hopcroft-Karp

**Problem Statement**
A company has `L` candidates and `R` interview slots. Each of `M` pairs `(U, V)` means candidate `U` can attend slot `V`. A slot can hold only one candidate and a candidate attends at most one slot. Print the maximum number of candidates that can be scheduled.

**Input Format**
* The first line contains three integers `L`, `R`, and `M`.
* The next `M` lines each contain two integers `U` and `V` (`1 <= U <= L`, `1 <= V <= R`).

**Constraints**
* 1 ≤ L, R ≤ 500
* 0 ≤ M ≤ 10^5

**Output Format**
Print one integer, the maximum number of candidates that can be scheduled.

**Example**
**Input:**
```text
3 3 5
1 1
1 2
2 1
3 2
3 3
```
**Output:**
```text
3
```
**Explanation:**
Candidate 1 takes slot 2, candidate 2 takes slot 1, and candidate 3 takes slot 3, scheduling all 3 candidates.
