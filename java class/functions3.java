import java.util.Scanner;
public class functions3 {
    public static int multiple_two(int a)
    {
        for(int i =1 ; i <=10;i++)
        {
            System.out.printf("%d  x %d = %d\n",a,i,a*i);
            
        }
        return 1;

    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        multiple_two(n);

    }
    
}
