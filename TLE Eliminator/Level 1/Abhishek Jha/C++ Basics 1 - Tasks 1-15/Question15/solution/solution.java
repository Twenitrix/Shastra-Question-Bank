import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class solution {
    private static Map<Integer, Long> primePowers(int base, long exponent) {
        Map<Integer, Long> powers = new HashMap<>();
        int remaining = base;
        for (int prime = 2; prime * prime <= remaining; prime++) {
            while (remaining % prime == 0) {
                powers.put(prime, powers.getOrDefault(prime, 0L) + exponent);
                remaining /= prime;
            }
        }
        if (remaining > 1) {
            powers.put(remaining, exponent);
        }
        return powers;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        long b = scanner.nextLong();
        int c = scanner.nextInt();
        long d = scanner.nextLong();

        if (primePowers(a, b).equals(primePowers(c, d))) {
            System.out.println("NO");
        } else {
            double left = b * Math.log(a);
            double right = d * Math.log(c);
            System.out.println(left > right ? "YES" : "NO");
        }
        scanner.close();
    }
}
