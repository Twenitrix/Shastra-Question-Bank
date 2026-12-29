# Editorial — Smaller (CF 1742F)

## Problem Restatement

Start with $s = \text{"a"}$ and $t = \text{"a"}$. On each query `(d, k, x)`, append $x$ repeated $k$ times to $s$ (`d = 1`) or $t$ (`d = 2`). After every query, decide whether some permutation of $s$ is strictly lexicographically smaller than some permutation of $t$.

## Intuition

A crucial invariant simplifies the entire problem dramatically: **characters are never removed**, and both $s$ and $t$ initially contain `'a'`. Therefore, **both $s$ and $t$ always contain at least one `'a'`.**

To test whether *some* rearrangement makes $s < t$, we should greedily make $s$ as lexicographically small as possible (place `'a'` first) and $t$ as lexicographically large as possible (place its largest character first).

## Brute-Force vs. Optimal Approach

- **Brute Force:** Actually construct $s$ and $t$ and sort them. Impossible because total length can reach $5 \cdot 10^{10}$.
- **Frequency Array Approach:** Maintain `long[26]` character counts for $s$ and $t$, and compare their sorted representations. This works but is unnecessarily complex.
- **Optimal $O(1)$ State Approach:** Notice we only need **four variables**:
  - `long lenS = 1, lenT = 1;` — total lengths of $s$ and $t$.
  - `boolean otherS = false, otherT = false;` — whether $s$ or $t$ contains any character strictly greater than `'a'`.

  On each query `(d, k, x)`:
  1. Scan `x` to set `hasOther = true` if any character differs from `'a'`.
  2. Update `lenS`/`otherS` (if `d == 1`) or `lenT`/`otherT` (if `d == 2`), adding `(long) k * x.length()` to the length.
  3. Output `YES` iff `otherT || (!otherS && lenS < lenT)`.

## Step-by-Step Proof

Check all four combinations of `(otherS, otherT)`:

1. **`otherT == true` (regardless of `otherS`):**
   - String $t$ contains at least one character $c > \text{'a'}$.
   - String $s$ always contains at least one `'a'` (from its initial value).
   - Arrange $s$ to begin with `'a'` and arrange $t$ to begin with $c$.
   - At index $0$, `'a' < c`, so $s < t$ strictly! **Always `YES`.**
   - *(Common pitfall: wrongly thinking `otherS` being true could block `otherT` — it cannot, because $s$ can still place `'a'` at index 0!)*

2. **`otherT == false` and `otherS == true`:**
   - Every rearrangement of $t$ consists solely of `'a'`s (`"aa...a"`).
   - Every rearrangement of $s$ contains some character $c > \text{'a'}$ at some position $p$.
   - If $p < |t|$, then at the first non-`'a'` index of $s$, $s$ has a letter strictly greater than `'a' = t[p]`, so $s > t$.
   - If $p \ge |t|$, then the first $|t|$ characters of $s$ are all `'a'`, so $t$ is a proper prefix of $s$, meaning $t < s$ (i.e., $s > t$).
   - **Always `NO`.**

3. **`otherT == false` and `otherS == false`:**
   - Both $s$ and $t$ contain only `'a'`s, so each has a unique arrangement.
   - $s < t$ strictly if and only if $s$ is a proper prefix of $t$, i.e., `lenS < lenT`.

This covers every possible state cleanly and completely.

## Dry Run

Start: `lenS = 1, lenT = 1, otherS = false, otherT = false`.
1. `2 1 aa` → `lenT = 3, otherT = false`. Check: `false || (true && 1 < 3)` → `YES`.
2. `1 2 a` → `lenS = 3, otherS = false`. Check: `false || (true && 3 < 3)` → `NO`.
3. `2 3 a` → `lenT = 6, otherT = false`. Check: `false || (true && 3 < 6)` → `YES`.
4. `1 2 b` → `lenS = 5, otherS = true`. Check: `false || (false && ...)` → `NO`.
5. `2 3 abca` → `lenT = 18, otherT = true`. Check: `true || ...` → `YES`.

## Edge Cases

1. **Equal lengths of only `'a'`s:** Must return `NO` (strict inequality `<`).
2. **32-bit integer overflow:** `k` up to $10^5$ and $\sum |x|$ up to $5 \cdot 10^5$ can push `lenS` and `lenT` up to $5 \cdot 10^{10} + 1$, overflowing `int`. Using `long` and casting `(long) k * x.length` avoids overflow completely (max value is far below $2^{63} - 1$).
3. **`s` gets a larger letter than `t`, e.g., `s` gets `'z'`, then `t` gets `'b'`:** Still `YES`! Because `s` starts with `'a'` and `t` starts with `'b'`, so `'a' < 'b'`.
4. **Once `otherT` becomes `true`, all remaining queries in that test case output `YES`.**
5. **Single test case with `q = 10^5` and `x = "a"`** vs. **`q = 5` with `|x| = 10^5`**.

## Complexity Analysis

- **Time Complexity:** $O(\sum q + \sum |x|)$ across all test cases. At worst $\approx 6 \times 10^5$ operations.
- **Space Complexity:** $O(\max |x|)$ for reading each token (with buffered I/O).

## Code Walk-Through

1. Read `t`, and for each test case read `q` and initialize `lenS = 1L, lenT = 1L, otherS = false, otherT = false`.
2. For each query, read `d`, `k`, and byte array `x`.
3. Scan `x` for any byte `!= 'a'`; update the appropriate string's `len` and `other` flag.
4. Append `"YES\n"` or `"NO\n"` to `PrintWriter` according to `otherT || (!otherS && lenS < lenT)`.
5. Flush output once at the end.
