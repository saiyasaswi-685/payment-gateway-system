import java.util.Scanner;
class BMIcalculation
{
	public static void main(String args[])
	{
		float w,h;
         System.out.println("enter weight in KG's");
         System.out.println("enter height in meters's");

		Scanner sc=new Scanner(System.in);
                w= sc.nextFloat();
                h=sc.nextFloat();
                float BMI= w/(h*h);
                 
				
		System.out.println("BMI : "+BMI);
                sc.close();
	}
}