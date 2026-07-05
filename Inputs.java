import java.util.Scanner;

public class Inputs
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Something: ");

        if(sc.hasNext())
        {
            String value = sc.next();

            System.out.println("Input Received: " + value);
        }

        sc.close();
    }
}