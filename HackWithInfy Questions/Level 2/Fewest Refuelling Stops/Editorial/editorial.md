# Editorial: Fewest Refuelling Stops

## 1. Problem Overview

A truck starts at position `0` with `F` litres of fuel (`1 L = 1 km`) heading to `T` ($1 \le T, F \le 10^9$). There are $N$ stations ($0 \le N \le 500$) at increasing positions $P_i < T$ offering $G_i \le 10^9$ litres. Return the minimum stops to reach `T`, or `-1` if impossible.

---

## 2. Approaches & Intuition

### Approach 1: Dynamic Programming ($\mathcal{O}(N^2)$ Time, $\mathcal{O}(N)$ Space)
- **Idea:** Let `dp[k]` be the furthest distance reachable using exactly `k` refuelling stops among processed stations (`dp[0] = F`). For each station `(P_i, G_i)`, transition `for t = i..0: if dp[t] >= P_i, dp[t+1] = max(dp[t+1], dp[t] + G_i)`. Finally return smallest `k` with `dp[k] >= T`.
- **Tradeoff:** Completely valid for $N \le 500$, taking $\mathcal{O}(N^2)$ time, though avoidable with a greedy priority queue.

### Approach 2: Greedy with Max-Heap (Optimal: $\mathcal{O}(N \log N)$ Time)
- **Key Observation:** Because the tank capacity is unlimited, stopping at any subset of stations simply increases total distance capability (`reach = F + sum(G_i)`). Rather than committing to stops eagerly when passing a station, we drive forward as far as `reach` permits and drop every passed station's `G_i` into a **max-heap**.
- **Retrospective Refuel:** Whenever `reach < nextPos` (`P_i` or `T`), we *must* have stopped at least once earlier to reach `nextPos`. Greedily pulling the **largest** skipped `G_i` from the max-heap extends `reach` maximally per stop.

---

## 3. Algorithm

1. Initialize `reach = startFuel`, `stops = 0`, and max-heap `PriorityQueue<Long>`.
2. Loop `i = 0` to `N`:
   - Set `pos = (i < N) ? P[i] : target`.
   - While `reach < pos`:
     - If heap is empty, return `-1`.
     - Add `maxHeap.poll()` to `reach` and increment `stops`.
   - If `i < N`, offer `G[i]` to `maxHeap`.
3. Return `stops`.

---

## 4. Dry Run (`T=100, F=10, [(10,60), (20,30), (30,30), (60,40)]`)

- `pos = 10`: `reach = 10 >= 10`. Heap: `[60]`.
- `pos = 20`: `10 < 20` $\implies$ pop `60` (`reach = 70, stops = 1`). Heap: `[30]`.
- `pos = 30, 60`: `reach = 70 >= 60`. Heap: `[40, 30, 30]`.
- `pos = 100`: `70 < 100` $\implies$ pop `40` (`reach = 110, stops = 2`). Done $\implies$ `2`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N \log N)$ — each station enters and leaves the heap at most once.
- **Space Complexity:** $\mathcal{O}(N)$ for the heap.

---

## 6. Edge Cases

1. **`N = 0`:** Returns `0` if `F >= T`, else `-1`.
2. **Arriving with `0` Fuel:** `while (reach < pos)` uses strict `<`, allowing exact-zero arrivals.
3. **64-bit `long` Reach:** Sum of up to `500` stations of $10^9$ fuel reaches $5 \times 10^{11}$, overflowing 32-bit `int`.

---

## 7. Java Implementation

```java
import java.util.Collections;
import java.util.PriorityQueue;

class Solution {
    public int minRefuelStops(long target, long startFuel, long[][] stations) {
        PriorityQueue<Long> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long reach = startFuel;
        int stops = 0;
        int n = stations.length;

        for (int i = 0; i <= n; i++) {
            long pos = (i < n) ? stations[i][0] : target;
            while (reach < pos) {
                if (maxHeap.isEmpty()) {
                    return -1;
                }
                reach += maxHeap.poll();
                stops++;
            }
            if (i < n) {
                maxHeap.offer(stations[i][1]);
            }
        }

        return stops;
    }
}
```
