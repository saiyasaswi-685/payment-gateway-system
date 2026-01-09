import java.util.Scanner;
public class realtionopeartion 
{
   public static void main(String args[])
   {
       Scanner sc=new Scanner(System.in);
	   int x,y;
	   
	   x=sc.nextInt();       // 10
	   y=sc.nextInt();       // 15
	   
	   System.out.println("x is y "+(x==y));      // false
	   System.out.println("x < y "+(x<y));			  // true
	   System.out.println("x <= y "+(x<=y));		  // true
	   System.out.println("x > y "+(x>y));		  // false
	   System.out.println("x >= y "+(x>=y));		  // false
	   System.out.println("x != y "+(x!=y));		  // true
	   
	   sc.close();
   }
}



