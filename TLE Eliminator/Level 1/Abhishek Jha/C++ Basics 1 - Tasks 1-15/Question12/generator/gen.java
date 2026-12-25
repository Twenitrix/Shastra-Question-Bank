package generator;

import java.util.Random;

public class gen {
    public static void main(String[] args) {
        Random random = new Random();
        int a = random.nextInt(101);
        int b = random.nextInt(101);
        char[] operators = {'+', '-', '*'};
        char operator = operators[random.nextInt(operators.length)];
        int result = operator == '+' ? a + b : operator == '-' ? a - b : a * b;
        if (random.nextBoolean()) {
            result = random.nextInt(200_001) - 100_000;
        }
        System.out.println(a + " " + operator + " " + b + " = " + result);
    }
}
