import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        StringBuilder answer = new StringBuilder();
        for (int divisor = 1; divisor <= n; divisor++) {
            if (n % divisor == 0) {
                answer.append(divisor).append('\n');
            }
        }
        System.out.print(answer);
        scanner.close();
    }
}
