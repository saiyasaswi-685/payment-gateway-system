public class Box
{
	int l,b,h,area,vol;
	public Box()      //Constructor with No arguments
	{
		l=b=h=1;
	}
	public Box(int n) //Parameterized Constructor with one argument
	{
		l=b=h=n;
	}
	public Box(int p,int q,int r)//Parameterized Constructor with 3 args
	{
		l=p;
		b=q;
		h=r;
	}
	public void showDimesions()
	{
		System.out.println(l+" "+b+" "+h);
	}
	public void calcArea()
	{
		area=2*(l*b+b*h+l*h);
	}
	public void calcVolume()
	{
		vol=l*b*h;
	}
	public static void main(String args[])
	{
		Box b1=new Box();   // default Constructor
		Box b2=new Box(4);  // Parameterized Constructor with 1 arg
		Box b3=new Box(2,3,4); //Parameterized Constructor with 3 args
		
		b1.calcArea();
		b1.calcVolume();
		
		b2.calcArea();
		b2.calcVolume();
		
		b3.calcArea();
		b3.calcVolume();
		
		b1.showDimesions();
		System.out.println("Area = "+b1.area);
		System.out.println("Volume = "+b1.vol);
		
		b2.showDimesions();
		System.out.println("Area = "+b2.area);
		System.out.println("Volume = "+b2.vol);
		
		b3.showDimesions();
		System.out.println("Area = "+b3.area);
		System.out.println("Volume = "+b3.vol);
				
	}
}
