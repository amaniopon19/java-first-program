import java.util.Scanner;

public class Ticketprice {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

         // get age
        System.out.print("Enter age: ");
        int age = input.nextInt();
         // Use this to check discounts they can earn based off age
        if (age < 12) {
            System.out.println("Child Discount");
        }
        else {
            if (age <= 18) {
                System.out.print("Do you have a student ID? (yes/no): ");
                String studentID = input.next();

                if (studentID.equals("yes")) {
                    System.out.println("Student Discount");
                }
                else {
                    System.out.println("Full Price");
                }
            }
            else {
                System.out.print("Is today Wednesday? (yes/no): ");
                String wednesday = input.next();

                if (wednesday.equals ("yes")) {
                    System.out.println("Mid-Week Discount");
                }
                else {
                    System.out.println("Full Price");
                }
            }
        }

        input.close();
    }
}