# Editorial: Subarrays Within a Band

## 1. Problem Overview

Given an integer array `A` of length $N$ ($1 \le N \le 10^5$, $|A_i| \le 10^4$) and `[LO, HI]` ($|\text{LO}| \le |\text{HI}| \le 10^9$), count all contiguous subarrays `[l..r]` whose sum lies in `[LO, HI]`.

---

## 2. Approaches & Intuition

### Approach 1: Brute Force
- **Idea:** Check all $\binom{N+1}{2}$ pairs `(l, r)` using prefix sums in $\mathcal{O}(N^2)$.
- **Why it fails:** Takes $\sim 5 \times 10^9$ steps for $N = 10^5$ (TLE). Also, ordinary positive sliding window fails because negative elements make prefix sums non-monotonic.

### Approach 2: Prefix Sums + Merge Sort Divide & Conquer (Optimal)
- **Key Observation:** Using prefix sums `P[0..N]` (`P[0]=0`, $P[i] = \sum_{k=0}^{i-1} A[k]$), a subarray `[l..r-1]` has sum in `[LO, HI]` iff `LO <= P[r] - P[l] <= HI` (`0 <= l < r <= N`).
- **Divide & Conquer:** Recursively count valid pairs inside `[left..mid]` and `[mid+1..right]` while **sorting** each half. To count cross-pairs `(i, j)` with `i <= mid < j`:
  - Both halves are now sorted! As `i` increases left-to-right, `P[i]` increases, so the valid right-half window `[loPtr, hiPtr)` satisfying `P[j] >= P[i] + LO` and `P[j] <= P[i] + HI` shifts monotonically rightward.
  - Thus two pointers scan `[mid+1..right]` in $\mathcal{O}(\text{len})$ total time before merging the two halves.

*(Alternative $\mathcal{O}(N \log N)$ approach: Coordinate-compress `P[i]` and query range `[P[i] - HI, P[i] - LO]` in a Fenwick Tree.)*

---

## 3. Algorithm

1. Compute `long[] prefix = new long[n + 1]` and `long[] temp = new long[n + 1]`.
2. In `sortAndCount(left, right)`:
   - Return `0` if `left >= right`.
   - Split at `mid`, sum left + right recursive counts.
   - Sweep `loPtr` (`prefix[loPtr] - prefix[i] < lo`) and `hiPtr` (`prefix[hiPtr] - prefix[i] <= hi`) across `[mid+1..right]`, adding `hiPtr - loPtr`.
   - Merge sorted `prefix[left..mid]` and `prefix[mid+1..right]` via `temp[]`.

---

## 4. Dry Run (`A = [-2, 5, -1], LO = -2, HI = 2`)

- `P = [0, -2, 3, 2]`.
- Left half `[0, -2]` $\to$ `(0,1)` gives `-2` (`+1`), sorted `[-2, 0]`.
- Right half `[3, 2]` $\to$ `(2,3)` gives `-1` (`+1`), sorted `[2, 3]`.
- Cross pairs `[-2, 0]` vs `[2, 3]`: `P[i] = 0` pairs with `P[j] = 2` (`2 - 0 = 2`, `+1`). Total = `3`.

---

## 5. Complexity Analysis

- **Time Complexity:** $\mathcal{O}(N \log N)$.
- **Space Complexity:** $\mathcal{O}(N)$.

---

## 6. Edge Cases

1. **64-bit Answer (`long`):** All-zero array of length $10^5$ with `LO <= 0 <= HI` gives $5{,}000{,}050{,}000 > 2^{31}-1$.
2. **Negative Elements:** Merge-sort counting handles arbitrary drops in prefix sums without monotonicity assumptions.

---

## 7. Java Implementation

```java
class Solution {
    public long countRangeSum(int[] nums, long lo, long hi) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        long[] temp = new long[n + 1];
        return sortAndCount(prefix, temp, 0, n, lo, hi);
    }

    private long sortAndCount(long[] prefix, long[] temp, int left, int right, long lo, long hi) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        long count = sortAndCount(prefix, temp, left, mid, lo, hi)
                   + sortAndCount(prefix, temp, mid + 1, right, lo, hi);

        int loPtr = mid + 1;
        int hiPtr = mid + 1;
        for (int i = left; i <= mid; i++) {
            while (loPtr <= right && prefix[loPtr] - prefix[i] < lo) {
                loPtr++;
            }
            while (hiPtr <= right && prefix[hiPtr] - prefix[i] <= hi) {
                hiPtr++;
            }
            count += (hiPtr - loPtr);
        }

        int p1 = left, p2 = mid + 1, idx = left;
        while (p1 <= mid && p2 <= right) {
            temp[idx++] = (prefix[p1] <= prefix[p2]) ? prefix[p1++] : prefix[p2++];
        }
        while (p1 <= mid) {
            temp[idx++] = prefix[p1++];
        }
        while (p2 <= right) {
            temp[idx++] = prefix[p2++];
        }
        System.arraycopy(temp, left, prefix, left, right - left + 1);

        return count;
    }
}
```
