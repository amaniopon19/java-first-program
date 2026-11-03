import java.io.FileReader;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;
public class Studentnamejava {
    public static void main(String[] args) throws IOException {
// Open the input file
        Scanner input = new Scanner(new FileReader("C:\\Users\\amani\\OneDrive\\Documents\\Students.txt"));
// Open the output file
        PrintWriter output = new PrintWriter("C:\\Users\\amani\\OneDrive\\Documents\\studentGrades.txt");
// Read student's first and last name
        String firstName = input.next();
        String lastName = input.next();
// Read the five test scores
        double test1 = input.nextDouble();
        double test2 = input.nextDouble();
        double test3 = input.nextDouble();
        double test4 = input.nextDouble();
        double test5 = input.nextDouble();
// Calculate the average
        double average = (test1 + test2 + test3 + test4 + test5) / 5;
// Write information to the output file
        output.println("Student: " + firstName + " " + lastName);
        output.println("Test 1: " + test1);
        output.println("Test 2: " + test2);
        output.println("Test 3: " + test3);
        output.println("Test 4: " + test4);
        output.println("Test 5: " + test5);
        output.println("Average: " + average);
// Close the files
        input.close();
        output.close();
    }
}