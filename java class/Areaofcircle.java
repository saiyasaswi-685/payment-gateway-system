import java.util.Scanner;
 class ArithematicOperations
 {
 	public static void main(String args[])
 	{
    Scanner sc=new Scanner(System.in);
    float radius,area;
    radius =sc.nextFloat();
    area = 3.14f * radius * radius;
    System.out.println("area = "+area);
    sc.close();
    }
}