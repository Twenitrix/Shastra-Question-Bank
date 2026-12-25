import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.next();
        String secondName1 = scanner.next();
        scanner.next();
        String secondName2 = scanner.next();
        System.out.println(secondName1.equals(secondName2) ? "ARE Brothers" : "NOT");
        scanner.close();
    }
}
