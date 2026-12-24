# Editorial: Tightest Common Time Slot

## 1. Problem Overview

Given `K` non-empty lists of integer slots ($2 \le K \le 3500$, total slots $S \le 10^5$, $|\text{slot}| \le 10^5$), find the narrowest interval `[L, R]` (smallest `R - L`, ties broken by smallest `L`) containing at least one slot from every department.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force
- **Idea:** Enumerate pairs `(L, R)` of appearing slots and scan all `K` lists to check whether each list contains a slot in `[L, R]`.
- **Why it fails:** Up to $\mathcal{O}(S^3)$ total operations (TLE).

### Approach 2: K-Way Merge with Min-Heap ($\mathcal{O}(S \log K)$)
- **Idea:** When every department list is sorted, keep one pointer per list inside a min-heap alongside `curMax`. Popping the global minimum `curMin` gives the tightest interval starting at `curMin` (`[curMin, curMax]`), then push the next slot from that department's list.

### Approach 3: Tagged Packing + Sort + Sliding Window (Optimal & Format-Safe, $\mathcal{O}(S \log S)$)
- **Key Observation:** Flatten all $S$ slots into `(slot, deptId)` pairs packed cleanly into primitive `long` keys `((long) slot << 16) | deptId` and sort `items[]` once (handles even unsorted department lists!).
- Now any contiguous segment `items[left..right]` covering all `K` distinct departments corresponds to a valid interval `[slot(left), slot(right)]`. A standard two-pointer sweep finds the tightest window in linear time after sorting, and strict `<` width updates automatically select the smallest `L` on ties.

---

## 3. Algorithm

1. Pack all `S` pairs as `(((long) slot) << 16) | deptId` and `Arrays.sort(items)`.
2. Maintain `freq[K]`, `covered = 0`, `left = 0`, and `bestWidth = Long.MAX_VALUE`.
3. For `right = 0` to `S - 1`:
   - Increment `freq[rDept]`; if it was `0`, increment `covered`.
   - While `covered == K`:
     - Update `(bestL, bestR)` if `rVal - lVal < bestWidth`.
     - Decrement `freq[lDept]`; if it reaches `0`, decrement `covered`; `left++`.
4. Return `[bestL, bestR]`.

---

## 4. Dry Run (`Example 1`)

Sorted pairs: `(0,1),(4,0),(5,2),(9,1),(10,0),(12,1),(15,0),(18,2),(20,1),(22,2),(24,0),(26,0),(30,2)`.
Sliding window visits `[0..5]` (5), ..., `[15..20]` (5), `[20..24]` (`(20,1), (22,2), (24,0)`, width `4`) $\implies$ `20 24`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(S \log S)$, where $S \le 10^5$.
- **Space Complexity:** $\mathcal{O}(S + K)$.

---

## 6. Edge Cases

1. **Zero-Width Match (`[5], [5]`):** Outputs `5 5`.
2. **Signed Shift Packing:** `((long) slot << 16) | dept` preserves sign for negative slots in `[-10^5, 10^5]`.
3. **Tie-Breaking:** Strict `<` preserves the smaller `L` when widths tie.

---

## 7. Java Implementation

```java
import java.util.Arrays;

class Solution {
    public int[] smallestRange(int[][] lists) {
        int k = lists.length;
        int total = 0;
        for (int[] list : lists) {
            total += list.length;
        }

        long[] items = new long[total];
        int idx = 0;
        for (int d = 0; d < k; d++) {
            for (int slot : lists[d]) {
                items[idx++] = (((long) slot) << 16) | (d & 0xFFFFL);
            }
        }
        Arrays.sort(items);

        int[] freq = new int[k];
        int covered = 0;
        int left = 0;

        long bestWidth = Long.MAX_VALUE;
        int bestL = 0;
        int bestR = 0;

        for (int right = 0; right < total; right++) {
            int rDept = (int) (items[right] & 0xFFFFL);
            if (freq[rDept]++ == 0) {
                covered++;
            }

            while (covered == k) {
                int lVal = (int) (items[left] >> 16);
                int rVal = (int) (items[right] >> 16);
                long width = (long) rVal - lVal;
                if (width < bestWidth) {
                    bestWidth = width;
                    bestL = lVal;
                    bestR = rVal;
                }

                int lDept = (int) (items[left] & 0xFFFFL);
                if (--freq[lDept] == 0) {
                    covered--;
                }
                left++;
            }
        }

        return new int[]{bestL, bestR};
    }
}
```
