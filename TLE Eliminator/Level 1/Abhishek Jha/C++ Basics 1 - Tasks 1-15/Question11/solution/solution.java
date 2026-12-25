import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long product = 1;
        for (int i = 0; i < 4; i++) {
            product = (product * (scanner.nextLong() % 100)) % 100;
        }
        System.out.println(product);
        scanner.close();
    }
}
