
import javax.swing.*;
import java.awt.*;


public class BMIcalculator extends JFrame
{
    private static final int WIDTH = 400;
    private static final int HEIGHT = 300;

    private JLabel weightL, heightL, bmiL, categoryL;
    private JTextField weightTF, heightTF, bmiTF, categoryTF;
    private JButton calculateB, exitB;

    public BMIcalculator()
    {
        setTitle("BMI Calculator");

        weightL = new JLabel("Enter weight in pounds: ",
                SwingConstants.RIGHT);
        heightL = new JLabel("Enter height in inches: ",
                SwingConstants.RIGHT);
        bmiL = new JLabel("Your BMI: ",
                SwingConstants.RIGHT);
        categoryL = new JLabel("Weight category: ",
                SwingConstants.RIGHT);

        weightTF = new JTextField("");
        heightTF = new JTextField("");
        bmiTF = new JTextField("");
        categoryTF = new JTextField("");

        bmiTF.setEditable(false);
        categoryTF.setEditable(false);

        calculateB = new JButton("Calculate");
        exitB = new JButton("Exit");

        Container pane = getContentPane();
        pane.setLayout(new GridLayout(5, 2));

        pane.add(weightL);
        pane.add(weightTF);

        pane.add(heightL);
        pane.add(heightTF);

        pane.add(bmiL);
        pane.add(bmiTF);

        pane.add(categoryL);
        pane.add(categoryTF);

        pane.add(calculateB);
        pane.add(exitB);

        calculateB.addActionListener(e ->
        {
            double weight, height, bmi;
            String category;

            weight = Double.parseDouble(weightTF.getText());
            height = Double.parseDouble(heightTF.getText());

            bmi = (weight * 703) / (height * height);

            if (bmi < 18.5)
                category = "Underweight";
            else if (bmi < 25)
                category = "Healthy weight";
            else if (bmi < 30)
                category = "Overweight";
            else
                category = "Obesity";

            bmiTF.setText(String.format("%.2f", bmi));
            categoryTF.setText(category);
        });

        exitB.addActionListener(e -> System.exit(0));

        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args)
    {
        BMIcalculator bmiObject = new BMIcalculator();
    }
}

