
import java.util.Scanner;
public class Classgraderepo {
    public static void main(String[] args) {

        int ClassSub;

        Scanner input = new Scanner(System.in);
         // Grab grade
        System.out.print("Enter Grade: ");
        int grade = input.nextInt();
          // Check the grade
        if (grade > 90) {
            System.out.println("Excellent");
        }
            if (grade >= 75 && grade < 90) {
                System.out.print("good");
            }
                if (grade < 75) {
                    System.out.println("needs improvement");

                }
                System.out.println("1. Math  2. Science  3. English");
                System.out.print("Enter your choice: ");
                ClassSub = input.nextInt();
                 // this is to grab input from user
                switch (ClassSub) {

                    case 1:
                        System.out.println("Math");
                        break;

                    case 2:
                        System.out.println("Science");
                        break;

                    case 3:
                        System.out.println("English");
                        break;

                    default:
                        System.out.println("Invalid Subject ");
                }
                // This ends the code

                input.close();
            }
        }




