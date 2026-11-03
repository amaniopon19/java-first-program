import java.util.Scanner;

public class ExamScores {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int passed = 0;
        int failed = 0;

        for (int student = 1; student <= 8; student++) {
            System.out.print("Enter score for student "
                    + student + ": ");
            int score = input.nextInt();

            if (score >= 50) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Students passed: " + passed);
        System.out.println("Students failed: " + failed);

        input.close();
    }
}