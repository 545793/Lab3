import java.util.Scanner;
/**
 * Sorting - Reads 3 non-negative integers and sorts them
 * 
 * 1) Prompt to input 3 different numbers
 * 2) Determine which is smallest using nested if statements
 * 3) Assign values to low, med, and high
 * 4) Show the sorted numbers
 * 
 * @Charita Sree Potluri 
 * @version v1.0
 * @since 09/21/2025
 */
public class Sorting {
    public static void main (String[] args) {
        int n1, n2, n3;
        int low, med, high;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        n1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        n2 = scanner.nextInt();

        System.out.print("Enter third number: ");
        n3 = scanner.nextInt();
        if ((n1 <= n2) && (n1 <= n3)) {
            low = n1;
            if (n2 <= n3) {
                med = n2;
                high = n3;
            } else {
                med = n3;
                high = n2;
            }
        }
        else if (n2 <= n1 && n2 <= n3) {
            low = n2;
            if (n1 <= n3) {
                med = n1;
                high = n3;
            } else {
                med = n3;
                high = n1;
            }
        }
        else {
            low = n3;
            if (n1 <= n2) {
                med = n1;
                high = n2;
            } else {
                med = n2;
                high = n1;
            }
        }

        System.out.println("The inputs sorted smallest to largest are: " + low + " " + med + " " + high);
    } 
} 
