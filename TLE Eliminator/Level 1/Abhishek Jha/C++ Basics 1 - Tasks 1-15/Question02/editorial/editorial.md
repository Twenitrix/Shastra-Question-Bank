# Editorial: Sort Numbers

Store the three input values in an array, then sort a copy in ascending order.
Print the sorted copy, a blank line, and finally the original array so the
input order is preserved.

## Algorithm

1. Read `A`, `B`, and `C` into an array.
2. Clone the array and sort the clone.
3. Print each sorted value on its own line.
4. Print a blank line, then print the original values in input order.

## Correctness

Sorting the copied array places the three values in ascending order without
changing the original array. Printing the copy and then the original array
therefore produces both sequences in the required order, including when some
values are equal.

## Complexity

- Time: `O(1)` for three values
- Extra space: `O(1)` for the copied array
