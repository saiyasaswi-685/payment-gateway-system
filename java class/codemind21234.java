import java.util.Scanner;
public class codemind21234
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int sum=0,i,n;
        while(x!=0)
        {
            x=x%10;
           sum=sum+x;
            if(x<=9)
            {
                break;
            }
        }
   System.out.printf("%d",sum+x);
   sc.close();
    }
}
// 4+3+2+x
