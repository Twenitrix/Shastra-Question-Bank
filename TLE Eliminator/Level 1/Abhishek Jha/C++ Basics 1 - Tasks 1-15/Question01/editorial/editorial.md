# Editorial: Multiples

Both numbers are positive, so each can safely be used as a divisor. Check
whether `A % B` or `B % A` is zero. If either remainder is zero, one number is
a multiple of the other; otherwise, neither is.

## Algorithm

1. Read `A` and `B`.
2. If `A % B == 0` or `B % A == 0`, print `Multiples`.
3. Otherwise, print `No Multiples`.

## Correctness

An integer `X` is divisible by `Y` exactly when `X % Y == 0`. The two checks
test both possible directions of divisibility, so the algorithm prints
`Multiples` exactly when the condition in the problem is satisfied.

## Complexity

- Time: `O(1)`
- Extra space: `O(1)`
