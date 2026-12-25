package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        char letter = (char) (random.nextBoolean()
            ? 'a' + random.nextInt(26)
            : 'A' + random.nextInt(26));
        System.out.println(letter);
    }
}
