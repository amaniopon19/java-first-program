
import javax.swing.JOptionPane;

public class StudentGradeCalculator
{
    public static void main(String[] args)
    {
        String score1Input, score2Input, score3Input;
        String outputStr;
        double score1, score2, score3, average;
        String grade;

        score1Input = JOptionPane.showInputDialog(
                "Enter the first test score:");
        score1 = Double.parseDouble(score1Input);

        score2Input = JOptionPane.showInputDialog(
                "Enter the second test score:");
        score2 = Double.parseDouble(score2Input);

        score3Input = JOptionPane.showInputDialog(
                "Enter the third test score:");
        score3 = Double.parseDouble(score3Input);

        average = (score1 + score2 + score3) / 3;

        if (average >= 90)
            grade = "A";
        else if (average >= 80)
            grade = "B";
        else if (average >= 70)
            grade = "C";
        else if (average >= 60)
            grade = "D";
        else
            grade = "F";

        outputStr = "Student Grade Results\n"
                + "Average Score: "
                + String.format("%.2f", average) + "\n"
                + "Letter Grade: " + grade;

        JOptionPane.showMessageDialog(null, outputStr);

        System.exit(0);
    }
}

