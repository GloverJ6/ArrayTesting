import java.util.Random;
import java.util.Scanner;

public class ArrayTesting {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int sum = 0;
        double average = 0;

        int[] dataPoints = new int[30];

        Random rnd = new Random();

        for (int i = 0; i < dataPoints.length; i++)
        {
            dataPoints[i] = rnd.nextInt(50) + 1;
        }


        for (int i = 0; i < dataPoints.length; i++)
        {
            System.out.print(dataPoints[i]);

            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        for (int i = 0; i < dataPoints.length; i++)
        {
            sum += dataPoints[i];
        }
        average = (double) sum /dataPoints.length;
        System.out.println();
        System.out.println("\nThe Sum of the random array made is: " + sum);
        System.out.println("\nThe Sum of the random array made is: " + average);

        int userValue = SafeInput.getRangedInt(in, "Enter an integer between 1 and 50", 1, 50);

        int count = 0;
        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == userValue)
            {
                count++;
            }
        }

        System.out.println(userValue + " was found " + count + " times in your array. ");

        int userValueRound2 = SafeInput.getRangedInt(in, "Enter an integer between 1 and 20", 1, 20);

        boolean pointFound = true;
        int valueFoundWhere = -1;

        for (int i = 0; i < dataPoints.length; i++)
        {
            if (dataPoints[i] == userValueRound2)
            {
                pointFound = true;
                valueFoundWhere = i;
                break;

            }
        }


        if(pointFound)
        {
            System.out.println("The value " + userValueRound2 + " was found at array index " + valueFoundWhere);
        }
        else
        {
            System.out.println("The value " + userValueRound2 + " was not found in the array");
        }
    }

}


