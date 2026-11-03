import java.io.FileReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class employeeData {
    public static void main(String[] args) throws IOException {

        Scanner input = new Scanner(new FileReader("C:\\Users\\amani\\OneDrive\\Documents\\employeeData.txt"));
        PrintWriter output = new PrintWriter("C:\\Users\\amani\\OneDrive\\Documents\\employeeData.dat");

        while (input.hasNext()) {
            String lastName = input.next();
            String firstName = input.next();
            double salary = input.nextDouble();
            double percentIncrease = input.nextDouble();

            double updatedSalary = salary + (salary * percentIncrease / 100);

            output.printf("%s %s %.3f%n",
                    firstName, lastName, updatedSalary);
        }

        input.close();
        output.close();
    }
}


