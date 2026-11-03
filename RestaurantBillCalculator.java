
import javax.swing.JOptionPane;

public class RestaurantBillCalculator
{
    public static void main(String[] args)
    {
        String mealInput, tipInput, outputStr;
        double mealCost, tipPercent, salesTax;
        double tip, totalBill;

        mealInput = JOptionPane.showInputDialog(
                "Enter the meal cost:");
        mealCost = Double.parseDouble(mealInput);

        tipInput = JOptionPane.showInputDialog(
                "Enter tip percentage:");
        tipPercent = Double.parseDouble(tipInput);

        salesTax = mealCost * 0.06;

        tip = mealCost * tipPercent / 100;

        totalBill = mealCost + salesTax + tip;

        outputStr = "Restaurant Bill Summary\n"
                + "Meal Cost: $"
                + String.format("%.2f", mealCost) + "\n"
                + "Sales Tax (6%): $"
                + String.format("%.2f", salesTax) + "\n"
                + "Tip (" + tipPercent + "%): $"
                + String.format("%.2f", tip) + "\n"
                + "Total Bill: $"
                + String.format("%.2f", totalBill);

        JOptionPane.showMessageDialog(null, outputStr);

        System.exit(0);
    }
}
