# Editorial: Book Shop

## Difficulty

Medium

## Prerequisites
- Dynamic Programming
- 0-1 Knapsack
- Rolling Arrays

## Problem Statement

A shop offers `n` books. Book `i` costs `h_i` and contains `s_i` pages. Select a subset of books with a combined cost of at most `x`, maximizing the total number of pages. Each individual book may be purchased at most once.

## Explanation & Approach

### Step 1: Recognize the 0-1 Knapsack

Each book is one distinct item, with price as its weight and pages as its value. A book may be purchased once or skipped. Choosing the most pages per unit of price greedily is not guaranteed to give an optimal subset.

### Step 2: Define the State

Let `dp[b]` be the maximum pages achievable with a budget of at most `b`, using only books processed so far. Initially every state is zero, since selecting nothing is always feasible.

### Step 3: Consider Purchasing the Current Book

For a book of price `h` and pages `s`, either keep the old answer for budget `b`, or purchase the book and extend an optimal earlier selection for budget `b-h`.

`dp[b] = max(dp[b], dp[b-h] + s)` when `b >= h`.

The update covers both possible decisions for the current book.

### Step 4: Update Budgets in Descending Order

Process each book once, visiting budgets from `x` down to `h`. Since `b-h < b`, the predecessor entry has not yet been modified during this book's iteration. It therefore represents earlier books only and prevents selecting the current book twice. An ascending update would allow unintended reuse.

### Step 5: Return the Best Affordable Total

Each state represents an upper budget bound rather than an exact price. After all books are processed, `dp[x]` is the best feasible page count even if the optimal selection spends less than the full budget.

At most 1000 books with 1000 pages each can be selected, so a Java `int` is sufficient.

## Example

### Input:

```text
4 10
4 8 5 3
5 12 8 1
```

### Trace:

Books 1 and 3 cost 9 in total and provide 13 pages. Book 2 alone provides 12 pages, and adding any other book to it exceeds the budget. The other affordable selections do not exceed 13 pages, so 13 is optimal.

### Output:

```text
13
```

## Java Solution

```java
import java.io.*;
import java.util.*;

public class Solution {
    static int maximumPages(int[] prices, int[] pages, int budget) {
        int[] dp = new int[budget + 1];
        for (int i = 0; i < prices.length; i++) {
            for (int b = budget; b >= prices[i]; b--) {
                dp[b] = Math.max(dp[b], dp[b - prices[i]] + pages[i]);
            }
        }
        return dp[budget];
    }

    static String solve(FastScanner fs) throws IOException {
        int n = fs.nextInt(), x = fs.nextInt();
        int[] prices = new int[n], pages = new int[n];
        for (int i = 0; i < n; i++) prices[i] = fs.nextInt();
        for (int i = 0; i < n; i++) pages[i] = fs.nextInt();
        return maximumPages(prices, pages, x) + "\n";
    }

    public static void main(String[] args) throws Exception {
        System.out.print(solve(new FastScanner(System.in)));
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;
        FastScanner(InputStream in) { this.in = in; }
        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }
        int nextInt() throws IOException {
            int c;
            do {
                c = read();
                if (c == -1) throw new EOFException("Missing integer");
            } while (c <= ' ');
            int n = 0;
            while (c >= '0' && c <= '9') {
                n = n * 10 + c - '0';
                c = read();
            }
            return n;
        }
    }
}
```

## Complexity Analysis

- **Time Complexity:** `O(nx)` in the worst case.
- **Space Complexity:** `O(x+n)` for the DP array and book data.

## Source

[Book Shop](https://cses.fi/problemset/task/1158)
