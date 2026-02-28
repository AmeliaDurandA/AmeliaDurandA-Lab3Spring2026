import java.util.Scanner;
/**
 * I will be using a switch statement in this java app. It will prompt the user
 * to enter a number ranging from 1 to 10, then display that number as its
 * Roman numeral version.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/27/2026, (Amelia Durand, v1.3)
 * @version v1.3
 */
public class ProbChall_1
{
    public static void main(String[] args)
    {
        int number;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter a number between 1 and 3: ");
        number = keyboard.nextInt();

        switch(number)
        {
            case 1:
                System.out.println("The Roman numeral is I");
                break;

            case 2:
                System.out.println("The Roman numeral is II");
                break;

            case 3:
                System.out.println("The Roman numeral is III");
                break;

            default:
                System.out.println(number +
                    " is not a valid number. Must be between 1 and 3.");
        }
    }
}

