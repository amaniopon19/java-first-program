import java.util.Scanner;
public class WeeklyWages {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hoursWorked;
        double hourlyRate;
        double overtime = 1.5;


        System.out.print("Enter hours worked: ");
        hoursWorked = input.nextInt();


        System.out.print("Enter hourly pay rate: ");
        hourlyRate = input.nextDouble();


        double weeklyWages = hoursWorked * hourlyRate;


        if (hoursWorked > 40) {
            weeklyWages = (40 * hourlyRate) +
                    ((hoursWorked - 40) * hourlyRate * overtime);
        }


        System.out.printf("Weekly wages: $%.2f%n", weeklyWages);

    }
}


