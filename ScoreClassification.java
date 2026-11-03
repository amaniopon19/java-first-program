
public class ScoreClassification
{
    public static void main(String[] args)
    {
        int[] scores = {45, 72, 90, 58, 83, 35};

        int passcount = 0;
        int failcount = 0;

        for (int i = 0; i < scores.length; i++)
        {
            if (scores[i] >= 60)
            {
                System.out.println("Score: " + scores[i] + " - Pass");
                passcount++;
            }
            else
            {
                System.out.println("Score: " + scores[i] + " - Fail");
                failcount++;
            }
        }

        System.out.println("Passing scores: " + passcount);
        System.out.println("Failing scores: " + failcount);
    }
}

