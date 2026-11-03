import java.util.Scanner;

public class Counter2
{
    public static void main(String[] args)
    {
        Scanner console = new Scanner(System.in);

        int i;
        int newNum;
        int sum;
        int average;

        System.out.println("Enter five Numbers");

        System.out.println("Hit enter after each one");
        sum = 0;

        for (i = 0; i < 5; i++)
        {
            newNum = console.nextInt();
            sum = sum + newNum;
        }

        average = sum / 5;

        System.out.println("The sum is " + sum);
        System.out.println("The average is " + average);

        console.close();
    }
}
