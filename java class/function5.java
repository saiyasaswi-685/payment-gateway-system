import java.util.Scanner;
public class function5 {
    public static  int printAvg_three(int x , int y , int z)
    {
       int avg = (x+y+z)/3;
       System.out.println(avg);
       return 1;
    }
    public static void main (String args[])
    {
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        printAvg_three(a, b, c);

    }
}
