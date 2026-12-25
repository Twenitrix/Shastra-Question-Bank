package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        System.out.println(random.nextInt(99_999) + 2);
    }
}
