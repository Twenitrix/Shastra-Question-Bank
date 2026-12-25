import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char letter = scanner.next().charAt(0);
        if (Character.isLowerCase(letter)) {
            letter = Character.toUpperCase(letter);
        } else {
            letter = Character.toLowerCase(letter);
        }
        System.out.println(letter);
        scanner.close();
    }
}
