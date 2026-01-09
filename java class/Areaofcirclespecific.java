import java.util.Scanner;
class AreaOfCircle
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		float radius,area;
		System.out.println("Enter radius");
		radius=sc.nextFloat();
		area=3.142f*radius*radius;
		System.out.println("Area of Circle: "+area);
		System.out.printf("Area of Circle %.2f ",area);
		sc.close();
	}
}