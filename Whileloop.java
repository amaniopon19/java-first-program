//Counter-controlled while loop

import java.util.*;

public class Whileloop
{
    static Scanner console = new Scanner(System.in);

    public static void main(String[] args)
    {
        int limit;       //store the number of items
        //in the list
        int number;      //variable to store the number
        int sum;         //variable to store the sum
        int counter;     //loop control variable

        System.out.print("Enter the number of "
                + "integers in the list: ");
        limit = console.nextInt();
        System.out.println();

        sum = 0;
        counter = 0;

        System.out.println("Enter " + limit + " integers.");

        while (counter < limit)
        {
            number = console.nextInt();
            sum = sum + number;
            counter++;
        }

        System.out.printf("The sum of the %d "
                + "numbers = %d%n", limit, sum);

        if (counter != 0)
            System.out.printf("The average = %d%n",
                    (sum / counter));
        else
            System.out.println("No input.");
    }
}