# Editorial: Adjacent Duplicate Removal

## Difficulty
Easy-Medium

## Prerequisites
- Stacks (implemented with a primitive `char[]` array)
- String Processing

---

## Problem Statement
Given a lowercase string $S$ of length up to $10^6$, repeatedly delete pairs of adjacent equal characters until none exist. Output the resulting string, or `EMPTY` if nothing remains.

---

## Intuition & Confluence Property
At first glance, if a string has multiple adjacent duplicate pairs at once (e.g., `"aabb"` or `"abba"`), one might wonder whether the **order** of removals changes the final string.
By a classical confluence property (Church-Rosser):
- Whenever two adjacent pairs overlap (e.g. `"aaa"`), deleting either the left pair or the right pair leaves the exact same single character `"a"`.
- Whenever two adjacent pairs are disjoint, deleting them in either order produces the same string.

Therefore, the final reduced string is **unique** regardless of removal order, and scanning strictly from left to right using a **stack** always finds it in a single pass.

---

## Brute-Force vs. Optimal Approach

### 1. Brute Force Repeated Scanning — $O(|S|^2)$ Time
Repeatedly scan the string from left to right, delete the first adjacent duplicate pair found (e.g. via `StringBuilder.delete`), and restart from the beginning.
For nested strings like `"abc...cc...ba"` of length $10^6$, there are $5 \times 10^5$ removals, each shifting up to $10^6$ characters $\implies O(|S|^2)$ time, which times out completely.

### 2. Optimal Primitive `char[]` Stack — $O(|S|)$ Time, $O(|S|)$ Space
Maintain a stack of surviving characters using a primitive `char[] stack = new char[n]` and an integer pointer `top = 0`:
- For each character `ch` in $S$ from left to right:
  - If `top > 0 && stack[top - 1] == ch`: pop the matching character (`top--`), cancelling the adjacent pair `(stack[top - 1], ch)`.
  - Otherwise: push `ch` onto the stack (`stack[top++] = ch`).
- After processing all characters:
  - If `top == 0`, output `"EMPTY"`.
  - Otherwise, construct and output `new String(stack, 0, top)`.

---

## Edge Cases
1. **Single character (`"a"`):** No pairs possible $\to$ `"a"`.
2. **Odd-length run (`"aaa"`):** First two cancel, third remains $\to$ `"a"`.
3. **Even-length run (`"aaaa"`):** All cancel $\to$ `"EMPTY"`.
4. **Deep nested palindrome (`"abccba"`):** Inner pairs collapse outward (`cc` $\to$ `bb` $\to$ `aa`) $\to$ `"EMPTY"`.
5. **Maximum input length ($|S| = 10^6$):**
   - Reading $S$ with `Scanner` or naive line readers can be slow or fragile; a byte-buffered `FastScanner` using doubling `char[]` reads $10^6$ characters cleanly and fast.
   - Using `char[]` instead of `Deque<Character>` avoids $10^6$ `Character` boxing allocations.

---

## Complexity Analysis
- **Time Complexity:** $O(|S|)$ — every character is pushed at most once and popped at most once.
- **Space Complexity:** $O(|S|)$ — for storing the input string and the primitive `char[|S|]` stack ($\approx 4\text{ MB}$ total).

---

## Dry Run on Sample 1
Input: `S = "abbaca"`

| Step | Character | Action | Stack (`stack[0..top-1]`) |
|------|-----------|--------|---------------------------|
| 1 | `'a'` | Stack empty $\to$ push | `"a"` |
| 2 | `'b'` | Top `'a' != 'b'` $\to$ push | `"ab"` |
| 3 | `'b'` | Top `'b' == 'b'` $\to$ pop | `"a"` |
| 4 | `'a'` | Top `'a' == 'a'` $\to$ pop | `""` (empty) |
| 5 | `'c'` | Stack empty $\to$ push | `"c"` |
| 6 | `'a'` | Top `'c' != 'a'` $\to$ push | `"ca"` |

End of string: `top = 2 > 0` $\implies$ Output `"ca"`.

---

## Code Walk-Through
- `FastScanner.next()` skips leading whitespace and reads contiguous non-whitespace characters into a dynamically resized `char[]` backed by a `1 << 16` byte `InputStream` buffer, cleanly handling strings up to $10^6$ characters.
- `removeAdjacentDuplicates(String s)` uses a primitive `char[] stack` and integer `top` pointer with zero recursion or object boxing.
- Output is printed via `PrintWriter` over `BufferedOutputStream`.
