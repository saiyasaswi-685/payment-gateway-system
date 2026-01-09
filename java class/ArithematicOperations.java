import java.util.*;
public class ArithematicOperations
 {
 	public static void main(String args[])
 	{
 		int a,b;
 		Scanner sc = new Scanner(System.in);
 		System.out.println("Enter any two numbers");
 		a=sc.nextInt();
 		b=sc.nextInt();
 		int add = a + b;
 		int mul = a * b;
 		int div = a / b;
 		System.out.println("Sum = " + add);
 		System.out.println("mul = " + mul);
 		System.out.println("div =" + div);
        sc.close();	
	}
 }