
import java.util.Scanner;

public class MultiCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int firstNum, secondNum;
        int count2 = 0, count4 = 0;

        System.out.print("Enter the first integer: ");
        firstNum = input.nextInt();

        System.out.print("Enter the second integer: ");
        secondNum = input.nextInt();

        for (int num = firstNum; num <= secondNum; num++) {
            if (num % 2 == 0) {
                count2++;
            }

            if (num % 4 == 0) {
                count4++;
            }
        }

        System.out.println("Number of multiples of 2: " + count2);
        System.out.println("Number of multiples of 4: " + count4);

        input.close();
    }
}

