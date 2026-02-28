import java.util.Scanner;
/**
 * This java app will read in three non-negative integers from the keyboard, and
 * display the numbers in increasing order.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/27/2026, (Amelia Durand, v1.0)
 * @version v1.0
 */
public class Sorting
{
    public static void main(String[] args)
    {
        int n1, n2, n3;
        int low, mid, high;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter first number: ");
        n1 = keyboard.nextInt();

        System.out.print("Enter second number: ");
        n2 = keyboard.nextInt();

        System.out.print("Enter third number: ");
        n3 = keyboard.nextInt();

        // n1 is smallest
        if ((n1 <= n2) && (n1 <= n3))
        {
            low = n1;

            if (n2 <= n3)
            {
                mid = n2;
                high = n3;
            }
            else
            {
                mid = n3;
                high = n2;
            }
        }
        // n2 is smallest
        else if (n2 <= n3)
        {
            low = n2;

            if (n1 <= n3)
            {
                mid = n1;
                high = n3;
            }
            else
            {
                mid = n3;
                high = n1;
            }
        }
        // n3 is smallest
        else
        {
            low = n3;

            if (n1 <= n2)
            {
                mid = n1;
                high = n2;
            }
            else
            {
                mid = n2;
                high = n1;
            }
        }

        System.out.println("The inputs sorted smallest to largest are: "
                           + low + " " + mid + " " + high);
    }
}
