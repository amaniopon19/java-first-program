
import java.util.Scanner;

public class GradeReport {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter exam score: ");
        double score = input.nextDouble();

        System.out.println("Student Grade Report");
        System.out.println("--------------------");

        System.out.printf("Student: %s%n", name);
        System.out.printf("Score: %.2f%n", score);

        input.close();
    }
}

