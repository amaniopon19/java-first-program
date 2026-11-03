
import javax.swing.*;
import java.awt.*;

//Java program to create a window and place four labels

public class RectangleProgramTwo extends JFrame
{
    private static final int WIDTH = 400;
    private static final int HEIGHT = 300;

    private JLabel lengthL, widthL, areaL, perimeterL;
    private JTextField lengthTF, widthTF, areaTF, perimeterTF;
    private JButton calculateB, exitB;


    public RectangleProgramTwo()
    {
        setTitle("Area and Perimeter of a Rectangle");

        lengthL = new JLabel("Enter the length: ", SwingConstants.RIGHT);
        widthL = new JLabel("Enter the width: ", SwingConstants.RIGHT);
        areaL = new JLabel("Area: ", SwingConstants.RIGHT);
        perimeterL = new JLabel("Perimeter: ", SwingConstants.RIGHT);

        lengthTF = new JTextField("");
        widthTF = new JTextField("");
        areaTF = new JTextField("");
        perimeterTF = new JTextField("");

        areaTF.setEditable(false);
        perimeterTF.setEditable(false);

        calculateB = new JButton("Calculate");
        exitB = new JButton("Exit");

        Container pane = getContentPane();
        pane.setLayout(new GridLayout(5, 2));

        pane.add(lengthL);
        pane.add(lengthTF);

        pane.add(widthL);
        pane.add(widthTF);

        pane.add(areaL);
        pane.add(areaTF);

        pane.add(perimeterL);
        pane.add(perimeterTF);

        pane.add(calculateB);
        pane.add(exitB);

        calculateB.addActionListener(e ->
        {
            double length, width, area, perimeter;

            length = Double.parseDouble(lengthTF.getText());
            width = Double.parseDouble(widthTF.getText());

            area = length * width;
            perimeter = 2 * (length + width);

            areaTF.setText(String.valueOf(area));
            perimeterTF.setText(String.valueOf(perimeter));
        });

        exitB.addActionListener(e -> System.exit(0));

        setSize(WIDTH, HEIGHT);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args)
    {
        RectangleProgramTwo rectObject =
                new RectangleProgramTwo();
    }
}
