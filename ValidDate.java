import java.util.Scanner;

/**
 * ValidDate program checks whether or not a given mm/dd/yyyy date is valid.
 * 
 * 1) Prompts user for date.
 * 2) Use Scanner to split month, day, year.
 * 3) Use nested logic and switch-case to validate each month.
 * 4) Handle leap years
 * 5) Display if date or reason why unvalid
 * 
 * @Charita Sree Potluri 
 * @version v1.0
 * @since 09/21/2025
 */
public class ValidDate {
    public static void main (String[] args) {
        int month, day, year;

        String temp;
        String output = "";

        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");

        System.out.print("Enter a date (mm/dd/yyyy): ");

        month = keyboard.nextInt();   
        day = keyboard.nextInt();     
        temp = keyboard.nextLine().substring(1); 
        year = Integer.parseInt(temp);         

        boolean isValid = false; 

        if (day < 1) {
            output = "Cannot have less than 1 day in a month.";
        }
        else if (day > 31) {
            output = "Cannot have more than 31 days in any month.";
        }
        else {
            switch (month) {
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    isValid = true;
                    break;

                case 4: case 6: case 9: case 11:
                    if (day <= 30) {
                        isValid = true;
                    } else {
                        output = "Cannot have 31 days in this month.";
                    }
                    break;

                case 2:
                    boolean isLeapYear = false;

                    if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                        isLeapYear = true;
                    }

                    if (isLeapYear) {
                        if (day <= 29) {
                            isValid = true;
                        } else {
                            output = "Cannot have 30 or more days in a leap year.";
                        }
                    } else {
                        if (day <= 28) {
                            isValid = true;
                        } else {
                            output = "Cannot have 29 or more days in a non-leap year.";
                        }
                    }
                    break;

                default:
                    output = "Months must be 1 to 12.";
            } 
        } 

        String dateStr = month + "/" + day + "/" + year;
        if (isValid) {
            System.out.println(dateStr + " is a valid date.");
        } else {
            System.out.println(dateStr + " is not a valid date. " + output);
        }
    } 
} 
