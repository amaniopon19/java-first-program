import java.util.Scanner;

public class NumberCalc2 {
    public static void main(String[] args) {

        int num;
        int choice;
        int result;

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        num = input.nextInt();

        System.out.println("1. Calculate Square of the number");
        System.out.println("2. Calculate Reciprocal");
        choice = input.nextInt();

        if (choice == 1) {

            if (num > 0) {
                result = num * num;
                System.out.println("The square is: " + result);
            }
            else {
                System.out.println("Cannot Calculate");
            }

        }

        if (choice == 2) {

            if (num != 0) {
                result = 1 / num;
                System.out.println("The reciprocal is: " + result);
            }
            else {
                System.out.println("Cannot Calculate");
            }

        }
    }
}