import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int even = 0;
        int odd = 0;
        int positive = 0;
        int negative = 0;

        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            if (value % 2 == 0) {
                even++;
            } else {
                odd++;
            }
            if (value > 0) {
                positive++;
            } else if (value < 0) {
                negative++;
            }
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
        System.out.println("Positive: " + positive);
        System.out.println("Negative: " + negative);
        scanner.close();
    }
}
