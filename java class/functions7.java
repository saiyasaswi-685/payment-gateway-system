import java.util.Scanner;
public class functions7 {
    public static  void printGreater(int x , int y)
    {
        if(x>y)
        {
            System.out.println(x);
        }
        else 
        {
            System.out.println(y);
        }
        return ;
    }
    public static void main (String args[])
    {
       Scanner sc = new Scanner (System.in);
       int a = sc.nextInt();
       int b = sc.nextInt();
       printGreater(a, b);
    }
}
