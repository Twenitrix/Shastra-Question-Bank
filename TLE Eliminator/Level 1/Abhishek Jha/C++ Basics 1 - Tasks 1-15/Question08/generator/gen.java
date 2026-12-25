package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int a = random.nextInt(200_001) - 100_000;
        int b = random.nextInt(200_001) - 100_000;
        int c = random.nextInt(200_001) - 100_000;
        System.out.println(a + " " + b + " " + c);
    }
}
