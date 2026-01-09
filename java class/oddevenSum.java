import java.util.Scanner;

public class oddevenSum {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        int evensum=0,oddsum=0;
        for(int i =0;i<=n;i++)
        {
             if(i%2==0)
             {
                evensum= evensum+i;
             }
             else{
                oddsum= oddsum+i;
             }
        }
        System.out.println("even sum is : "+evensum);
        System.out.println("odd sum is : "+oddsum);
    }
}
