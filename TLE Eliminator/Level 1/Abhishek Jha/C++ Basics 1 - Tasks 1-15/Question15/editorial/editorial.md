# Editorial: Hard Compare

The powers can be far too large to construct. Compare their logarithms:
A^B is greater than C^D exactly when B * ln(A) is greater than D * ln(C).
Before comparing floating-point logarithms, factor both bases and check
whether every prime has the same total exponent on both sides. If the powers
are exactly equal, the answer is NO.

## Complexity

- Time: O(sqrt(max(A, C)))
- Extra space: O(number of prime factors)
