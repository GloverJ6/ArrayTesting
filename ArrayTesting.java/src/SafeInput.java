import java.util.Scanner;



public class SafeInput
{


    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while(retString.length() == 0);

        return retString;
    }




    public static int getInt(Scanner pipe, String prompt)
    {
        int value;
        while(true)
        {
            System.out.print("\n" + prompt + ": ");
            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();
                return value;
            }
            else
            {
                System.out.println("Invalid input.");
                pipe.nextLine();
            }
        }
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double value;
        while(true)
        {
            System.out.print("\n" + prompt + ": ");

            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                return value;
            }
            else
            {
                System.out.println("Invalid input.");
                pipe.nextLine();
            }
        }
    }



    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int value;


        while(true)
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();


                if(value >= low && value <= high)
                    return value;
                else
                    System.out.println("Out of range.");
            }
            else
            {
                System.out.println("Invalid input.");
                pipe.nextLine();
            }
        }
    }
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double value;
        while(true)
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if(pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                if(value >= low && value <= high)
                    return value;
                else
                    System.out.println("Out of range.");
            }
            else
            {
                System.out.println("Invalid input.");
                pipe.nextLine();
            }
        }
    }
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String input;
        while(true)
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            input = pipe.nextLine().toLowerCase();

            if(input.equals("y") || input.equals("yes"))

                return true;
            else if(input.equals("n") || input.equals("no"))

                return false;
            else

                System.out.println("Invalid input.");
        }
    }
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String input;


        while(true)
        {
            System.out.print("\n" + prompt + ": ");
            input = pipe.nextLine();



            if(input.matches(regEx))
                return input;
            else
                System.out.println("Invalid format.");
        }
    }
}






