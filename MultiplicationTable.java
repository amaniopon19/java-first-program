
import javax.swing.JOptionPane;

public class MultiplicationTable
{
    public static void main(String[] args)
    {
        String numberStr, outputStr;
        int number, answer;

        numberStr = JOptionPane.showInputDialog(
                "Enter an integer between 1 and 12:");

        number = Integer.parseInt(numberStr);

        outputStr = "";

        for (int i = 1; i <= 12; i++)
        {
            answer = number * i;

            outputStr = outputStr + number + " x " + i
                    + " = " + answer + "\n";
        }

        JOptionPane.showMessageDialog(null, outputStr,
                "Multiplication Table",
                JOptionPane.INFORMATION_MESSAGE);

        System.exit(0);
    }
}
