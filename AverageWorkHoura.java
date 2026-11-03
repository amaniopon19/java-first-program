import java.util.Scanner;

public class AverageWorkHoura {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double totalHours = 0;
        double HoursWorked;

        for (int day = 1; day <= 7; day++) {
            System.out.print("Enter worked hours for Day "
                    + day + ": ");
            HoursWorked = input.nextDouble();

            totalHours = totalHours + HoursWorked;
        }

        double avgHours = totalHours / 7;

        System.out.println("Total Worked Hours: " + totalHours);
        System.out.println("Average Worked Hours: " + avgHours);

        input.close();
    }
}