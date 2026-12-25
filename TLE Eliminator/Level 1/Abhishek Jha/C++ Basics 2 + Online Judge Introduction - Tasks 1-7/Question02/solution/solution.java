import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();
        boolean prime = true;
        for (int divisor = 2; divisor * divisor <= x; divisor++) {
            if (x % divisor == 0) {
                prime = false;
                break;
            }
        }
        System.out.println(prime ? "YES" : "NO");
        scanner.close();
    }
}
