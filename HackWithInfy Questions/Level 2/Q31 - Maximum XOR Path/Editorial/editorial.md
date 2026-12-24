# Editorial: Maximum XOR Path

## Difficulty

Hard

## Prerequisites
- Trees
- Prefix XOR Property
- Binary Trie

## Problem Statement

Find two nodes `u, v` in a weighted tree whose path XOR is maximized.

## Explanation & Approach

### Step 1: Reduce Tree Paths to Prefix XORs
Root the tree at node `1` and run an iterative BFS to compute `pref[u]`, the XOR of all edge weights from `1` to `u`.
For any two nodes `u` and `v`, the path from `u` to `1` and `1` to `v` traverses edges above `LCA(u, v)` twice, which cancel out since $x \oplus x = 0$. Therefore:
$$\text{pathXOR}(u, v) = pref[u] \oplus pref[v]$$

### Step 2: Maximize Pairwise XOR with a Binary Trie
Insert all `N` values `pref[1..N]` into a 30-bit Binary Trie (from bit `29` down to bit `0`). Then for each `pref[i]`, greedily traverse the opposite bit branch at each level from highest to lowest to obtain its maximum possible XOR with any node in the tree.

## Example

### Input:
```text
4
1 2 5
1 3 3
3 4 6
```

### Trace:
- `pref = [1->0, 2->5, 3->3, 4->3^6=5]`.
- Max pair XOR among `{0, 5, 3, 5}` is `5 ^ 3 = 6`.

Output: `6`

## Java Solution

```java
// Maximum XOR Path - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        @SuppressWarnings("unchecked")
        List<int[]>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) adj[i] = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            int w = scanner.nextInt();
            adj[u].add(new int[]{v, w});
            adj[v].add(new int[]{u, w});
        }

        int[] pref = new int[n + 1];
        boolean[] vis = new boolean[n + 1];
        int[] q = new int[n];
        int h = 0, t = 0;
        q[t++] = 1;
        vis[1] = true;

        while (h < t) {
            int u = q[h++];
            for (int[] e : adj[u]) {
                int v = e[0], w = e[1];
                if (!vis[v]) {
                    vis[v] = true;
                    pref[v] = pref[u] ^ w;
                    q[t++] = v;
                }
            }
        }

        int maxNodes = n * 31 + 5;
        int[] c0 = new int[maxNodes];
        int[] c1 = new int[maxNodes];
        int nodes = 1;

        for (int i = 1; i <= n; i++) {
            int x = pref[i];
            int cur = 0;
            for (int b = 29; b >= 0; b--) {
                int bit = (x >>> b) & 1;
                if (bit == 0) {
                    if (c0[cur] == 0) c0[cur] = nodes++;
                    cur = c0[cur];
                } else {
                    if (c1[cur] == 0) c1[cur] = nodes++;
                    cur = c1[cur];
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= n; i++) {
            int x = pref[i];
            int cur = 0;
            int best = 0;
            for (int b = 29; b >= 0; b--) {
                int bit = (x >>> b) & 1;
                int want = 1 - bit;
                if (want == 1) {
                    if (c1[cur] != 0) {
                        best |= (1 << b);
                        cur = c1[cur];
                    } else {
                        cur = c0[cur];
                    }
                } else {
                    if (c0[cur] != 0) {
                        best |= (1 << b);
                        cur = c0[cur];
                    } else {
                        cur = c1[cur];
                    }
                }
            }
            if (best > ans) ans = best;
        }

        System.out.println(ans);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \log(\max W)) \approx O(30N)$.

### Space Complexity:
$O(30N)$ using flat primitive arrays for the Trie.
