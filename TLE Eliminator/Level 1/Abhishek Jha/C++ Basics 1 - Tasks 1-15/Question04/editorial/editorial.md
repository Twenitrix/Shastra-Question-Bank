# Editorial: Range Sum

The endpoints may be reversed, so first order them as low and high. The
inclusive range contains high - low + 1 numbers. Use the arithmetic-series
formula: count times (low + high), divided by two. Divide the even factor
first to keep the intermediate product safe.

## Complexity

- Time: O(T)
- Extra space: O(T) for the output
