import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Random;

public class gen {
    private static int solve(int t, int[] coins) {
        if (t == 0) {
            return 0;
        }
        int inf = t + 1;
        int[] dp = new int[t + 1];
        for (int x = 1; x <= t; x++) {
            dp[x] = inf;
        }
        for (int c : coins) {
            for (int x = c; x <= t; x++) {
                int candidate = dp[x - c] + 1;
                if (candidate < dp[x]) {
                    dp[x] = candidate;
                }
            }
        }
        return (dp[t] > t) ? -1 : dp[t];
    }

    private static Path resolveBaseDir() {
        Path cwd = Paths.get("").toAbsolutePath().normalize();
        if (cwd.getFileName() != null && "Generator".equals(cwd.getFileName().toString())) {
            Path parent = cwd.getParent();
            if (parent != null) {
                return parent;
            }
        }
        return cwd;
    }

    private static void writeCase(Path inDir, Path outDir, int idx, int t, int[] coins) throws IOException {
        int n = coins.length;
        StringBuilder sb = new StringBuilder(n * 8 + 24);
        sb.append(n).append(' ').append(t).append('\n');
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(coins[i]);
        }
        sb.append('\n');

        int ans = solve(t, coins);
        Files.writeString(inDir.resolve(String.format("input%02d.txt", idx)), sb.toString(), StandardCharsets.UTF_8);
        Files.writeString(outDir.resolve(String.format("output%02d.txt", idx)), ans + "\n", StandardCharsets.UTF_8);
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = resolveBaseDir();
        Path inDir = baseDir.resolve("Testcases").resolve("Input");
        Path outDir = baseDir.resolve("Testcases").resolve("Output");
        Files.createDirectories(inDir);
        Files.createDirectories(outDir);

        Random rng = new Random(2002026L);

        // 00..02: Exact PDF sample cases
        writeCase(inDir, outDir, 0, 11, new int[]{1, 2, 5});
        writeCase(inDir, outDir, 1, 3, new int[]{2, 4});
        writeCase(inDir, outDir, 2, 0, new int[]{7});

        // 03..19: Edge and base cases
        writeCase(inDir, outDir, 3, 0, new int[]{1, 2, 3});
        writeCase(inDir, outDir, 4, 1, new int[]{1});
        writeCase(inDir, outDir, 5, 1, new int[]{2});
        writeCase(inDir, outDir, 6, 5, new int[]{10, 20, 30});
        writeCase(inDir, outDir, 7, 6, new int[]{1, 3, 4});       // Greedy trap: 3+3=2 vs 4+1+1=3
        writeCase(inDir, outDir, 8, 18, new int[]{1, 9, 10});     // Greedy trap: 9+9=2 vs 10+1*8=9
        writeCase(inDir, outDir, 9, 14, new int[]{1, 7, 10});     // Greedy trap: 7+7=2
        writeCase(inDir, outDir, 10, 100, new int[]{100});
        writeCase(inDir, outDir, 11, 99, new int[]{100});
        writeCase(inDir, outDir, 12, 17, new int[]{6, 10, 15});   // McNugget impossible case
        writeCase(inDir, outDir, 13, 43, new int[]{6, 9, 20});    // Frobenius number of (6,9,20) = 43 -> -1
        writeCase(inDir, outDir, 14, 44, new int[]{6, 9, 20});    // 44 = 20+24? 20+9+9+6 = 44 (4 coins)
        writeCase(inDir, outDir, 15, 25, new int[]{5, 5, 5, 10}); // Duplicate denominations
        writeCase(inDir, outDir, 16, 100000, new int[]{100000});
        writeCase(inDir, outDir, 17, 99999, new int[]{100000});
        writeCase(inDir, outDir, 18, 100000, new int[]{1});       // Max answer = 100000
        writeCase(inDir, outDir, 19, 100000, new int[]{2, 4, 6}); // Even coins, even target -> 16667? Actually 100000/6 rem 4 -> 16666*6 + 4 = 16667

        // 20..69: Mid-range random stress cases
        for (int idx = 20; idx <= 69; idx++) {
            int n = 5 + rng.nextInt(96);
            int t = 100 + rng.nextInt(9900);
            int[] coins = new int[n];
            int mode = idx % 5;
            if (mode == 0) {
                // Small coins, reachable
                for (int i = 0; i < n; i++) {
                    coins[i] = 1 + rng.nextInt(50);
                }
            } else if (mode == 1) {
                // Multiples of 2 or 3 (often unreachable if t not divisible)
                int step = 2 + (idx % 3);
                for (int i = 0; i < n; i++) {
                    coins[i] = step * (1 + rng.nextInt(500));
                }
            } else if (mode == 2) {
                // Wide spread including coin 1
                coins[0] = 1;
                for (int i = 1; i < n; i++) {
                    coins[i] = 1 + rng.nextInt(t);
                }
            } else if (mode == 3) {
                // Large coins near T
                for (int i = 0; i < n; i++) {
                    coins[i] = Math.max(1, t / 4 + rng.nextInt(t));
                }
            } else {
                // Mixed denominations
                for (int i = 0; i < n; i++) {
                    coins[i] = 1 + rng.nextInt(2000);
                }
            }
            writeCase(inDir, outDir, idx, t, coins);
        }

        // 70..99: Pathological worst-case and max-constraint stress cases (N = 100, T = 100000)
        for (int idx = 70; idx <= 99; idx++) {
            int n = 100;
            int t = 100000;
            int[] coins = new int[n];
            if (idx == 70) {
                // Coin 1 plus primes/large values -> max DP work N*T = 10^7
                coins[0] = 1;
                for (int i = 1; i < n; i++) {
                    coins[i] = 1000 + i * 997;
                }
            } else if (idx == 71) {
                // Coins 1..100
                for (int i = 0; i < n; i++) {
                    coins[i] = i + 1;
                }
            } else if (idx == 72) {
                // All even coins, odd target (T = 99999) -> impossible (-1) after full N*T DP
                t = 99999;
                for (int i = 0; i < n; i++) {
                    coins[i] = 2 * (1 + rng.nextInt(25000));
                }
            } else if (idx == 73) {
                // All multiples of 3, target 100000 (not div by 3) -> impossible (-1)
                for (int i = 0; i < n; i++) {
                    coins[i] = 3 * (1 + rng.nextInt(30000));
                }
            } else if (idx == 74) {
                // Consecutive large coins around 50000
                for (int i = 0; i < n; i++) {
                    coins[i] = 50001 - i;
                }
            } else if (idx == 75) {
                // Greedy-killer powers/non-canonical coins
                coins[0] = 1;
                for (int i = 1; i < n; i++) {
                    coins[i] = Math.min(100000, i * 1000 - 1);
                }
            } else if (idx == 76) {
                // All max coins = 100000
                for (int i = 0; i < n; i++) {
                    coins[i] = 100000;
                }
            } else if (idx == 77) {
                // T = 0 with N = 100
                t = 0;
                for (int i = 0; i < n; i++) {
                    coins[i] = 1 + rng.nextInt(100000);
                }
            } else {
                // Full N = 100, T = 100000 random denominations across full [1, 100000]
                for (int i = 0; i < n; i++) {
                    if (idx % 2 == 0) {
                        coins[i] = 1 + rng.nextInt(100000);
                    } else {
                        coins[i] = 1 + rng.nextInt(5000);
                    }
                }
            }
            writeCase(inDir, outDir, idx, t, coins);
        }
    }
}
