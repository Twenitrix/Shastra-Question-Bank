# Editorial: The last 2 digits

Only the remainder modulo 100 affects the last two digits. After reading each
number, multiply its remainder into the running product and reduce modulo
100. This also keeps the intermediate values small.

## Complexity

- Time: O(1)
- Extra space: O(1)
