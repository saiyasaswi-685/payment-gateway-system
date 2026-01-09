import java.util.Scanner;

public class exceptionDemo {
    public static void main(String[] args)
    {
     Scanner sc = new Scanner(System.in);
        int x = 0, y = 0, z = 0;
        try{

        x = sc.nextInt();
        y = sc.nextInt();
        System.out.println("X = "+x);
        System.out.println("Y = "+y);
        z = x / y;
    }
    catch(Exception e)
    {
        System.out.println("Y value should be Non Zero");
    }
        System.out.println("Result = "+z);
        System.out.println("Task completed");
    }
}