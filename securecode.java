
import java.util.Scanner;

public class securecode {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create arrays for five accounts
        String[] accounts = new String[5];
        int[] attempts = new int[5];

        // Question 1
        System.out.println("ACCOUNT LOGIN DATA COLLECTION");

        getAccounts(accounts, attempts, input);

        showAccounts(accounts, attempts);

        // Question 2
        System.out.println("\nSUSPICIOUS ACCOUNT ACTIVITY");

        checkAccounts(accounts, attempts);

        // Question 3
        System.out.println("\nACCOUNT ACTIVITY SUMMARY");

        makeSummary(accounts, attempts);

        input.close();
    }

    // Collect account information
    public static void getAccounts(String[] accounts,
                                   int[] attempts,
                                   Scanner input) {

        for (int i = 0; i < accounts.length; i++) {

            System.out.print("Enter account ID for account "
                    + (i + 1) + ": ");

            accounts[i] = input.nextLine();

            while (accounts[i].trim().isEmpty()) {
                System.out.print("Invalid ID. Enter again: ");
                accounts[i] = input.nextLine();
            }

            attempts[i] = getAttempts(input);
        }
    }

    // Check that failed attempts are valid
    public static int getAttempts(Scanner input) {

        int number = -1;
        boolean valid = false;

        while (!valid) {

            System.out.print("Enter failed login attempts: ");

            try {
                number = Integer.parseInt(input.nextLine());

                if (number >= 0) {
                    valid = true;
                } else {
                    System.out.println("Enter a non-negative number.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }

        return number;
    }

    // Display account information
    public static void showAccounts(String[] accounts, int[] attempts) {

        System.out.println("\nACCOUNT LOGIN RECORDS");

        for (int i = 0; i < accounts.length; i++) {

            System.out.println("Account ID: " + accounts[i]);
            System.out.println("Failed Attempts: " + attempts[i]);
        }
    }

    // Question 2: Check for suspicious accounts
    public static void checkAccounts(String[] accounts, int[] attempts) {

        if (!checkData(accounts, attempts)) {
            System.out.println("Invalid account data.");
            return;
        }

        int flagged = 0;

        for (int i = 0; i < attempts.length; i++) {

            if (attempts[i] >= 5) {

                System.out.println("Suspicious Account: " + accounts[i]);

                flagged++;
            }
        }

        System.out.println("Total Suspicious Accounts: " + flagged);

        if (flagged > 0) {
            System.out.println("Suspicious account activity detected.");
        } else {
            System.out.println("No suspicious account activity detected.");
        }
    }

    // Check if account information is valid
    public static boolean checkData(String[] accounts, int[] attempts) {

        if (accounts == null || attempts == null) {
            return false;
        }

        if (accounts.length == 0 || accounts.length != attempts.length) {
            return false;
        }

        for (int i = 0; i < accounts.length; i++) {

            if (accounts[i] == null ||
                    accounts[i].trim().isEmpty() ||
                    attempts[i] < 0) {

                return false;
            }
        }

        return true;
    }

    // Question 3: Create account summary
    public static void makeSummary(String[] accounts, int[] attempts) {

        if (!checkData(accounts, attempts)) {

            System.out.println("Invalid account data or no records available.");
            return;
        }

        int total = getTotal(attempts);

        int topIndex = findTop(attempts);

        double average = getAverage(total, attempts.length);

        showSummary(accounts, attempts, total, topIndex, average);
    }

    // Calculate total failed attempts
    public static int getTotal(int[] attempts) {

        int total = 0;

        for (int i = 0; i < attempts.length; i++) {

            total = total + attempts[i];
        }

        return total;
    }

    // Find account with the highest failed attempts
    public static int findTop(int[] attempts) {

        int topIndex = 0;

        for (int i = 1; i < attempts.length; i++) {

            if (attempts[i] > attempts[topIndex]) {

                topIndex = i;
            }
        }

        return topIndex;
    }

    // Calculate average failed attempts
    public static double getAverage(int total, int count) {

        return (double) total / count;
    }

    // Display summary results
    public static void showSummary(String[] accounts,
                                   int[] attempts,
                                   int total,
                                   int topIndex,
                                   double average) {

        System.out.println("Total Failed Login Attempts: " + total);

        System.out.println("Account With Highest Failed Attempts: "
                + accounts[topIndex]);

        System.out.println("Highest Number of Failed Attempts: "
                + attempts[topIndex]);

        System.out.println("Average Failed Login Attempts: " + average);
    }
}
