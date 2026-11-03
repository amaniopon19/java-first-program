import java.util.Scanner;

public class NumberCalc {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter A Number: ");
        int num = input.nextInt();

        System.out.println(" Select an Operation: ");
        System.out.println(" 1-Calculate the Cube");
        System.out.println(" 2-Calculate the ablsolute Value");

        int choice = input.nextInt();

        if (choice == 1) {
            if (num > 0) {
                int cube = num * num * num;
                System.out.println("The cube Is: " + cube);
            } else {
                System.out.println("Cube cant be calculated");
            }
        }
           else if (choice == 2) {
               if (num != 0 ) {
                   int absvalue = Math.abs(num);
                   System.out.println("the Absolute Value is : " + absvalue );
               }else{
                   System.out.println("absolute value cant be Calculated: ");
               }
           }

            }

        }



