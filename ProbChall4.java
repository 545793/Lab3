import java.util.Scanner;
/**
 * ProgChall_4 asks you to input 3 exam scores,
 * and then it calculates the average, and displays the letter grade.
 * 
 * 1) Prompt 3 exam scores with Scanner.
 * 2) Calculate average
 * 3) Use if-else to assign a letter grade.
 * 4) Print the average to 1 decimal place.
 * 5) Displayletter grade.
 * 
 * @ Charita Sree Potluri 
 * @version v1.0
 * @since 09/21/2025
 */
public class ProbChall4 {
    public static void main (String[] args) {
        int exam1, exam2, exam3;
        double average;
        char grade;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter exam 1 score: ");
        exam1 = input.nextInt();

        System.out.print("Enter exam 2 score: ");
        exam2 = input.nextInt();

        System.out.print("Enter exam 3 score: ");
        exam3 = input.nextInt();

        average = ((exam1 + exam2 + exam3) /3.0);

        if (average >= 90) {
            grade = 'A';
        } else if (average >= 80) {
            grade = 'B';
        } else if (average >= 70) {
            grade = 'C';
        } else if (average >= 60) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        System.out.printf("With an avg score of %.1f\n", average);
        System.out.printf("Your grade is: %c\n", grade);
    } 
} 
