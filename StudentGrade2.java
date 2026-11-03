
import java.util.Scanner;

    public class StudentGrade2 {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);

            System.out.print("Enter student's exam score: ");
            int score = input.nextInt();

            if (score >= 0 && score <= 100) {
                if (score >= 90) {
                    System.out.println("Score: " + score);
                    System.out.println("Grade: A");
                    System.out.println("Excellent");
                } else {
                    if (score >= 80) {
                        System.out.println("Score: " + score);
                        System.out.println("Grade: B");
                        System.out.println("Very Good");
                    } else {
                        if (score >= 70) {
                            System.out.println("Score: " + score);
                            System.out.println("Grade: C");
                            System.out.println("Good");
                        } else {
                            if (score >= 60) {
                                System.out.println("Score: " + score);
                                System.out.println("Grade: D");
                                System.out.println("Needs Improvement");
                            } else {
                                System.out.println("Score: " + score);
                                System.out.println("Grade: F");
                                System.out.println("Failing");
                            }
                        }
                    }
                }
            } else {
                System.out.println("Invalid score. Please enter a score between 0 and 100.");
            }

            input.close();
        }
    }
