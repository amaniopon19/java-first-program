import java.util.Scanner;

public class StudentPortal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        boolean running = true;

        while (running) {
            System.out.println("\nSTUDENT PORTAL");
            System.out.println("1. View courses");
            System.out.println("2. View student information");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = input.nextInt();

            if (choice == 1) {
                System.out.println("Viewing registered courses.");
            } else if (choice == 2) {
                System.out.println("Viewing student information.");
            } else if (choice == 3) {
                running = false;
            } else {
                System.out.println("Invalid option.");
            }
        }

        System.out.println("Thank you for using the portal.");

        input.close();
    }
}