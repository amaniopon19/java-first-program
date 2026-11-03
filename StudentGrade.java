import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int studentscore;
        char grade;

        System.out.println("Enter student score: ");
        studentscore = input.nextInt();

        if (studentscore >= 90) {
            grade = 'A';
        } else {
            grade = 'F';
        }

        System.out.println("Grade: " + grade);
    }
}