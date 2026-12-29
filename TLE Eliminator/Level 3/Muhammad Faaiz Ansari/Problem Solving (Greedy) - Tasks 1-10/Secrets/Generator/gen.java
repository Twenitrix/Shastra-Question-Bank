import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Random;

public class gen {
    private static final long SEED = 333001L;
    private static final long MAX_N = 100_000_000_000_000_000L; // 10^17
    private static final long POW3_35 = 50_031_545_098_999_707L; // 3^35
    private static final long POW3_34 = 16_677_181_699_666_569L; // 3^34

    private static long solve(long n) {
        while (n % 3L == 0L) {
            n /= 3L;
        }
        return n / 3L + 1L;
    }

    private static long pow3(int exp) {
        long res = 1L;
        for (int i = 0; i < exp; i++) {
            res *= 3L;
        }
        return res;
    }

    public static void main(String[] args) throws IOException {
        Path baseDir = Paths.get(args.length > 0 ? args[0] : "../Testcases");
        Path inputDir = baseDir.resolve("Input");
        Path outputDir = baseDir.resolve("Output");
        Files.createDirectories(inputDir);
        Files.createDirectories(outputDir);

        Random rng = new Random(SEED);

        long[] edgeCases = new long[] {
            1L, 2L, 3L, 4L, 5L,
            6L, 7L, 8L, 9L, 10L,
            11L, 12L, 13L, 15L, 18L,
            26L, 27L, 28L, 81L, 100L
        };

        long[] worstCases = new long[] {
            MAX_N,
            MAX_N - 1L,
            MAX_N - 2L,
            MAX_N - 3L,
            MAX_N - 4L,
            POW3_35,
            POW3_35 - 1L,
            POW3_35 + 1L,
            POW3_35 - 2L,
            POW3_35 + 2L,
            POW3_34,
            POW3_34 * 2L,
            POW3_34 * 4L,
            POW3_34 * 5L,
            POW3_34 * 5L - 1L,
            POW3_34 * 5L + 1L,
            pow3(33) * 10L,
            pow3(33) * 11L,
            pow3(33) * 17L,
            pow3(32) * 53L,
            pow3(30) * 485_000L,
            pow3(25) * 117_000L,
            pow3(20) * 28_600_000L,
            pow3(15) * 6_900_000_000L,
            99_999_999_999_999_989L,
            99_999_999_999_999_997L,
            3_000_000_000_000_000L,
            9_000_000_000_000_000L,
            81_000_000_000_000_000L,
            pow3(34) * 5L + 3L
        };

        for (int tc = 0; tc < 100; tc++) {
            long n;
            if (tc < 20) {
                n = edgeCases[tc];
            } else if (tc < 70) {
                int mode = (tc - 20) % 5;
                if (mode == 0) {
                    int e = 2 + rng.nextInt(25);
                    long p = pow3(e);
                    long mult = 1L + (Math.abs(rng.nextLong()) % Math.min(1000L, MAX_N / p));
                    n = p * mult;
                } else if (mode == 1) {
                    int e = 3 + rng.nextInt(32);
                    long p = pow3(e);
                    int offset = rng.nextBoolean() ? 1 : -1;
                    n = p + offset;
                } else if (mode == 2) {
                    long bound = (long) Math.pow(10.0, 2.0 + rng.nextDouble() * 14.0);
                    n = 1L + (Math.abs(rng.nextLong()) % Math.max(1L, Math.min(bound, MAX_N)));
                } else if (mode == 3) {
                    int e = 3 + rng.nextInt(30);
                    long p = pow3(e);
                    long val = p * 2L;
                    n = (val <= MAX_N) ? val : p;
                } else {
                    long base = 1_000_000_000L + (Math.abs(rng.nextLong()) % 90_000_000_000_000L);
                    n = Math.min(MAX_N, base * 3L + (tc % 3));
                    if (n < 1L) {
                        n = 1L;
                    }
                }
            } else {
                n = worstCases[tc - 70];
            }

            if (n < 1L) {
                n = 1L;
            }
            if (n > MAX_N) {
                n = MAX_N;
            }

            String name = String.format(Locale.US, "%02d.txt", tc);
            long ans = solve(n);

            try (BufferedWriter iw = Files.newBufferedWriter(inputDir.resolve("input" + name), StandardCharsets.UTF_8)) {
                iw.write(Long.toString(n));
                iw.write('\n');
            }
            try (BufferedWriter ow = Files.newBufferedWriter(outputDir.resolve("output" + name), StandardCharsets.UTF_8)) {
                ow.write(Long.toString(ans));
                ow.write('\n');
            }
        }
    }
}
