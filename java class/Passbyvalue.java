class Test
{
    public void incrementByTwo(int x)    // x is formal argurment
    {
       x=x+2;
    }
}
public class Passbyvalue {
    public static void main(String args[])
    {
         Test t1 = new Test();
         int n=10;     // n is Actual argument
         System.out.println("Before call the incrementByTwo: n= "+n);
         t1.incrementByTwo(n);
         System.out.println("After call the incrementByTwo: n= "+n);
    }
}