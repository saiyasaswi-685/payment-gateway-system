import java.util.Scanner;
public class functions2 {
    public static int print_sum(int x , int y)
    {
        int sum = x+y;
        System.out.println(sum);
        return 1;
    }
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        print_sum(a,b);
    }
}


