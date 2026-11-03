

import java.util.Scanner;
import java.io.PrintWriter;
import java.io.IOException;

public class ElectrcityBillCalc {
    public static void main(String[] args) throws IOException {

        Scanner input = new Scanner(System.in);

        String name, overdue;
        int accountNumber;
        double kwh,electricityCharge,lateFee,totalAmount;


        System.out.println("Enter Your Name: ");
        name = input.nextLine();

        System.out.println("Enter Account Number: ");
        accountNumber = input.nextInt();

        System.out.println("Enter Number of kilowatt-hours (kWh): ");
        kwh = input.nextDouble();

        input.nextLine();

        System.out.println("Is the payment overdue? (yes/no): ");
        overdue = input.nextLine();


        if (kwh <= 100) {
            electricityCharge = kwh * 0.12;
        } else if (kwh <= 300) {
            electricityCharge = (100 * 0.12)
                    + ((kwh - 100) * 0.15);
        } else {
            electricityCharge = (100 * 0.12)
                    + (200 * 0.15)
                    + ((kwh - 300) * 0.18);
        }


        if (overdue.equalsIgnoreCase("yes")) {
            lateFee = 25.00;
        } else {
            lateFee = 0.00;
        }


        totalAmount = electricityCharge + lateFee;


        System.out.println("\n===== ELECTRICITY BILL =====");
        System.out.println("Customer Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Electricity Usage: " + kwh + " kWh");

        System.out.printf("Electricity Charge: $%.2f%n",
                electricityCharge);
        System.out.printf("Late-Payment Fee: $%.2f%n", lateFee);
        System.out.printf("Total Amount Due: $%.2f%n", totalAmount);


        PrintWriter output = new PrintWriter("ElectricityBill.txt");

        output.println("===== ELECTRICITY BILL =====");
        output.println("Customer Name: " + name);
        output.println("Account Number: " + accountNumber);
        output.println("Electricity Usage: " + kwh + " kWh");
        output.printf("Electricity Charge: $%.2f%n",
                electricityCharge);
        output.printf("Late-Payment Fee: $%.2f%n", lateFee);
        output.printf("Total Amount Due: $%.2f%n", totalAmount);

        output.close();
        input.close();
    }
}



