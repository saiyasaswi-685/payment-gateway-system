import java.util.Scanner;
public class DigitCount 
    public static int FindDigits(int n)
    {
        int digits_count = (int)Math.log10(n)+1;
        return digits_count;
    }
    public static int SumOfDigits(int n)
    {
        int sum=0;
        while(n>9)
        {
            int r=n%10;
            sum = sum+r;
            n/=10;
        }
        return sum+n;
    }
    public static int ProductOfDigits(int n)
    {
        int pro=1;
        while(n>9)
        {
            int r = n%10;
            pro = pro*r;
            n/=10;
        }
        return pro*n;
    }
    public static int EvenSum(int n)
    {
        int es=0;
        while(n>0)
        {
            int r = n%10;
            if(r%2==0)
            {
                es=es+r;
            }
            n/=10;
        }
        return es;
    }
    public static int OddSum(int n)
    {
        int os=0;
        while(n>0)
        {
            int r= n%10;
            if(r%2!=0)
            {
                os=os+r;
            }
            n/=10;
        }
        return os;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();

        System.out.println("Digit Count = "+DigitCount.FindDigits(n));
        System.out.println("Digit Sum = "+DigitCount.SumOfDigits(n));
        System.out.println("Product digit = "+DigitCount.ProductOfDigits(n));
        System.out.println("Even Sum ="+DigitCount.EvenSum(n));
        System.out.println("Odd Sum = "+DigitCount.OddSum(n));
    }