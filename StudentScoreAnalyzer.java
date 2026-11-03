public class StudentScoreAnalyzer {
}
public static void main(String[] args) {
    int[] scores = {88, 64, 91, 73, 59, 80};

    int passing = countPassing(scores);

    System.out.println("passing students: " + passing);
    System.out.println("total Students: " + scores.length);
}
    public static int countPassing(int[] scores)
    {
        int count = 0;

        for (int i = 0; i < scores.length; i++)
        {
            if (scores[i] >= 70)
            {
                count++;
            }
        }

        return count;
    }


