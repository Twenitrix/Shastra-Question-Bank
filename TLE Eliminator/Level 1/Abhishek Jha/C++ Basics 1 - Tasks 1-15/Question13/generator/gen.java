package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        char[] operators = {'<', '>', '='};
        System.out.println((random.nextInt(201) - 100) + " "
            + operators[random.nextInt(operators.length)] + " "
            + (random.nextInt(201) - 100));
    }
}
