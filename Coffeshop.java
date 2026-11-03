
   import java.util.Scanner;

public class Coffeshop {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int coffeeDrinks;
         // this displays the menu and Coffee shop
        System.out.println("menu");
        System.out.println("Coffee Shop");
        // give user options or menu
        System.out.println("1. Espresso  2. Latte  3. Cappuccino  4. Mocha");
        System.out.print("Enter your choice: ");
        coffeeDrinks = input.nextInt();
         // this helps display their choice
        switch (coffeeDrinks) {

            case 1:
                System.out.println("Espresso");
                break;

            case 2:
                System.out.println("Latte");
                break;

            case 3:
                System.out.println("Cappuccino");
                break;

            case 4:
                System.out.println("Mocha");
                break;
           // this makes sure in any other number not declared in the code tells them they are wrong.
            default:
                System.out.println("Invalid coffee drink");
        }

        input.close();
    }
}