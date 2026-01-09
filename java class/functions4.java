import java.util.Scanner;
public class functions4 {
    public static void print_fib(int a)
    {
        int fact =1;
        for(int i = a; i>=1 ; i--)
        {
            fact = fact*i;
            
        }
        System.out.println(fact);
        return ;
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print_fib(n);


    }
    
}
