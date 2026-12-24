# Editorial: Decode the Alien Alphabet

## 1. Problem Overview

Given $N$ dictionary words ($1 \le N \le 10^4$, total length $L \le 10^5$) sorted under an unknown ordering of appearing lowercase letters, deduce the **lexicographically smallest** valid ordering (compared using `'a'..'z'`), or print `IMPOSSIBLE` if inconsistent or if a longer word precedes its own prefix.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Enumerate Permutations)
- **Idea:** Try all $K!$ permutations of the $K$ appearing letters and check sortedness.
- **Why it fails:** $26! \approx 4 \times 10^{26}$ permutations is completely infeasible.

### Approach 2: Constraint Graph + Min-First Topological Sort (Optimal)
- **Key Observation 1 (Precedence Graph):** Comparing adjacent pairs `(words[i], words[i+1])` captures every precedence constraint: at the **first mismatching** index `j`, `words[i][j] -> words[i+1][j]`. If all characters up to `minLen` match and `len(words[i]) > len(words[i+1])`, return `IMPOSSIBLE`.
- **Key Observation 2 (Lexicographically Smallest Order):** Standard BFS topological sort picks zero-indegree nodes in arbitrary/FIFO order, violating tie-breaking. Picking the **smallest available letter `'a'..'z'`** with `indegree == 0` at every step (via `0..25` scan or a min-heap) is proven to produce the lexicographically smallest topological sort of any DAG! If fewer than `distinct` letters are placed, a cycle exists $\implies$ `IMPOSSIBLE`.

---

## 3. Algorithm

1. Record `present[0..25]` and count `distinct` appearing letters.
2. Compare adjacent words `(words[i], words[i+1])`: add unique edge `u -> v` on first mismatch, or return `"IMPOSSIBLE"` on longer-before-prefix.
3. Repeat `distinct` times:
   - Scan `c = 0..25` for the first `!used[c] && present[c] && indeg[c] == 0`.
   - If none exists, return `"IMPOSSIBLE"`.
   - Append `(char)('a' + c)`, mark used, and decrement `indeg[nxt]` for outgoing edges.
4. Return the built string.

---

## 4. Dry Run (`["wrt", "wrf", "er", "ett", "rftt"]`)

- Edges: `t -> f`, `w -> e`, `r -> t`, `e -> r`.
- Appearing letters (`5`): `{e, f, r, t, w}`.
- Step-by-step zero-indegree selection: `w` $\to$ `e` $\to$ `r` $\to$ `t` $\to$ `f` $\implies$ `"wertf"`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(L + \Sigma^2)$, where $L \le 10^5$ and $\Sigma = 26$.
- **Space Complexity:** $\mathcal{O}(\Sigma^2) = \mathcal{O}(1)$ auxiliary space.

---

## 6. Edge Cases

1. **Longer Before Prefix (`["abc", "ab"]`):** Immediately `"IMPOSSIBLE"`.
2. **Cycles (`["z", "x", "z"]`):** Halts with remaining unpicked letters $\implies$ `"IMPOSSIBLE"`.
3. **Under-Constrained Ties (`["ca", "cb"]`):** Gives `a -> b` with `c` free $\implies$ `'a'` before `'c'` before `'b'` (`"acb"`).
4. **Identical Words (`["ab", "ab"]`):** Valid (no mismatch, equal length) $\implies$ `"ab"`.

---

## 7. Java Implementation

```java
class Solution {
    public String alienOrder(String[] words) {
        boolean[] present = new boolean[26];
        int distinct = 0;
        for (String w : words) {
            for (int i = 0; i < w.length(); i++) {
                int c = w.charAt(i) - 'a';
                if (!present[c]) {
                    present[c] = true;
                    distinct++;
                }
            }
        }

        boolean[][] adj = new boolean[26][26];
        int[] indeg = new int[26];

        for (int i = 0; i + 1 < words.length; i++) {
            String a = words[i];
            String b = words[i + 1];
            int minLen = Math.min(a.length(), b.length());
            boolean diff = false;
            for (int j = 0; j < minLen; j++) {
                int u = a.charAt(j) - 'a';
                int v = b.charAt(j) - 'a';
                if (u != v) {
                    if (!adj[u][v]) {
                        adj[u][v] = true;
                        indeg[v]++;
                    }
                    diff = true;
                    break;
                }
            }
            if (!diff && a.length() > b.length()) {
                return "IMPOSSIBLE";
            }
        }

        boolean[] used = new boolean[26];
        StringBuilder sb = new StringBuilder(distinct);
        for (int step = 0; step < distinct; step++) {
            int pick = -1;
            for (int c = 0; c < 26; c++) {
                if (present[c] && !used[c] && indeg[c] == 0) {
                    pick = c;
                    break;
                }
            }
            if (pick == -1) {
                return "IMPOSSIBLE";
            }
            used[pick] = true;
            sb.append((char) ('a' + pick));
            for (int nxt = 0; nxt < 26; nxt++) {
                if (adj[pick][nxt]) {
                    indeg[nxt]--;
                }
            }
        }

        return sb.toString();
    }
}
```
