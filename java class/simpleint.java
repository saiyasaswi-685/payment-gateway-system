import java.util.Scanner;
class simpleinterest
{
	public static void main(String args[])
	{
		float p,t,r,SI;
		Scanner sc=new Scanner(System.in);
		p = sc.nextFloat();
		r = sc.nextFloat();
		t = sc.nextFloat();
		SI = (p * r * t) / 100;
		System.out.println(SI);
	}
}