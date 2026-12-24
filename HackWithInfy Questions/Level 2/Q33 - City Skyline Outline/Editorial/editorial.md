# Editorial: City Skyline Outline

## Difficulty

Hard

## Prerequisites
- Sweep Line Algorithm
- Balanced BST (`TreeMap`) or Priority Queue

## Problem Statement

Given `N` axis-aligned buildings `[Li, Ri)` with height `Hi`, output the key points `(x, new_height)` where the combined skyline's upper contour changes height from left to right.

## Explanation & Approach

### Step 1: Convert Buildings into Events
Each building `[L, R, H]` introduces two vertical boundaries:
- At `x = L`, height `H` becomes active (`+H`).
- At `x = R`, height `H` ends (`-H`).

Sort all `2N` events by `x`-coordinate using `Integer.compare` (preventing subtraction overflow for coordinates up to $10^9$).

### Step 2: Sweep Across Grouped Coordinates
Maintain a frequency map `TreeMap<Integer, Integer>` of currently active building heights (initialized with ground height `0 -> 1`).
At each distinct `x`:
1. Process **all** start and end events occurring at `x` simultaneously (this naturally merges touching buildings and handles concentric overlaps cleanly).
2. Read the current maximum active height `curMax = active.lastKey()`.
3. If `curMax != prevMax`, record key point `(x, curMax)` and update `prevMax`.

## Example

### Input:
```text
2
1 2 1
2 3 1
```

### Trace:
- At `x = 1`: add `1`, `curMax = 1` (changed from `0`) -> emit `(1, 1)`.
- At `x = 2`: remove `1` AND add `1`, `curMax = 1` (same as `prevMax`) -> no key point emitted!
- At `x = 3`: remove `1`, `curMax = 0` -> emit `(3, 0)`.

Output:
```text
2
1 1
3 0
```

## Java Solution

```java
// City Skyline Outline - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();

        int[][] events = new int[2 * n][2];
        for (int i = 0; i < n; i++) {
            int l = scanner.nextInt();
            int r = scanner.nextInt();
            int h = scanner.nextInt();
            events[2 * i][0] = l;
            events[2 * i][1] = h;      // start event (+h)
            events[2 * i + 1][0] = r;
            events[2 * i + 1][1] = -h; // end event (-h)
        }

        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));

        TreeMap<Integer, Integer> active = new TreeMap<>();
        active.put(0, 1);
        int prevMax = 0;

        List<int[]> res = new ArrayList<>();
        int i = 0;
        while (i < 2 * n) {
            int x = events[i][0];
            while (i < 2 * n && events[i][0] == x) {
                int h = events[i][1];
                if (h > 0) {
                    active.put(h, active.getOrDefault(h, 0) + 1);
                } else {
                    int val = -h;
                    int cnt = active.get(val);
                    if (cnt == 1) active.remove(val);
                    else active.put(val, cnt - 1);
                }
                i++;
            }
            int curMax = active.lastKey();
            if (curMax != prevMax) {
                res.add(new int[]{x, curMax});
                prevMax = curMax;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(res.size()).append('\n');
        for (int[] pt : res) {
            sb.append(pt[0]).append(' ').append(pt[1]).append('\n');
        }
        System.out.print(sb);
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \log N)$ for sorting events and maintaining the `TreeMap`.

### Space Complexity:
$O(N)$ auxiliary space.
