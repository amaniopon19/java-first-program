import java.util.Scanner;
public class StudentsearchArray {

    public static void main(String[] args)
    {
        String[] students = {"John Moss", "Mary Johns", "Mark Woods", "Welbeck Sutcliff", "Nancy Brose"};

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Student Name: ");
        String SearchName = input.nextLine();

        boolean found = false;

        for (int i = 0; i < students.length; i++)
        {
            if (students[i].equalsIgnoreCase(SearchName))
            {
                found = true;
                System.out.println(SearchName + " was found at index " + i + ".");
                break;
            }
        }

        if (!found)
        {
            System.out.println(SearchName + " was not found.");
        }

        input.close();
    }
}
