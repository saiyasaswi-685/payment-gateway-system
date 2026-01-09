import java.util.Scanner;

public class arthemetic_Operations {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any two numbers");
        int x= sc.nextInt();
        int y= sc.nextInt();
        
        int sum= x+y;
        int sub = x-y;
        int mul = x*y;
        float div = x/y;
        System.out.println(sum);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        sc.close();


    }
}

