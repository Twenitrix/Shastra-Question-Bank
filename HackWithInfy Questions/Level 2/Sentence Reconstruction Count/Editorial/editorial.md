# Editorial: Sentence Reconstruction Count

## 1. Problem Overview

Given string `S` ($1 \le |S| \le 10^5$) and a dictionary of `N` distinct words ($1 \le N \le 10^4$, total dictionary length $L = \sum |w| \le 10^5$), count the ways to partition `S` into consecutive dictionary words (with reuse allowed) modulo $10^9 + 7$.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force (Recursion + Prefix Matching)
- **Idea:** From index `i`, try every word `w` matching `S[i..i+|w|-1]` and recurse on `i + |w|`.
- **Why it fails:** Overlapping subproblems blow up exponentially in time.

### Approach 2: Better — Standard Word-Break DP (Iterating Dictionary or Forward Trie)
- **Idea:** Let `dp[i]` be the number of reconstructions of prefix `S[0..i-1]` (`dp[0] = 1`).
  - Checking every word at each `i` costs $\mathcal{O}(|S| \cdot N) \approx 10^9$ operations (TLE).
  - Walking a **forward Trie** from every starting index `i` fails on adversarial inputs like `S = "a" * 10^5` with a single word `w = "a" * 10^5` (or `"a", "aa", ...`), degrading to $\mathcal{O}(|S|^2)$.

### Approach 3: Aho-Corasick Automaton + Dictionary Exit Links (Optimal)
- **Key Observation:** We want to find all dictionary words ending as **suffixes** of `S[0..i-1]` while scanning `S` left-to-right in a single pass.
- **Automaton Construction:** Insert all words into a Trie (`wordLen[node]` records word length at terminal nodes), then run BFS to compute:
  1. Completed transition table `next[u][c]` so scanning `S` moves in $\mathcal{O}(1)$ per character without walking failure chains.
  2. **Dictionary exit link `exit[v]`** pointing directly to the longest proper suffix of `v` that is a dictionary terminal node (skipping non-word failure nodes!).
- **Why This Guarantees Fast Runtime:** Every dictionary word is distinct and $\sum |w| \le 10^5$. The number of **distinct word lengths** is bounded by $\sqrt{2L} \approx 447$, so at any position `i`, traversing the `exit` chain visits at most `447` matching words!

---

## 3. Algorithm

1. Build the Trie of all `N` words, storing `wordLen[node] = w.length()` at word endings.
2. Run BFS from root `0` to compute failure links `fail[v]`, dictionary exit links `exit[v] = (wordLen[f] > 0) ? f : exit[f]`, and automaton transitions `next[u][c] = next[fail[u]][c]`.
3. Initialize `dp[0] = 1` and `state = 0`.
4. For `i = 1` to `S.length()`:
   - Advance `state = next[state][S[i - 1] - 'a']`.
   - Start at `u = (wordLen[state] > 0) ? state : exit[state]`; while `u != 0`, accumulate `ways += dp[i - wordLen[u]]` and follow `u = exit[u]`.
   - Set `dp[i] = (int) (ways % 1000000007)`.
5. Return `dp[S.length()]`.

---

## 4. Dry Run (`S = "catsanddog"`, `words = ["cat", "cats", "and", "sand", "dog"]`)

- `dp[0] = 1`.
- At `i = 3` (`"cat"`): matches `"cat"` (`len = 3`) $\implies$ `dp[3] = dp[0] = 1`.
- At `i = 4` (`"cats"`): matches `"cats"` (`len = 4`) $\implies$ `dp[4] = dp[0] = 1`.
- At `i = 7` (`"catsand"`): matches `"sand"` (`len = 4`, `dp[3] = 1`) and `"and"` (`len = 3`, `dp[4] = 1`) $\implies$ `dp[7] = 1 + 1 = 2`.
- At `i = 10` (`"catsanddog"`): matches `"dog"` (`len = 3`, `dp[7] = 2`) $\implies$ `dp[10] = 2`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(\Sigma \cdot L + |S| \cdot \sqrt{L})$, where $\Sigma = 26$, $L \le 10^5$.
- **Space Complexity:** $\mathcal{O}(\Sigma \cdot L + |S|)$ ($\sim 11\text{ MB}$ at max bounds).

---

## 6. Edge Cases

1. **Unreconstructible String (`abc`, `["d"]`):** `dp[n] = 0`.
2. **Dense Overlapping Words (`S = "a"*10^5`, `words = ["a", "aa", ..., "a"*446]`):** Distinct-length bound keeps per-character work $\le 446$ steps and avoids TLE.
3. **Single Giant Word (`|w| = 10^5`):** Automaton builds in linear time without quadratic scanning.
4. **Modulo Arithmetic:** Accumulate in 64-bit `long` before taking `% 1000000007` once per index `i`.

---

## 7. Java Implementation

```java
import java.util.ArrayDeque;
import java.util.Queue;

class Solution {
    private static final int MOD = 1_000_000_007;

    public int countReconstructions(String s, String[] words) {
        int totalLen = 1;
        for (String w : words) {
            totalLen += w.length();
        }

        int[][] next = new int[totalLen][26];
        int[] fail = new int[totalLen];
        int[] exit = new int[totalLen];
        int[] wordLen = new int[totalLen];
        int nodeCount = 1;

        for (String w : words) {
            int curr = 0;
            for (int i = 0; i < w.length(); i++) {
                int c = w.charAt(i) - 'a';
                if (next[curr][c] == 0) {
                    next[curr][c] = nodeCount++;
                }
                curr = next[curr][c];
            }
            wordLen[curr] = w.length();
        }

        Queue<Integer> q = new ArrayDeque<>();
        for (int c = 0; c < 26; c++) {
            int v = next[0][c];
            if (v != 0) {
                fail[v] = 0;
                q.offer(v);
            }
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int c = 0; c < 26; c++) {
                int v = next[u][c];
                if (v != 0) {
                    int f = next[fail[u]][c];
                    fail[v] = f;
                    exit[v] = (wordLen[f] > 0) ? f : exit[f];
                    q.offer(v);
                } else {
                    next[u][c] = next[fail[u]][c];
                }
            }
        }

        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;

        int state = 0;
        for (int i = 1; i <= n; i++) {
            state = next[state][s.charAt(i - 1) - 'a'];
            long ways = 0;
            for (int u = (wordLen[state] > 0) ? state : exit[state]; u != 0; u = exit[u]) {
                ways += dp[i - wordLen[u]];
            }
            dp[i] = (int) (ways % MOD);
        }

        return dp[n];
    }
}
```
