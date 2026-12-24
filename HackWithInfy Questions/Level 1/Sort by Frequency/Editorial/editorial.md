# Editorial: Sort by Frequency

## Difficulty
Easy-Medium

## Prerequisites
- Primitive Array Sorting
- Run-Length Frequency Counting
- Bit Packing (avoiding object/boxing overhead)

---

## Problem Statement
Given an array $A$ of $N$ positive integers ($1 \le A_i \le 10^9$), reorder the elements so that:
1. Higher-frequency values appear earlier.
2. Equal values are grouped together.
3. Ties in frequency are broken by smaller value first.

---

## Brute-Force vs. Optimal Approach

### 1. Brute Force — $O(N^2)$ Time
For each index, count how many times $A[i]$ appears in the array, then use an $O(N^2)$ comparison sort comparing `(freq(x), x)`. With $N = 10^5$, $N^2 = 10^{10}$ operations causes Time Limit Exceeded.

### 2. Boxed `HashMap` + `Integer[]` Custom Sort — $O(N \log N)$ Time, High Constant Factor
Counting frequencies in a `HashMap<Integer, Integer>` and sorting `Integer[]` or `List<int[]>` works in $O(N \log N)$ time, but boxes every integer into `Integer` objects and creates `N` map entries.

### 3. Optimal Primitive Sort & Bit-Packing — $O(N \log N)$ Time, $O(N)$ Space (Zero Boxing)
1. **Sort a primitive `int[]`:** Sort `a` in ascending order (after a quick deterministic shuffle to prevent adversarial quicksort cases, or via primitive sort). Now identical values sit contiguously.
2. **Compress into `(freq, val)` packed in `long[]`:**
   Walk through the sorted array once to count the frequency `freq` of each unique value `val`.
   How do we sort unique entries by `freq` descending, then `val` ascending, using a single primitive `long[]` without objects?
   Notice:
   - $1 \le \text{freq} \le N \le 10^5$, so `invFreq = n - freq` lies in $[0, N - 1]$. Larger `freq` produces a **smaller** `invFreq`.
   - $1 \le \text{val} \le 10^9 < 2^{31}$, so `val` fits cleanly in the lower 32 unsigned bits.
   - Pack each unique group into a non-negative 64-bit `long`:
     $$\text{key} = (\text{long})(\text{n} - \text{freq}) \ll 32 \mid (\text{val} \ \& \ \text{0xFFFFFFFFL})$$
3. **Sort `long[] keys`:** Standard ascending `Arrays.sort(keys, 0, uniqueCount)` orders smaller `invFreq` (larger `freq`) first, and breaks ties by smaller `val` first!
4. **Emit output:** For each `key` in `keys[0 .. uniqueCount - 1]`, unpack `freq = n - (int)(key >>> 32)` and `val = (int) key`, and append `val` `freq` times to the output buffer.

---

## Edge Cases
1. **$N = 1$:** Single element is printed as-is.
2. **All elements identical:** `uniqueCount = 1`, emits `val` $N$ times.
3. **All elements distinct:** Every element has `freq = 1`, so tie-breaking sorts the entire array in ascending order.
4. **Large values up to $10^9$:** Packing into `long` (high 32 bits for `n - freq`, low 32 bits for `val`) handles values up to $2^{31} - 1$ with zero overflow or sign issues because `n - freq >= 0` and `val >= 1`.
5. **Adversarial input order:** Shuffling before `Arrays.sort` ensures expected $O(N \log N)$ runtime even on reverse-sorted or organ-pipe inputs.

---

## Complexity Analysis
- **Time Complexity:** $O(N \log N)$ — sorting `int[N]`, $O(N)$ run-length pass, sorting `long[U]` where $U \le N$, and $O(N)$ output emission.
- **Space Complexity:** $O(N)$ — primitive arrays `a` ($N$ ints) and `keys` ($N$ longs max), zero heap-allocated wrapper objects.

---

## Dry Run on Sample 1
Input: `N = 8`, `A = [4, 4, 1, 2, 2, 3, 3, 3]`

1. **Sort `A`:** `[1, 2, 2, 3, 3, 3, 4, 4]`
2. **Count runs & pack `(8 - freq, val)`:**
   - `val = 1, freq = 1` $\to$ `(7 << 32) | 1`
   - `val = 2, freq = 2` $\to$ `(6 << 32) | 2`
   - `val = 3, freq = 3` $\to$ `(5 << 32) | 3`
   - `val = 4, freq = 2` $\to$ `(6 << 32) | 4`
3. **Sort `keys` ascending:**
   - `(5 << 32) | 3` $\to$ `freq = 3, val = 3`
   - `(6 << 32) | 2` $\to$ `freq = 2, val = 2`
   - `(6 << 32) | 4` $\to$ `freq = 2, val = 4`
   - `(7 << 32) | 1` $\to$ `freq = 1, val = 1`
4. **Emit:** `3 3 3 2 2 4 4 1`

---

## Code Walk-Through
- `FastScanner` reads `N` and `int[] a` using a `1 << 16` byte buffer.
- `shuffleInt(a)` / `shuffleLong(keys, u)` use a fast deterministic SplitMix/XORShift permutation before `Arrays.sort` for rock-solid performance.
- A buffered `StringBuilder` flushed periodically to `PrintWriter` outputs up to $10^5$ integers cleanly in milliseconds.
