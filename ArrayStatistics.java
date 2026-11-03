
public class ArrayStatistics
{
    public static void main(String[] args)
    {
        int[] numbers = new int[5];

        numbers[0] = 12;
        numbers[1] = 25;
        numbers[2] = 8;
        numbers[3] = 40;
        numbers[4] = 15;

        int sum = 0;
        int maxIndex = 0;
        int minIndex = 0;
        int average;

        for (int index = 0; index < numbers.length; index++)
        {
            System.out.println(numbers[index]);
            sum = sum + numbers[index];
        }


        for (int index = 1; index < numbers.length; index++)
        {
            if (numbers[maxIndex] < numbers[index])
                maxIndex = index;

            if (numbers[minIndex] > numbers[index])
                minIndex = index;
        }

        average = (int) sum / numbers.length;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Largest value: " + numbers[maxIndex]);
        System.out.println("Smallest value: " + numbers[minIndex]);
    }
}
