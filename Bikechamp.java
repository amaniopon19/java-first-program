
import java.util.Scanner;

public class Bikechamp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter East champion average (mph): ");
        double eastSpeed = input.nextDouble();

        System.out.print("Enter the West champion average (mph): ");
        double westSpeed = input.nextDouble();

        System.out.print("Enter the elapsed time in hours: ");
        int hours = input.nextInt();

        System.out.print("Enter the elapsed time in minutes: ");
        int minutes = input.nextInt();

        double totalHours = hours + (minutes / 60.0);

        double eastDistance = eastSpeed * totalHours;
        double westDistance = westSpeed * totalHours;

        double shortestDistance = eastDistance + westDistance;

        System.out.printf("The shortest distance between the riders is %.2f miles.%n",
                shortestDistance);

        input.close();
    }
}

