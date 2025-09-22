import java.util.Scanner;

/**
 * ProgChal1 - Converts number (1-3) to Roman numeral
 * @Charita Sree Potluri
 * @version v1.0
 * @since 09/21/2025
 */
public class ProgChal1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number (1-3): ");
        int number = scanner.nextInt();

        switch (number) {
            case 1:
                System.out.println("1 converted to Roman numeral is I");
                break;
            case 2:
                System.out.println("2 converted to Roman numeral is II");
                break;
            case 3:
                System.out.println("3 converted to Roman numeral is III");
                break;
            default:
                System.out.println(number + " is not a valid number. Must be between 1 and 3.");
        }
    }
}
