import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int weight = scanner.nextInt();
        System.out.println(weight > 2 && weight % 2 == 0 ? "YES" : "NO");
        scanner.close();
    }
}
