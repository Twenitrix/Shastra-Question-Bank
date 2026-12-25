package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int a = random.nextInt(10_000_000) + 1;
        long b = random.nextInt(1_000_000) + 1L;
        int c = random.nextInt(10_000_000) + 1;
        long d = random.nextInt(1_000_000) + 1L;
        System.out.println(a + " " + b + " " + c + " " + d);
    }
}
