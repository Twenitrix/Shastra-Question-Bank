import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Scanner;

public class solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BigDecimal value = new BigDecimal(scanner.next());
        BigDecimal normalized = value.stripTrailingZeros();

        if (normalized.scale() <= 0) {
            System.out.println("int " + normalized.toBigIntegerExact());
        } else {
            BigInteger integerPart = value.toBigInteger();
            BigDecimal fractionalPart = value.subtract(new BigDecimal(integerPart))
                .stripTrailingZeros();
            System.out.println("float " + integerPart + " "
                + fractionalPart.toPlainString());
        }
        scanner.close();
    }
}
