package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println((random.nextInt(999_999_999) + 2L) + " "
            + (random.nextInt(999_999_999) + 2L) + " "
            + (random.nextInt(999_999_999) + 2L) + " "
            + (random.nextInt(999_999_999) + 2L));
    }
}
