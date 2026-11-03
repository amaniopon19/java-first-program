import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ScoreAVG {
    public static void main(String[] args)
            throws FileNotFoundException {

        Scanner fileInput = new Scanner(new File("C:\\Users\\amani\\OneDrive\\Documents\\Scores.txt"));
        PrintWriter output = new PrintWriter("C:\\Users\\amani\\OneDrive\\Documents\\Scores.txt");
        int total = 0;
        int count = 0;

        while (fileInput.hasNextInt()) {
            int score = fileInput.nextInt();

            total += score;
            count++;
        }

        if (count > 0) {
            double average = (double) total / count;

            System.out.println("Scores processed: " + count);
            System.out.println("Total score: " + total);
            System.out.printf("Average score: %.2f%n", average);
        } else {
            System.out.println("No scores found.");
        }

        fileInput.close();
    }
}
