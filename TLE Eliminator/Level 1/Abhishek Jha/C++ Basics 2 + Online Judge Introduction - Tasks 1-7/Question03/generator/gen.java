package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int n = random.nextInt(1_000) + 1;
        System.out.println(n);
        for (int i = 0; i < n; i++) {
            System.out.print((random.nextInt(200_001) - 100_000) + " ");
        }
        System.out.println();
    }
}
