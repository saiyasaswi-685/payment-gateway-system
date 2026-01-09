 class A{
    public  void display()
    {
        System.out.println("hii");
    }
}
class B extends A{
    @Override
    public void display()
    {
     System.out.println("hello");
    }
}
public class FinalOverride
{
    public static void main(String args[])
    {
    
        B obj = new B();
        obj.display();
    }
}