# Editorial: Primes from 1 to n

Check each number from 2 through N for divisors up to its square root. Append
numbers with no such divisor to the output, separating them with spaces.

## Complexity

- Time: O(N sqrt(N))
- Extra space: O(number of primes) for the output
