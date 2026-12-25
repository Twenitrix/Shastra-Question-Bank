package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int k = random.nextInt(3_001);
        int sum = random.nextInt(3 * k + 1);
        System.out.println(k + " " + sum);
    }
}
