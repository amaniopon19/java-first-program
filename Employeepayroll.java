import java.io.FileReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class Employeepayroll
{
    public static void main(String[] args) throws IOException
    {
        Scanner input = new Scanner(new FileReader("C:\\Users\\amani\\OneDrive\\Documents\\Employee.txt"));
        PrintWriter output = new PrintWriter("C:\\Users\\amani\\OneDrive\\Documents\\payroll.txt");

        output.printf("%-20s %10s %10s %12s%n",
                "Employee", "Rate", "Hours", "Gross Pay");

        while (input.hasNext())
        {
            String firstName = input.next();
            String lastName = input.next();
            double rate = input.nextDouble();
            double hours = input.nextDouble();

            double grossPay = rate * hours;

            output.printf("%-20s %10.2f %10.1f %12.2f%n",
                    firstName + " " + lastName,
                    rate,
                    hours,
                    grossPay);
        }

        input.close();
        output.close();
    }
}