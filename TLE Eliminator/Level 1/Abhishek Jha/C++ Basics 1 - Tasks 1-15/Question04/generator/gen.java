package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int tests = 10;
        System.out.println(tests);
        for (int i = 0; i < tests; i++) {
            long left = random.nextInt(1_000_000_000) + 1L;
            long right = random.nextInt(1_000_000_000) + 1L;
            System.out.println(left + " " + right);
        }
    }
}
