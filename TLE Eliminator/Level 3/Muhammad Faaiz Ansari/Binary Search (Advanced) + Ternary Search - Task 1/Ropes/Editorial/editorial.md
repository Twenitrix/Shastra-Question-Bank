# Editorial: Ropes

- **Problem:** [Codeforces EDU — Binary Search, Step 2, Problem B: Ropes](https://codeforces.com/edu/course/2/lesson/6/2/practice/contest/283932/problem/B)
- **Difficulty / Topic:** Binary Search on Real Answer, Monotonic Predicate, Floating-Point Precision
- **Time Complexity:** `O(n * I)` where `I = 100` iterations
- **Space Complexity:** `O(n)`

## Intuition

Ask the decision question:
> "Can we cut at least `k` pieces of length `L` from the `n` ropes?"

Each rope of length `a_i` yields `floor(a_i / L)` pieces independently (since we cannot glue remnants together). So the predicate `canCut(L)` is:
```
sum_{i=1..n} floor(a_i / L) >= k
```

Notice that `canCut(L)` is **monotonic**:
- If we can cut at least `k` pieces of length `L`, then we can certainly cut at least `k` pieces of any shorter length `L' < L`.
- If we cannot cut `k` pieces of length `L`, then we cannot cut `k` pieces of any longer length `L' > L`.

This monotonic `TRUE, TRUE, ..., TRUE, FALSE, FALSE, ...` structure lets us binary search directly over real numbers for the maximum feasible `L`.

## Brute-Force vs. Optimal Approach

- **Brute-Force / Fixed Step Search:** Trying increments of `10^-6` across `[0, 10^7]` would take `10^13` steps per rope — completely impossible.
- **Optimal Real Binary Search:** Search in `[0, max(a_i)]` using **100 fixed iterations**. Each iteration halves the interval width:
  `width_100 = max(a_i) / 2^100 <= 10^7 / 1.26 * 10^30 < 10^-23`.
  That far exceeds IEEE-754 `double` precision (`~15–17` significant digits) and avoids infinite loops that can happen with `while (hi - lo > eps)` on large values where ULPs exceed `eps`!

## Proof of Correctness & Overflow Safety

1. **Search bounds:**
   - Lower bound `lo = 0.0` is trivially feasible (`a_i / L -> +inf`).
   - Upper bound `hi = max(a_i)` is chosen so any answer `L <= max(a_i)` lies in `[0, hi]`.
     *(Note: when `k = 1`, `L = max(a_i)` is exact; after `100` iterations, `lo` converges to `max(a_i)` within `< 10^-15` relative error.)*
2. **No division by zero:**  
   Starting from `lo = 0.0, hi >= 1.0`, `mid` is strictly positive in all `100` iterations (`mid >= 1 / 2^100 ≈ 7.9e-31 >> 0`).
3. **No `long` overflow in `cnt`:**  
   Notice the constraint `n <= 10^4, k <= 10^7, a_i <= 10^7`.
   Could `(long)(a_i / mid)` overflow `long` (`9.22 * 10^18`)?
   No! Prove it by invariant:
   - Whenever `hi` decreases to `mid`, `canCut(mid)` was **false**, so `floor(maxA / mid) < k`, which implies `mid > maxA / k >= maxA / 10^7 >= 10^-7`.
   - Since `lo >= 0`, on every iteration `mid = (lo + hi) / 2 > maxA / (2 * k)`.
   - Therefore `a_i / mid <= maxA / mid < 2 * k <= 2 * 10^7`.
   - Using `long` (and early-breaking as soon as `cnt >= k`) prevents both `int` overflow and any risk of `long` overflow.

## Dry-Run Example

Sample 1: `n = 4, k = 11`, `a = [802, 743, 457, 539]`.
- Initial: `lo = 0.0, hi = 802.0`.
- Iter 1: `mid = 401.0` -> pieces: `2 + 1 + 1 + 1 = 5 < 11` -> `hi = 401.0`.
- Iter 2: `mid = 200.5` -> pieces: `4 + 3 + 2 + 2 = 11 >= 11` -> `lo = 200.5`.
- Iter 3: `mid = 300.75` -> pieces: `2 + 2 + 1 + 1 = 6 < 11` -> `hi = 300.75`.
- ...
- After 100 iterations, `lo` converges to `200.5000000000`.

## Edge Cases

- **Minimum values:** `n = 1, k = 1, a = [1]` -> `1.0000000000`.
- **Smallest possible answer:** `n = 1, k = 10^7, a = [1]` -> `0.0000001000` (tests relative precision near `10^-7`).
- **Largest possible answer:** `n = 1, k = 1, a = [10^7]` -> `10000000.0000000000` (tests avoiding ULP infinite loop in `while (hi - lo > eps)`).
- **Large `n`, `k`, and `a_i` together:** `n = 10000, k = 10^7, a_i = 10^7` -> `10000.0000000000` (sum of pieces hits `k` cleanly without overflow).
- **Locale formatting:** Always use `Locale.US` with `String.format(Locale.US, "%.10f", lo)` so the decimal separator is `.` regardless of system locale.

## Complexity Analysis

- **Time Complexity:** `O(n * 100)` — for `n = 10000`, at most `10^6` floating-point divisions (with early exit once `cnt >= k`), running in just a few milliseconds.
- **Space Complexity:** `O(n)` to store the rope lengths.

## Code Walk-Through

1. Read `n`, `k`, and the array `a[n]` while tracking `maxA`.
2. Initialize `lo = 0.0` and `hi = maxA`.
3. Loop `100` times:
   - Compute `mid = lo + (hi - lo) * 0.5`.
   - Count `cnt += (long)(len / mid)` over all ropes, breaking early once `cnt >= k`.
   - If `cnt >= k`, set `lo = mid`; otherwise set `hi = mid`.
4. Format `lo` with `String.format(Locale.US, "%.10f", lo)` and print it.
