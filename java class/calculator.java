import java.util.Scanner;

public class calculator {
    public static int add(int x, int y)
    {
        return x+y;

    }
    public static int sub(int x, int y)
    {
        return x-y;
        
    }

    public static int mul(int x, int y)
    {
        return x*y;
        
    }

    public static int div(int x, int y)
    {
        return x/y;
        
    }
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int m,n;
    m=sc.nextInt();
    n=sc.nextInt();
    int p=calculator.add(m,n);
    int q=calculator.sub(m,n);
    int r=calculator.mul(m,n);
    int s=calculator.div(m,n);

    System.out.println("sum ="+p);
    System.out.println("sub ="+q);
    System.out.println("mul="+r);
    System.out.println("div ="+s);

    sc.close();

 } 

}
