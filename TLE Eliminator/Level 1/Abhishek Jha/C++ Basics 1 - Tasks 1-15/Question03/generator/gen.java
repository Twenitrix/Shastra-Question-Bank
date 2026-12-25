package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        long n = Math.floorMod(random.nextLong(), 1_000_000_000_000_000_001L);
        long m = Math.floorMod(random.nextLong(), 1_000_000_000_000_000_001L);
        System.out.println(n + " " + m);
    }
}
