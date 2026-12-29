# Feed with Candy

- **Source:** [Codeforces 436A — Feed with Candy](https://codeforces.com/problemset/problem/436/A)
- **Time Limit:** 1 second
- **Memory Limit:** 256 megabytes

## Problem Statement

Om Nom loves candy. There are `n` candies hanging above the ground, numbered `1` to `n`. The `i`-th candy has:
- A type `t_i` (`0` for caramel, `1` for fruit),
- A height `h_i` from the ground,
- A mass `m_i`.

Initially, Om Nom can jump up to height `x`. He can eat any uneaten candy whose height satisfies `h_i <= current_height`. Each time Om Nom eats a candy of mass `m_i`, his jumping height permanently increases by `m_i` (`current_height = current_height + m_i`).

Om Nom must strictly alternate between candy types: no two consecutively eaten candies may have the same type. He may choose either type `0` or type `1` for his very first candy. Each candy can be eaten at most once.

Find the maximum number of candies Om Nom can eat.

## Input Format

- The first line contains two integers `n` and `x` (`1 <= n, x <= 2000`) — the number of candies and Om Nom's initial jump height.
- Each of the next `n` lines contains three integers `t_i`, `h_i`, and `m_i` (`t_i in {0, 1}`, `1 <= h_i, m_i <= 2000`) — the type, height, and mass of the `i`-th candy.

## Output Format

Print a single integer — the maximum number of candies Om Nom can eat.

## Constraints

- `1 <= n <= 2000`
- `1 <= x <= 2000`
- `t_i in {0, 1}`
- `1 <= h_i <= 2000`
- `1 <= m_i <= 2000`

## Samples

### Sample 1

**Input**
```text
5 3
0 4 3
1 1 4
0 4 2
1 9 1
1 10 2
```

**Output**
```text
5
```

**Explanation**  
Starting with type `1`:
1. Eat candy 2 (`t=1, h=1, m=4`): jump height becomes `3 + 4 = 7`.
2. Eat candy 1 (`t=0, h=4, m=3`): jump height becomes `7 + 3 = 10`.
3. Eat candy 5 (`t=1, h=10, m=2`): jump height becomes `10 + 2 = 12`.
4. Eat candy 3 (`t=0, h=4, m=2`): jump height becomes `12 + 2 = 14`.
5. Eat candy 4 (`t=1, h=9, m=1`): jump height becomes `14 + 1 = 15`.

All `5` candies are eaten.

### Sample 2

**Input**
```text
5 2
0 2 4
1 3 1
0 8 3
0 20 10
1 5 5
```

**Output**
```text
4
```

**Explanation**  
Starting with type `0`:
1. Eat candy 1 (`t=0, h=2, m=4`): jump height becomes `6`.
2. Eat candy 5 (`t=1, h=5, m=5`): jump height becomes `11`.
3. Eat candy 3 (`t=0, h=8, m=3`): jump height becomes `14`.
4. Eat candy 2 (`t=1, h=3, m=1`): jump height becomes `15`.

Candy 4 has height `20 > 15` and type `0` (also no type `0` left reachable), so the maximum is `4`.
