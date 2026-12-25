import java.util.Scanner;

public class solution {
    private static boolean isPrime(int value) {
        for (int divisor = 2; divisor * divisor <= value; divisor++) {
            if (value % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        StringBuilder answer = new StringBuilder();
        for (int value = 2; value <= n; value++) {
            if (isPrime(value)) {
                if (answer.length() > 0) {
                    answer.append(' ');
                }
                answer.append(value);
            }
        }
        System.out.println(answer);
        scanner.close();
    }
}
