package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int a = random.nextInt(1_000_000) + 1;
        int b = random.nextInt(1_000_000) + 1;
        System.out.println(a + " " + b);
    }
}
