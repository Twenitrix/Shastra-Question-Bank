package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        long n = random.nextInt(1_000_000_000) + 1L;
        long m = random.nextInt(1_000_000_000) + 1L;
        long a = random.nextInt(1_000_000_000) + 1L;
        System.out.println(n + " " + m + " " + a);
    }
}
