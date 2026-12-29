# Editorial: Secrets

- **Problem:** [Codeforces 333A — Secrets](https://codeforces.com/problemset/problem/333/A)
- **Difficulty / Topic:** Math, Number Theory, Base-3 Representation, Greedy
- **Time Complexity:** `O(log_3 n)`
- **Space Complexity:** `O(1)`

## Intuition

Every coin has a denomination that is a power of `3`: `1, 3, 9, 27, ..., 3^k`.
We must pay at least `n` such that:
1. **No coin used divides `n`**, and
2. **Removing any single coin** reduces the total sum strictly below `n`.

And we want to **maximize** the number of coins in such a payment.

Think about the smallest power of `3` that does **not** divide `n`; call it `3^m`.
- Every smaller power `3^0, 3^1, ..., 3^(m-1)` divides `n`, so none of those coins are allowed.
- Every allowed coin has denomination `3^k` with `k >= m`, meaning every allowed coin has value at least `3^m`.

To pack as many coins as possible without exceeding `n` after removing a coin, using the **smallest allowed coin** `3^m` is optimal!

## Brute-Force vs. Optimal Approach

- **Brute-Force:** Enumerating combinations of powers of `3` is completely infeasible because `n` can be as large as `10^17` (requiring `O(10^17)` coins if done naively, or huge search spaces).
- **Optimal Closed-Form Formula:** Strip all factors of `3` from `n`:
  ```java
  while (n % 3L == 0L) {
      n /= 3L;
  }
  long ans = n / 3L + 1L;
  ```
  Wait: why does dividing out factors of `3` and computing `t / 3 + 1` equal `floor(n / 3^m) + 1`?
  Let `n = 3^(m-1) * t`, where `3` does not divide `t`. Then:
  - `3^(m-1)` divides `n`, and `3^m = 3 * 3^(m-1)` does **not** divide `n`.
  - Therefore `floor(n / 3^m) = floor((3^(m-1) * t) / (3 * 3^(m-1))) = floor(t / 3)`.

## Proof of Correctness

Let `3^m` be the smallest power of `3` not dividing `n`.

1. **Lower bound (achievability):**  
   Write `n = q * 3^m + r`, where `q = floor(n / 3^m)` and `1 <= r < 3^m` (since `3^m` does not divide `n`, `r > 0`).
   Take `c = q + 1` coins, each of denomination `3^m`:
   - No coin divides `n` (since `3^m` does not divide `n`).
   - Total sum is `(q + 1) * 3^m = q * 3^m + 3^m > q * 3^m + r = n`.
   - Removing any single coin leaves `q * 3^m < q * 3^m + r = n`.
   Thus `q + 1` coins is always achievable.

2. **Upper bound (optimality):**  
   Suppose any valid payment uses `c` coins with total sum `S >= n`, and let `x_min` be the smallest coin in this payment.
   - Because no coin divides `n`, we must have `x_min >= 3^m`.
   - Because removing `x_min` leaves total strictly less than `n`, we have `S - x_min < n`.
   - The remaining `c - 1` coins each have value at least `x_min`, so:
     `(c - 1) * x_min <= S - x_min < n`.
   - Dividing by `x_min`:
     `c - 1 < n / x_min <= n / 3^m`.
   - Since `c - 1` is an integer, `c - 1 <= floor(n / 3^m) = q`.
   - Hence `c <= q + 1`.

Combining both bounds proves the exact maximum number of coins is `floor(n / 3^m) + 1 = floor(t / 3) + 1`.

## Dry-Run Examples

- `n = 1`: `1 % 3 != 0`, so `t = 1`. `ans = 1 / 3 + 1 = 1` (one coin of `3`).
- `n = 4`: `4 % 3 != 0`, so `t = 4`. `ans = 4 / 3 + 1 = 2` (two coins of `3` give `6 >= 4`; removing one gives `3 < 4`).
- `n = 6`: `6 / 3 = 2`, `2 % 3 != 0`, so `t = 2`. `ans = 2 / 3 + 1 = 1` (one coin of `9`).
- `n = 27`: `27 -> 9 -> 3 -> 1`, so `t = 1`. `ans = 1 / 3 + 1 = 1` (one coin of `81`).
- `n = 10^17`: `10^17 % 3 = 2 != 0`, so `t = 10^17`. `ans = 33333333333333333 + 1 = 33333333333333334`.

## Edge Cases

- **Minimum input:** `n = 1` -> `1`.
- **Exact powers of `3`:** `n = 3^k` (including `3^35 = 50031545098999707`) always reduce to `t = 1`, giving answer `1`.
- **Adjacent to large powers of `3`:** `3^35 - 1` and `3^35 + 1` are not divisible by `3`, yielding huge answers (~`1.67 * 10^16`).
- **64-bit integer safety:** `n <= 10^17 < 9.22 * 10^18 = Long.MAX_VALUE`, so `long` handles every input and result with zero overflow.
- **Note on problem phrasing:** Because `n` is divisible by smaller powers of `3` and removing any coin drops the sum below `n`, the classic CF 333A objective is specifically the **maximum** number of coins (paying with a single huge power of `3` always achieves `1` coin trivially).

## Complexity Analysis

- **Time Complexity:** `O(log_3 n)` — at most `35` divisions for `n <= 10^17`.
- **Space Complexity:** `O(1)`.

## Code Walk-Through

1. Read `n` as a `long` using `FastScanner`.
2. While `n % 3L == 0L`, divide `n` by `3L`.
3. Compute `ans = n / 3L + 1L` using integer division.
4. Print `ans` with `PrintWriter`.
