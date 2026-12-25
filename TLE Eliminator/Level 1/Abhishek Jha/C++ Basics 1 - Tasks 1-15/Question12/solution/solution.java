import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long a = scanner.nextLong();
        char operator = scanner.next().charAt(0);
        long b = scanner.nextLong();
        scanner.next();
        long c = scanner.nextLong();

        long result;
        if (operator == '+') {
            result = a + b;
        } else if (operator == '-') {
            result = a - b;
        } else {
            result = a * b;
        }

        System.out.println(result == c ? "Yes" : Long.toString(result));
        scanner.close();
    }
}
