import java.util.Scanner;
/**
 * I will be using Scanner methods in this java app. It will display the averages
 * of different test scores when prompted to, as well as the letter grade assigned 
 * for the test score average.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 2/27/2026, (Amelia Durand, v1.0)
 * @version v1.0
 */
public class ProgressChallenge4
{
    public static void main(String[] args)
    {
        int exam1, exam2, exam3;
        double average;
        char grade;

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter score for exam 1: ");
        exam1 = keyboard.nextInt();

        System.out.print("Enter score for exam 2: ");
        exam2 = keyboard.nextInt();

        System.out.print("Enter score for exam 3: ");
        exam3 = keyboard.nextInt();

        average = (double)(exam1 + exam2 + exam3) / 3;

        if (average >= 90)
            grade = 'A';
        else if (average >= 80)
            grade = 'B';
        else if (average >= 70)
            grade = 'C';
        else if (average >= 60)
            grade = 'D';
        else
            grade = 'F';

        System.out.printf("Average: %.1f\nLetter Grade: %c\n",
                          average, grade);
    }
}