import java.util.Scanner;
/**
 * This java app will perform and read a String from the key board to test
 * whether it contains a valid date. It is both the longest, and most
 * difficult coding I have done yet.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/27/2026, (Amelia Durand, v3.0)
 * @version v3.0
 */
public class ValidDate
{
    public static void main(String[] args)
    {
        // int vars
        int month, day, year;

        // String vars
        String temp, output;

        // Scanner object
        Scanner keyboard = new Scanner(System.in);

        // change delimiter to "/"
        keyboard.useDelimiter("/");

        // blank output message
        output = "";

        // prompt user
        System.out.print("Enter a date (mm/dd/yyyy): ");

        // read month and day
        month = keyboard.nextInt();
        day = keyboard.nextInt();

        // remaining buffer contains "/yyyy"
        temp = keyboard.nextLine().substring(1);

        // convert String to int
        year = Integer.parseInt(temp);

        // validity flag
        boolean isValid = false;

        // ---------- DAY RANGE CHECK ----------
        if (day < 1)
        {
            output = "Cannot have less than 1 day in a month.";
        }
        else if (day > 31)
        {
            output = "Cannot have more than 31 days in any month.";
        }
        else
        {
            // ---------- MONTH CHECK ----------
            switch (month)
            {
                // 31-day months
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    isValid = true;
                    break;

                // 30-day months
                case 4:
                case 6:
                case 9:
                case 11:
                    if (day <= 30)
                        isValid = true;
                    else
                        output = "Cannot have 31 days in this month.";
                    break;

                // February
                case 2:
                    boolean isLeapYear = false;

                    if (year % 400 == 0 ||
                       (year % 4 == 0 && !(year % 100 == 0)))
                    {
                        isLeapYear = true;
                    }

                    if (isLeapYear)
                    {
                        if (day <= 29)
                            isValid = true;
                        else
                            output =
                              "Cannot have 30 or more days in a leap year.";
                    }
                    else
                    {
                        if (day <= 28)
                            isValid = true;
                        else
                            output =
                              "Cannot have 29 or more days in a non-leap year.";
                    }
                    break;

                // invalid month
                default:
                    output = "Months must be 1 to 12.";
            }
        }

        // ---------- OUTPUT ----------
        if (isValid)
        {
            System.out.println(month + "/" + day + "/" + year
                    + " is a valid date.");
        }
        else
        {
            System.out.println(month + "/" + day + "/" + year
                    + " is not a valid date. " + output);
        }
    }
}