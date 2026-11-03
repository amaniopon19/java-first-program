
import javax.swing.*;
        import java.awt.*;


public class TempconverGUI extends JFrame
{
    private static final int WIDTH = 400;
    private static final int HEIGHT = 300;

    private JLabel temperatureL, resultL;
    private JTextField temperatureTF, resultTF;
    private JButton fahrenheitB, celsiusB, exitB;

    public TempconverGUI()
    {
        setTitle("Temperature Converter");

        temperatureL = new JLabel("Enter temperature: ",
                SwingConstants.RIGHT);
        resultL = new JLabel("Converted temperature: ",
                SwingConstants.RIGHT);

        temperatureTF = new JTextField("");
        resultTF = new JTextField("");

        resultTF.setEditable(false);

        fahrenheitB = new JButton("Fahrenheit to Celsius");
        celsiusB = new JButton("Celsius to Fahrenheit");
        exitB = new JButton("Exit");

        Container pane = getContentPane();
        pane.setLayout(new GridLayout(4, 2));

        pane.add(temperatureL);
        pane.add(temperatureTF);

        pane.add(resultL);
        pane.add(resultTF);

        pane.add(fahrenheitB);
        pane.add(celsiusB);

        pane.add(exitB);

        fahrenheitB.addActionListener(e ->
        {
            double temperature, converted;

            temperature = Double.parseDouble(
                    temperatureTF.getText());

            converted = (temperature - 32) * 5 / 9;

            resultTF.setText(String.format("%.2f Celsius",
                    converted));
        });

        celsiusB.addActionListener(e ->
        {
            double temperature, converted;

            temperature = Double.parseDouble(
                    temperatureTF.getText());

            converted = (temperature * 9 / 5) + 32;

            resultTF.setText(String.format("%.2f Fahrenheit",
                    converted));
        });

        exitB.addActionListener(e -> System.exit(0));

        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args)
    {
        TempconverGUI tempObject = new TempconverGUI();
    }
}
