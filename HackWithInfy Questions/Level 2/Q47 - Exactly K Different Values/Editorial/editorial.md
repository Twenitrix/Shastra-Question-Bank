# Editorial: Exactly K Different Values

## Difficulty

Hard

## Prerequisites
- Sliding Window / Two Pointers
- Coordinate Compression

## Problem Statement

Count contiguous subarrays of an array of size `N` (`N <= 2 * 10^5`) that contain **exactly** `K` distinct elements.

## Explanation & Approach

### Step 1: At-Most Decomposition
Directly maintaining a window with *exactly* `K` distinct elements is tricky because moving `left` might shrink or stay valid. Instead, notice:
$$\text{exactly}(K) = \text{atMost}(K) - \text{atMost}(K - 1)$$
where `atMost(k)` counts subarrays having `<= k` distinct values.

### Step 2: Sliding Window for `atMost(k)`
Maintain window `[left, right]` with frequency array `freq` (coordinate-compressing input values first so arbitrary values never go out of bounds):
1. Expand `right`, incrementing `distinct` when `freq[a[right]]` goes from `0` to `1`.
2. While `distinct > k`, shrink `left` and decrement `distinct` when a frequency hits `0`.
3. Every suffix of `[left, right]` ending at `right` is valid, adding `right - left + 1` (using `long` since total subarrays can reach $\approx 2 \times 10^{10}$).

## Example

### Input:
```text
5 2
1 2 1 2 3
```

### Trace:
- `atMost(2) = 1 + 2 + 3 + 4 + 2 = 12`.
- `atMost(1) = 1 + 1 + 1 + 1 + 1 = 5`.
- `exactly(2) = 12 - 5 = 7`.

Output: `7`

## Java Solution

```java
// Exactly K Different Values - Solution/Solution.java
import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        int k = scanner.nextInt();
        int[] a = new int[n];
        int[] sorted = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt();
            sorted[i] = a[i];
        }

        Arrays.sort(sorted);
        int uniq = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) sorted[uniq++] = sorted[i];
        }
        int[] comp = new int[n];
        for (int i = 0; i < n; i++) {
            comp[i] = Arrays.binarySearch(sorted, 0, uniq, a[i]);
        }

        System.out.println(atMost(comp, uniq, k) - atMost(comp, uniq, k - 1));
    }

    static long atMost(int[] a, int uniq, int k) {
        if (k <= 0) return 0;
        int[] freq = new int[uniq];
        int distinct = 0, left = 0;
        long total = 0;
        for (int right = 0; right < a.length; right++) {
            if (freq[a[right]]++ == 0) distinct++;
            while (distinct > k) {
                if (--freq[a[left]] == 0) distinct--;
                left++;
            }
            total += right - left + 1;
        }
        return total;
    }
}
```

## Time Complexity

### Total Time Complexity:
$O(N \log N)$ for coordinate compression (or $O(N)$ when using a `HashMap`), and $O(N)$ per sliding window pass.

### Space Complexity:
$O(N)$ auxiliary space.
