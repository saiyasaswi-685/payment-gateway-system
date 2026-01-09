import java.util.Scanner;
public class function6 {
    public static int printSum_odd(int a)
    {
        int sum =0;
        for (int i =1;i<=a ;i++)
        {
            if(i%2!=0)
            {
                sum= sum+i;
            }
        }
        System.out.println(sum);
        return 1;
    }
    public static void main (String args[])

    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printSum_odd(n);

    }
}
